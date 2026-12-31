# NBTCrashFix on Minecraft Launcher

## 1. Install a mod loader

NBTCrashFix supports both **Fabric and NeoForge**. Refer to the guides below to install your preferred loader:
- [Fabric](https://docs.fabricmc.net/players/installing-fabric/)
- [NeoForge](https://docs.neoforged.net/user/docs/client/)

<img src="1.png" width="750">

## 2. Install the mods

1. Locate your mods folder. Run the command for your specific operating system:
- Windows: Press `Win+R`, type `%appdata%\.minecraft`, and press Enter.
- macOS: Open Finder, press `Cmd+⇧ Shift+G`, type `~/Library/Application Support/minecraft`, and press Enter.
2. Search for a folder named "mods". If it does not exist, create one.
3. Install the [dependencies]([dependencies](https://github.com/theklared/NBTCrashFix#dependencies)) for your mod loader. 
4. Once installed, drop all dependencies and the `nbtcrashfix-fabric-<version>.jar` into your mods folder.

## 3. Restarting

1. Restart the Minecraft launcher for your changes to take effect.
2. Select your loader profile from the version menu, and launch the game using it to use the installed mods.

## Done

That's it! You should be able to launch and play without the fear of crashing!