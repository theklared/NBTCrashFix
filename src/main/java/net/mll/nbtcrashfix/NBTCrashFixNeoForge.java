package net.mll.nbtcrashfix;

//? if neoforge {
import net.mll.nbtcrashfix.config.ModSettings;
import net.mll.nbtcrashfix.config.NeoForgeConfigModel;
import net.mll.nbtcrashfix.config.ScreenFactory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import static net.mll.nbtcrashfix.config.NeoForgeConfigModel.*;

@Mod("nbtcrashfix")
public class NBTCrashFixNeoForge {
    public NBTCrashFixNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, SPEC);
        modEventBus.addListener(ModConfigEvent.Loading.class, e -> sync(e.getConfig()));
        modEventBus.addListener(ModConfigEvent.Reloading.class, e -> sync(e.getConfig()));
        modContainer.registerExtensionPoint(
            IConfigScreenFactory.class,
            (c, parent) -> ScreenFactory.create(parent, NeoForgeConfigModel::write)
        );
    }

    private static void sync(ModConfig config) {
        if (config.getSpec() == NeoForgeConfigModel.SPEC)
            ModSettings.set(NeoForgeConfigModel.read());
    }
}
//?}
