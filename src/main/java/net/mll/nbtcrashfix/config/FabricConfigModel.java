package net.mll.nbtcrashfix.config;

import io.wispforest.owo.config.annotation.Config;
import io.wispforest.owo.config.annotation.Modmenu;

import static net.mll.nbtcrashfix.NBTCrashFixFabric.MOD_ID;

@Modmenu(modId = MOD_ID)
@Config(name = "nbtcrashfix-config", wrapperName = "NBTCrashFixConfig")
public class FabricConfigModel {
	public boolean isCrashFixEnabled = true;
}
