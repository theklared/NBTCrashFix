package net.mll.nbtcrashfix.mixin;

//?if <26.4 {
import net.minecraft.client.DeltaTracker;
//?}

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;

//?if >=26.2 {
/*import net.minecraft.client.gui.Hud;
*///?} else {
import net.minecraft.client.gui.Gui;
//?}

//?if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.phys.Vec3;
import net.mll.nbtcrashfix.config.ModSettings;
import net.mll.nbtcrashfix.marker.MarkerStyle;
import net.mll.nbtcrashfix.marker.ScreenPoint;
import net.mll.nbtcrashfix.marker.WorldProjector;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//?if >=26.2 {
/*@Mixin(Hud.class)
*///?} else {
@Mixin(Gui.class)
//?}

public class ItemFrameMarkerMixin {
	//?if >=26.4 {
	/*@Inject(method = "extractRenderState", at = @At("TAIL"))
	private void NCF$markers(GuiGraphicsExtractor g, CallbackInfo ci) {
	*///?} elif >=26.1 {
	/*@Inject(method = "extractRenderState", at = @At("TAIL"))
	private void NCF$markers(GuiGraphicsExtractor g, DeltaTracker deltaTracker, CallbackInfo ci) {
	*///?} else {
	@Inject(method = "render", at = @At("TAIL"))
	private void NCF$markers(GuiGraphics g, DeltaTracker delta, CallbackInfo ci) {
	//?}
		if (!ModSettings.get().isItemFrameMarkerEnabled())
			return;

		Minecraft mc = Minecraft.getInstance();
		//?if >=26.2 {
		/*boolean guiHidden = mc.gui.hud.isHidden();
		*///?} else {
		boolean guiHidden = mc.options.hideGui;
		//?}

		if (mc.level == null || mc.player == null || guiHidden)
			return;

		WorldProjector projector = WorldProjector.fromCamera(mc);
		MarkerStyle style = MarkerStyle.fromSettings();

		for (Entity entity : mc.level.entitiesForRendering()) {
			if (!(entity instanceof ItemFrame frame))
				continue;

			// <1.21.9 doesn't have frame.position()
			Vec3 position = new Vec3(frame.getX(), frame.getY(), frame.getZ());
			ScreenPoint point = projector.project(position);
			if (point == null)
				continue;

			float scale = style.scaleAtDepth(point.depth());
			int half = style.halfSize(scale);
			g.fill(
				point.x() - half,
				point.y() - half,
				point.x() + half,
				point.y() + half,
				style.color()
			);

			if (ModSettings.get().shouldRenderText())
				drawDistanceLabel(
					g,
					mc.font,
					point,
					half,
					scale,
					Math.round(mc.player.distanceTo(frame)),
					style.color(),
					style.labelGap()
				);
		}
	}


	@Unique
	//?if >=26.1 {
	/*private static void drawDistanceLabel(GuiGraphicsExtractor g, Font font, ScreenPoint point, int markerHalf, float scale, int distance, int color, float labelGap) {
	*///?} else {
	private static void drawDistanceLabel(GuiGraphics g, Font font, ScreenPoint point, int markerHalf, float scale, int distance, int color, float labelGap) {
	//?}
		float x = point.x() + markerHalf + labelGap * scale;
		float y = point.y() - font.lineHeight * scale / 2;

		//? if >1.21.5 {
		g.pose().pushMatrix();
		g.pose().translate(x, y);
		g.pose().scale(scale, scale);
		//?} else {
		/*g.pose().pushPose();
		g.pose().translate(x, y, 0);
		g.pose().scale(scale, scale, 1);
		*///?}

		//?if >=26.1 {
		/*g.text(font, distance + "m", 0, 0, color, true);
		*///?} else {
		g.drawString(font, distance + "m", 0, 0, color, true);
		//?}

		//? if >1.21.5 {
		g.pose().popMatrix();
		//?} else {
		/*g.pose().popPose();
		*///?}
	}
}
