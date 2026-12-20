package net.mll.nbtcrashfix.util;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.Vec3;
import net.mll.nbtcrashfix.config.ModSettings;
import org.slf4j.LoggerFactory;

public class Logger {
	public static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger("nbtcrashfix");

	public static void warn(String msg, Object... args) {
		LOGGER.warn("[nbtcrashfix] " + msg, args);
	}

	public static void report(int packetId, int entityId, Exception e) {
		Minecraft mc = Minecraft.getInstance();
		mc.execute(() -> {
			try {
				Entity entity = mc.level == null ? null : mc.level.getEntity(entityId);
				String cause = rootCause(e);
				String name, uuid;
				EntityType<?> type;
				Vec3 pos;

				if (entity != null) {
					name = entity.getName().getString();
					uuid = entity.getUUID().toString();
					type = entity.getType();
					pos = entity.position();
				} else {
					name = uuid = null;
					type = null;
					pos = null;
				}

				// cooking up some genuine bullshit
				warn(buildReportString(entityId, packetId, name, uuid, type, pos, cause));
				if (mc.player != null && ModSettings.get().shouldDisplayLogInChat())
					mc.player.displayClientMessage(buildReportComponent(entityId, packetId, name, uuid, type, pos, cause), false);
			} catch (Exception ex) {
				LOGGER.error("[nbtcrashfix] {}", ex.getMessage(), ex);
			}
		});
	}

	private static String rootCause(Throwable t) {
		Throwable root = t;
		while (root.getCause() != null && root.getCause() != root)
			root = root.getCause();
		return root.getClass().getSimpleName() + ": " + root.getMessage();
	}

	private static String buildReportString(int entityId, int packetId, String name, String uuid, EntityType<?> type, Vec3 pos, String cause) {
		StringBuilder builder = new StringBuilder();
		builder.append("Dropped malformed packet ");

		if (type == null)
			builder.append("for unknown entity (id=").append(entityId).append(", packet=").append(packetId).append(")");
		else {
			String typeId = BuiltInRegistries.ENTITY_TYPE.getKey(type).toString();
			if (type == EntityType.ITEM_FRAME || type == EntityType.ITEM)
				builder.append("for ").append(typeId);
			else {
				builder.append("from ").append(name);
				if (uuid != null) builder.append(" (").append(uuid).append(")");
				builder.append(" [").append(typeId).append("]");
			}
		}

		if (pos != null)
			builder.append(String.format(" at %.1f %.1f %.1f", pos.x(), pos.y(), pos.x()));
		builder.append(" cause=").append(cause);
		return builder.toString();
	}

	private static Component buildReportComponent(int entityId, int packetId, String name, String uuid, EntityType<?> type, Vec3 pos, String cause) {
		MutableComponent comp = Component.literal("[nbtcrashfix] ").withStyle(ChatFormatting.RED)
			.append(Component.literal("Dropped malformed packet ").withStyle(ChatFormatting.WHITE));

		if (type == null) {
			comp.append(Component.literal("for ").withStyle(ChatFormatting.WHITE));
			comp.append(Component.literal("unknown entity (id=" + entityId + ", packetId=" + packetId + ")").withStyle(ChatFormatting.GRAY));
		}
		else if (type == EntityType.ITEM_FRAME || type == EntityType.ITEM) {
			String typeId = BuiltInRegistries.ENTITY_TYPE.getKey(type).toString();
			String posString = String.format(" at %.1f %.1f %.1f", pos.x(), pos.y(), pos.x());
			comp.append(Component.literal("for ").withStyle(ChatFormatting.WHITE));
			MutableComponent itemComp = Component.literal(typeId + " at " + posString)
				.withStyle(style -> style
					.withColor(ChatFormatting.WHITE)
					.withBold(true)
					.withClickEvent(new ClickEvent.RunCommand("/tp " + posString))
					.withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to TP"))));
			comp.append(itemComp);
		} else {
			comp.append(Component.literal("from").withStyle(ChatFormatting.WHITE));
			MutableComponent nameComp = Component.literal(name).withStyle(ChatFormatting.WHITE, ChatFormatting.BOLD);
			if (uuid != null) {
				nameComp.withStyle(style -> style
					.withClickEvent(new ClickEvent.CopyToClipboard(uuid))
					.withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to copy UUID"))));
			}

			comp.append(nameComp);
		}

		String shortCause = cause.length() > 120 ? cause.substring(0, 120) + "..." : cause;
		comp.append(Component.literal(" cause=\"" + shortCause + "\"").withStyle(ChatFormatting.WHITE));
		return comp;
	}
}
