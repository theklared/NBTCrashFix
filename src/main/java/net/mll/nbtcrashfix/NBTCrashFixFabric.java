package net.mll.nbtcrashfix;

//? if fabric {
import net.fabricmc.api.ClientModInitializer;
import net.mll.nbtcrashfix.config.FabricConfigModel;

public class NBTCrashFixFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FabricConfigModel.load();
    }
}
//?}