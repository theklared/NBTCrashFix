package net.mll.nbtcrashfix;

//? if fabric {
import net.fabricmc.api.ClientModInitializer;
import net.mll.nbtcrashfix.config.ModSettings;
import net.mll.nbtcrashfix.config.NBTCrashFixConfig;
import net.mll.nbtcrashfix.config.Settings;

public class NBTCrashFixFabric implements ClientModInitializer {
    public static final String MOD_ID = "nbtcrashfix";
    public static final NBTCrashFixConfig CONFIG = NBTCrashFixConfig.createAndLoad();

    @Override
    public void onInitializeClient() {
        sync();
        CONFIG.allOptions().values().forEach(option -> option.observe(v -> sync()));
    }

    private static void sync() {
        ModSettings.set(new Settings(
            CONFIG.isCrashFixEnabled(),
            CONFIG.shouldDisplayLogInChat(),
            CONFIG.isItemFrameMarkerEnabled(),
            CONFIG.shouldRenderText(),
            CONFIG.itemFrameColor().argb(),
            CONFIG.renderScaleFactor()
        ));
    }
}
//?}