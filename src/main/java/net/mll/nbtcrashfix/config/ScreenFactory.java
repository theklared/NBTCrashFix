package net.mll.nbtcrashfix.config;

import me.shedaniel.clothconfig2.api.AbstractConfigListEntry;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class ScreenFactory {
	private static class Draft {
		boolean isCrashFixEnabled, shouldDisplayLogInChat, isItemFrameMarkerEnabled, shouldRenderText;
		int itemFrameColor;
		float renderScaleFactor;

		Draft(Settings settings) {
			isCrashFixEnabled = settings.isCrashFixEnabled();
			shouldDisplayLogInChat = settings.shouldDisplayLogInChat();
			isItemFrameMarkerEnabled = settings.isItemFrameMarkerEnabled();
			shouldRenderText = settings.shouldRenderText();
			itemFrameColor = settings.itemFrameColor();
			renderScaleFactor = settings.renderScaleFactor();
		}

		Settings toSettings() {
			return new Settings(isCrashFixEnabled, shouldDisplayLogInChat, isItemFrameMarkerEnabled, shouldRenderText, itemFrameColor, renderScaleFactor);
		}
	}

	public static Screen create(Screen parent, Consumer<Settings> onSave) {
		Settings current = ModSettings.get();
		Settings def = Settings.DEFAULT;
		Draft draft = new Draft(current);

		var builder = ConfigBuilder.create()
			.setParentScreen(parent)
			.setTitle(Component.literal("NBTCrashFix"));
		var eb = builder.entryBuilder();
		var general = builder.getOrCreateCategory(Component.literal("General"));

		general.addEntry(toggle(eb, "isCrashFixEnabled", current.isCrashFixEnabled(),
			def.isCrashFixEnabled(), v -> draft.isCrashFixEnabled = v));

		general.addEntry(toggle(eb, "shouldDisplayLogInChat", current.shouldDisplayLogInChat(),
			def.shouldDisplayLogInChat(), v -> draft.shouldDisplayLogInChat = v));

		general.addEntry(toggle(eb, "isItemFrameMarkerEnabled", current.isItemFrameMarkerEnabled(),
			def.isItemFrameMarkerEnabled(), v -> draft.isItemFrameMarkerEnabled = v));

		general.addEntry(toggle(eb, "shouldRenderText", current.shouldRenderText(),
			def.shouldRenderText(), v -> draft.shouldRenderText = v));

		general.addEntry(eb.startFloatField(translate("renderScaleFactor"), current.renderScaleFactor())
				.setTooltip(translate("renderScaleFactor" + ".tooltip"))
				.setDefaultValue(def.renderScaleFactor())
				.setMin(0.25f)
				.setMax(4.0f)
				.setSaveConsumer(v -> draft.renderScaleFactor = v)
				.build());

		general.addEntry(eb.startColorField(translate("itemFrameColor"), current.itemFrameColor())
				.setTooltip(translate("itemFrameColor" + ".tooltip"))
				.setAlphaMode(true)
				.setDefaultValue(def.itemFrameColor())
				.setSaveConsumer(v -> draft.itemFrameColor = v)
				.build());

		builder.setSavingRunnable(() -> onSave.accept(draft.toSettings()));
		return builder.build();
	}

	private static AbstractConfigListEntry<?> toggle(
		ConfigEntryBuilder eb,
		String key,
		boolean value,
		boolean def,
		Consumer<Boolean> save
	) {
		return eb.startBooleanToggle(translate(key), value)
			.setTooltip(translate(key + ".tooltip"))
			.setDefaultValue(def)
			.setSaveConsumer(save)
			.build();
	}

	private static Component translate(String key) {
		return Component.translatable("config.nbtcrashfix.option." + key);
	}
}
