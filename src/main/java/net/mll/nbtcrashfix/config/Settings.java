package net.mll.nbtcrashfix.config;

public record Settings(
	boolean isCrashFixEnabled,
	boolean shouldDisplayLogInChat,
	boolean isItemFrameMarkerEnabled,
	boolean shouldRenderText,
	int itemFrameColor,
	float renderScaleFactor
) {
	public static final Settings DEFAULT = new Settings(
		true,
		true,
		false,
		true,
		0xFFFF3030,
		1.0f
	);
}
