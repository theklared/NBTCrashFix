package net.mll.nbtcrashfix;

//? if fabric {
import net.fabricmc.api.ClientModInitializer;
import net.mll.nbtcrashfix.config.ModSettings;
import net.mll.nbtcrashfix.config.NBTCrashFixConfig;

public class NBTCrashFixFabric implements ClientModInitializer {
    public static final String MOD_ID = "nbtcrashfix";
    public static final NBTCrashFixConfig CONFIG = NBTCrashFixConfig.createAndLoad();

    @Override
    public void onInitializeClient() {
        ModSettings.setCrashFixEnabled(CONFIG.isCrashFixEnabled());
        CONFIG.<Boolean>optionForKey(CONFIG.keys.isCrashFixEnabled).observe(ModSettings::setCrashFixEnabled);
    }
}
//?}