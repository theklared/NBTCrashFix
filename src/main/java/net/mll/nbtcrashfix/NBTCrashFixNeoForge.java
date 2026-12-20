package net.mll.nbtcrashfix;

//? if neoforge {
import net.mll.nbtcrashfix.config.ModSettings;
import net.mll.nbtcrashfix.config.NeoForgeConfigScreen;
import net.mll.nbtcrashfix.config.Settings;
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
        modContainer.registerExtensionPoint(
            IConfigScreenFactory.class,
            (c, parent) -> NeoForgeConfigScreen.create(parent)
        );
        modEventBus.addListener(this::onConfig);
    }

    private void onConfig(ModConfigEvent event) {
        if (event.getConfig().getSpec() == SPEC)
            ModSettings.set(new Settings(
                isCrashFixEnabled.get(),
                shouldDisplayLogInChat.get(),
                isItemFrameMarkerEnabled.get(),
                shouldRenderText.get(),
                parseColor(itemFrameColor.get()),
                renderScaleFactor.get().floatValue()
            ));
    }
}
//?}
