package net.mll.nbtcrashfix.config;

import io.wispforest.owo.config.annotation.Config;
import io.wispforest.owo.config.annotation.Modmenu;
import io.wispforest.owo.ui.core.Color;

import static net.mll.nbtcrashfix.NBTCrashFixFabric.MOD_ID;

@Modmenu(modId = MOD_ID)
@Config(name = "nbtcrashfix-config", wrapperName = "NBTCrashFixConfig")
public class FabricConfigModel {
	public boolean isCrashFixEnabled = true;
	public boolean shouldDisplayLogInChat = true;
	public boolean isItemFrameMarkerEnabled = false;
	public boolean shouldRenderText = true;
	public Color itemFrameColor = Color.ofArgb(0xFFFF3030);
	public float renderScaleFactor = 1.0f;
}
