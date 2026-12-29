package net.mll.nbtcrashfix.config;

public class Colors {
	public static boolean isValid(Object value) {
		return value instanceof String s && s.matches("#[0-9A-Fa-f]{8}");
	}

	public static int parse(String s) {
		return isValid(s) ? Integer.parseUnsignedInt(s.substring(1), 16): Settings.DEFAULT.itemFrameColor();
	}

	public static String toHex(int argb) {
		return String.format("#%08X", argb);
	}
}
