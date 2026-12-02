package net.mll.nbtcrashfix;

//? if neoforge {
import net.mll.nbtcrashfix.config.ModSettings;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.ModConfigSpec;

@Mod("nbtcrashfix")
public class NBTCrashFixNeoForge {
    private static final ModConfigSpec.BooleanValue isCrashFixEnabled;
    private static final ModConfigSpec SPEC;

    static {
        var builder = new ModConfigSpec.Builder();
        isCrashFixEnabled = builder.define("isCrashFixEnabled", true);
        SPEC = builder.build();
    }

    public NBTCrashFixNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, SPEC);
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        modEventBus.addListener(this::onConfig);
    }

    private void onConfig(ModConfigEvent event) {
        if (event.getConfig().getSpec() == SPEC)
            ModSettings.setCrashFixEnabled(isCrashFixEnabled.get());
    }
}
//?}
