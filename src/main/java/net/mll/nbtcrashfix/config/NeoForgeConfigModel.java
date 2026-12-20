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
		isCrashFixEnabled = builder.define("isCrashFixEnabled", true);
		shouldDisplayLogInChat = builder.define("shouldDisplayLogInChat", true);
		isItemFrameMarkerEnabled = builder.define("isItemFrameMarkerEnabled", false);
		shouldRenderText = builder.define("shouldRenderText", true);
		itemFrameColor = builder.define("itemFrameColor", "#FFFF3030", NeoForgeConfigModel::isValidColor);
		renderScaleFactor = builder.defineInRange("renderScaleFactor", 1.0f, 0.25f, 4.0f);
		SPEC = builder.build();
	}

	static boolean isValidColor(Object value) {
		return value instanceof String s && s.matches("#[0-9A-Fa-f]{8}");
	}

	public static int parseColor(String s) {
		return (int) Long.parseLong(s.substring(1), 16);
	}

	public static String toHex(int argb) {
		return String.format("#%08X", argb);
	}
}
