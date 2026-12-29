package net.mll.nbtcrashfix.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class NeoForgeConfigModel {
	public static final ModConfigSpec.BooleanValue isCrashFixEnabled;
	public static final ModConfigSpec.BooleanValue shouldDisplayLogInChat;
	public static final ModConfigSpec.BooleanValue isItemFrameMarkerEnabled;
	public static final ModConfigSpec.BooleanValue shouldRenderText;
	public static final ModConfigSpec.ConfigValue<String> itemFrameColor;
	public static final ModConfigSpec.DoubleValue renderScaleFactor;
	public static final ModConfigSpec SPEC;

	static {
		ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
		Settings def = Settings.DEFAULT;

		isCrashFixEnabled = builder.define("isCrashFixEnabled", def.isCrashFixEnabled());
		shouldDisplayLogInChat = builder.define("shouldDisplayLogInChat", def.shouldDisplayLogInChat());
		isItemFrameMarkerEnabled = builder.define("isItemFrameMarkerEnabled", def.isItemFrameMarkerEnabled());
		shouldRenderText = builder.define("shouldRenderText", def.shouldRenderText());
		itemFrameColor = builder.define("itemFrameColor", Colors.toHex(def.itemFrameColor()), Colors::isValid);
		renderScaleFactor = builder.defineInRange("renderScaleFactor", def.renderScaleFactor(), 0.25f, 4.0f);
		SPEC = builder.build();
	}

	public static Settings read() {
		return new Settings(
			isCrashFixEnabled.get(),
			shouldDisplayLogInChat.get(),
			isItemFrameMarkerEnabled.get(),
			shouldRenderText.get(),
			Colors.parse(itemFrameColor.get()),
			renderScaleFactor.get().floatValue()
		);
	}

	public static void write(Settings settings) {
		isCrashFixEnabled.set(settings.isItemFrameMarkerEnabled());
		shouldDisplayLogInChat.set(settings.shouldDisplayLogInChat());
		isItemFrameMarkerEnabled.set(settings.isItemFrameMarkerEnabled());
		shouldRenderText.set(settings.shouldRenderText());
		itemFrameColor.set(Colors.toHex(settings.itemFrameColor()));
		renderScaleFactor.set((double) settings.renderScaleFactor());

		SPEC.save();
		ModSettings.set(settings);
	}
}
