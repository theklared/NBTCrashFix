package net.mll.nbtcrashfix.marker;

import net.mll.nbtcrashfix.config.ModSettings;

public record MarkerStyle(int color, float scaleFactor, boolean renderText) {
	static final float REFERENCE_DEPTH = 16f;
	static final float MIN_SCALE = 0.25f;
	static final float MAX_SCALE = 0.75f;
	static final int BASE_HALF_SIZE = 3;
	static final float LABEL_GAP = 3;

	public static MarkerStyle fromSettings() {
		return new MarkerStyle(
			ModSettings.get().itemFrameColor(),
			ModSettings.get().renderScaleFactor(),
			ModSettings.get().shouldRenderText()
		);
	}

	public float scaleAtDepth(double depth) {
		float byDepth = (float) Math.clamp(REFERENCE_DEPTH / depth, MIN_SCALE, MAX_SCALE);
		return byDepth * scaleFactor;
	}

	public int halfSize(float scale) {
		return Math.max(1, Math.round(BASE_HALF_SIZE * scale));
	}

	public float labelGap() {
		return LABEL_GAP;
	}
}
