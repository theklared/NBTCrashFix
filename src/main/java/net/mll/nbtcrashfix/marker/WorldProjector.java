package net.mll.nbtcrashfix.marker;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

public class WorldProjector {
	private static final double NEAR_PLANE = 0.1;
	private final Vec3 origin;
	private final Vector3fc forward, up, left;
	private final int width, height;
	private final double focal;

	public WorldProjector(
		Vec3 origin,
		Vector3fc forward,
		Vector3fc up,
		Vector3fc left,
		int width,
		int height,
		double focal
	) {
		this.origin = origin;
		this.forward = forward;
		this.up = up;
		this.left = left;
		this.width = width;
		this.height = height;
		this.focal = focal;
	}

	public static WorldProjector fromCamera(Minecraft mc) {
		//?if >=26.2 {
		/*Camera cam = mc.gameRenderer.mainCamera();
		*///?} else {
		Camera cam = mc.gameRenderer.getMainCamera();
		//?}

		int width = mc.getWindow().getGuiScaledWidth();
		int height = mc.getWindow().getGuiScaledHeight();
		double fov = Math.toRadians(mc.options.fov().get());
		return new WorldProjector(
			//? if >=1.21.11 {
			cam.position(),
			cam.forwardVector(),
			cam.upVector(),
			cam.leftVector(),
			//?} else {
			/*cam.getPosition(),
			cam.getLookVector(),
			cam.getUpVector(),
			cam.getLeftVector(),
			*///?}

			width,
			height,
			(height / 2.0) / Math.tan(fov / 2.0)
		);
	}

	public @Nullable ScreenPoint project(Vec3 worldPos) {
		Vec3 offset = worldPos.subtract(origin);
		double depth = dot(offset, forward);
		if (depth < NEAR_PLANE)
			return null;

		double x = width / 2.0 - dot(offset, left) / depth * focal;
		double y = height / 2.0 - dot(offset, up) / depth * focal;
		if (x < 0 || x > width || y < 0 || y > height)
			return null;

		return new ScreenPoint((int)x, (int)y, depth);
	}

	private static double dot(Vec3 a, Vector3fc b) {
		return a.x() * b.x() + a.y() * b.y() + a.z() * b.z();
	}
}
