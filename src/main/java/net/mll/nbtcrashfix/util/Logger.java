package net.mll.nbtcrashfix.util;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;

//?if >=26.2 {
/*import net.minecraft.world.entity.EntityTypes;
*///?}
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

				warn(buildReportString(entityId, packetId, name, uuid, type, pos, cause));
				if (mc.player != null && ModSettings.get().shouldDisplayLogInChat()) {
					//? if >=26.2 {
					/*mc.gui.chatListener().handleSystemMessage(buildReportComponent(name, uuid, type, pos, cause), false);
					*///?} elif >=26.1 {
					/*mc.getChatListener().handleSystemMessage(buildReportComponent(name, uuid, type, pos, cause), false);
					*///?} else {
					mc.player.displayClientMessage(buildReportComponent(name, uuid, type, pos, cause), false);
					//?}
				}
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
			if (isItem(type))
				builder.append("for ").append(typeId);
			else {
				builder.append("from ").append(name);
				if (uuid != null) builder.append(" (").append(uuid).append(")");
				builder.append(" [").append(typeId).append("]");
			}
		}

		if (pos != null)
			builder.append(String.format(" at %.1f %.1f %.1f", pos.x(), pos.y(), pos.z()));
		builder.append(" cause=").append(cause);
		return builder.toString();
	}

	private static Component buildReportComponent(String name, String uuid, EntityType<?> type, Vec3 pos, String cause) {
		MutableComponent comp = Component.literal("[NCF] ").withStyle(ChatFormatting.RED)
			.append(Component.literal("Dropped malformed packet ").withStyle(ChatFormatting.WHITE));

		if (type == null)
			comp.append(Component.literal("for an unknown entity").withStyle(ChatFormatting.WHITE));
		else if (isItem(type)) {
			String typeId = BuiltInRegistries.ENTITY_TYPE.getKey(type).toString();
			String posString = String.format(" at %.1f %.1f %.1f", pos.x(), pos.y(), pos.z());
			comp.append(Component.literal("for ").withStyle(ChatFormatting.WHITE));
			MutableComponent itemComp = Component.literal(typeId + posString)
				.withStyle(style -> style
					.withColor(ChatFormatting.WHITE)
					.withBold(true)
					//?if >1.21.4 {
					.withClickEvent(new ClickEvent.RunCommand("/tp" + posString))
					.withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to TP"))));
					//?} else {
					/*.withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/tp" + posString))
					.withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.literal("Click to TP"))));
					*///?}
			comp.append(itemComp);
		} else {
			comp.append(Component.literal("from ").withStyle(ChatFormatting.WHITE));
			MutableComponent nameComp = Component.literal(name).withStyle(ChatFormatting.WHITE, ChatFormatting.BOLD);
			if (uuid != null) {
				nameComp.withStyle(style -> style
					//?if >1.21.4 {
					.withClickEvent(new ClickEvent.CopyToClipboard(uuid))
					.withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to copy UUID"))));
					//?} else {
					/*.withClickEvent(new ClickEvent(ClickEvent.Action.COPY_TO_CLIPBOARD, uuid))
					.withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.literal("Click to copy UUID"))));
					*///?}
			}
			comp.append(nameComp);
		}

		// 120 looks fine on what I use (75% text scale, max width), so fuck it
		String shortCause = cause.length() > 120 ? cause.substring(0, 120) + "..." : cause;
		comp.append(Component.literal(", cause: \"").withStyle(ChatFormatting.WHITE));
		comp.append(Component.literal(shortCause).withStyle(ChatFormatting.GRAY));
		comp.append(Component.literal("\"").withStyle(ChatFormatting.WHITE));
		return comp;
	}

	private static boolean isItem(EntityType<?> type) {
		//?if >=26.2 {
		/*return type == EntityTypes.ITEM_FRAME || type == EntityTypes.ITEM;
		*///?} else {
		return type == EntityType.ITEM_FRAME || type == EntityType.ITEM;
		//?}
	}
}
