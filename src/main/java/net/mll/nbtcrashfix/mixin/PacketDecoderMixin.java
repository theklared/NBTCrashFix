package net.mll.nbtcrashfix.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.PacketDecoder;
import net.minecraft.world.entity.Entity;
import net.mll.nbtcrashfix.util.DiscardRateLimiter;
import net.mll.nbtcrashfix.config.ModSettings;
import net.mll.nbtcrashfix.util.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Mixin(PacketDecoder.class)
public class PacketDecoderMixin {
	@Unique
	private final static DiscardRateLimiter NCF$rateLimiter = new DiscardRateLimiter();

	@WrapMethod(method = "decode")
	private void NCF$safeDecode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out, Operation<Object> original) {
		if (!ModSettings.get().isCrashFixEnabled()) {
			original.call(ctx, in, out);
			return;
		}

		int start = in.readerIndex();
		try {
			original.call(ctx, in, out);
		} catch (Exception e) {
			if (!isSuppressibleDecodeFailure(e))
				throw e;

			int[] ids = NCF$peekEntityIds(in, start);
			boolean newSource = NCF$rateLimiter.record(ids[1]);
			DiscardRateLimiter.Action action = NCF$rateLimiter.onDiscard(System.currentTimeMillis());
			if (action == DiscardRateLimiter.Action.LOG || newSource) {
				Logger.report(ids[0], ids[1], e);
			} else if (action == DiscardRateLimiter.Action.SUMMARY) {
				long suppressed = NCF$rateLimiter.suppressedSinceLastLog;
				NCF$rateLimiter.suppressedSinceLastLog = 0;
				var counts = NCF$rateLimiter.drainCounts();

				Minecraft mc = Minecraft.getInstance();
				mc.execute(() -> {
					Logger.warn("{} packets suppressed; sources:", suppressed);
					counts.entrySet().stream()
						.sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
						.limit(5)
						.forEach(entry -> {
							Entity entity = mc.level == null ? null : mc.level.getEntity(entry.getKey());
							Logger.warn("entityId={} crasher={} ({}) [{}] count={}",
								entry.getKey(),
								entity == null ? "unknown" : entity.getName().getString(),
								entity == null ? null : entity.getUUID(),
								entity == null ? null : BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).toString(),
								entry.getValue());
						});
				});
			}

			in.skipBytes(in.readableBytes());
			out.clear();
		}
	}

	@Unique
	private static boolean isSuppressibleDecodeFailure(Throwable t) {
		for (Throwable cur = t; cur != null; cur = cur.getCause()) {
			// this is kinda shit
			boolean isDecodeIssue = cur instanceof DecoderException
				|| (cur instanceof IOException && cur.getMessage() != null
				&& cur.getMessage().contains("was larger than I expected"));

			if (!isDecodeIssue)
				continue;
			return cur.getMessage() != null;
		}
		return false;
	}

	@Unique
	private static int[] NCF$peekEntityIds(ByteBuf in, int start) {
		try {
			FriendlyByteBuf view = new FriendlyByteBuf(in.duplicate().readerIndex(start));
			return new int[] { view.readVarInt(), view.readVarInt() };
		} catch (Exception e) {
			return new int[] { -1, -1 };
		}
	}
}
