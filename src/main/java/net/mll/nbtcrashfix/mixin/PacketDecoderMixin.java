package net.mll.nbtcrashfix.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.PacketDecoder;
import net.mll.nbtcrashfix.config.ModSettings;
import net.mll.nbtcrashfix.util.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.io.IOException;
import java.util.List;

@Mixin(PacketDecoder.class)
public class PacketDecoderMixin {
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
			Logger.report(ids[0], ids[1], e);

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
