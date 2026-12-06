![nbtcrashfix](src/main/resources/assets/nbtcrashfix/banner.png)

## NBTCrashFix!

NBTCrashFix is a simple client-side mod for Minecraft that prevents malformed or oversized network packets from disconnecting you from a server. 

### What it does

Normally, when Minecraft's network decoder hits a packet it can't parse (for example, NBT data that exceeds the size limit), the connection is torn down and you're disconnected with an error. Malicious servers, buggy plugins, and crash exploits can trigger this deliberately or by accident.

NBTCrashFix intercepts these decode failures at the connection level. Instead of disconnecting you, it will do the following:

1. Discards the bad packet to keep the connection alive.
2. Resets the decoder's internal buffer so leftover bytes from the broken packet don't corrupt the packets that follow (preventing desync).
3. Logs what happened so you can see what was dropped and why.

If a server sends a flood of bad packets, your log won't be spammed. Once more than 15 packets are discarded within one second, the mod switches to a summarized mode and logs a single line roughly every 5 seconds with the number of packets dropped. Normal logging resumes after 10 seconds without discards.

### Support

NBTCrashFix supports **Fabric** and **NeoForge**. Other loaders aren't planned, since the priority is covering a wider range of game versions.

**Supported game versions:**
- 1.21.11

> *More versions are in development. You can request a specific one in [#contact](#contact)!*

## Configuration

Settings are available in the configuration screen:
- Fabric requires [ModMenu](https://modrinth.com/mod/modmenu) for this functionality.
- NeoForge can be configured in it's built-in configuration menu.

### Crash Protection

| Option | Description | Default |
|--------|-------------|---------|
| Toggle Crash Fix | Enables protection from malformed packets. Disabling restores vanilla behavior. | True |

### Item Frame Markers

Item Frames are the secondary method of forcing consumption of these packets, therefore, marking them in the world is an important tool to find these crash items.

| Option | Description | Default |
|--------|-------------|---------|
| Toggle Item Frame Markers | Enabling will draw solid-colored markers to your HUD on every rendered Item Frame. | False |
| Toggle Marker Text Rendering | Shows the distance to each Item Frame beside its marker. Only has an effect when markers are enabled. | True |
| Marker Scale Factor | Scales all markers to suit your preference. | 1.0 (min: 0.25, max: 4.0) |
| Item Frame Marker Color | Defines the color of the markers. | Red (#FF3030) |

## Contact

Found a bug, want a feature, or need a version that isn't supported yet? You can contact me here:
- **GitHub:** [open an issue/feature request](https://github.com/theklared/NBTCrashFix/issues/new/choose)
- **Discord:** DM me, [@the.klared](https://discord.com/users/1409908278221340764)
