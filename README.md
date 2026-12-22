![nbtcrashfix](src/main/resources/assets/nbtcrashfix/banner.png)

## NBTCrashFix!

NBTCrashFix is a simple client-side mod for Minecraft that prevents malformed or oversized network packets from disconnecting you from a server. Specifically made for Hypixel Housing, as there's a lot of exploiters nowadays. Works anywhere though!

### What it does

When Minecraft's packet decoder hits data it can't parse, the connection is normally terminated and you are disconnected. Malicious servers, buggy plugins, and exploiters can trigger this deliberately or by accident.

NBTCrashFix catches these failures inside the packet decoder, where each frame contains exactly one packet. For each failure it will:

1. Discard the bad packet to keep the connection alive.
2. Identify the likely source by reading the packet ID & entity ID from the raw bytes, then looks up the entity on the game thread.
3. Log a report to the logs containing: packet ID, entity ID, holder's name & UUID, entity type, position, and the root cause.
4. Optionally display the same report with the holder's name clickable to copy their UUID, and position clickable to quickly TP.

### Support

NBTCrashFix supports both **Fabric** and **NeoForge** (should cover most users).

**Supported game versions:**
- 1.21.11

> *More versions are in development. You can request a specific one in [#contact](#contact)!*

## Configuration

Settings are available in the configuration screen:
- Fabric requires [ModMenu](https://modrinth.com/mod/modmenu/versions?c=release&l=fabric) for this functionality.
- NeoForge can be configured in it's built-in configuration menu.

### Crash Protection

| Option | Description | Default |
|--------|-------------|---------|
| Toggle Crash Fix | Enables protection from malformed packets. Disabling restores vanilla behavior. | True |
| Toggle Logging to Chat | Enables logging the crash to your client-side chat. Disabling still writes your logs. | True |

### Item Frame Markers

Item Frames are the secondary method of forcing consumption of these packets, therefore, marking them in the world is an important tool to find these crash items.

| Option | Description | Default |
|--------|-------------|---------|
| Toggle Item Frame Markers | Enabling will draw solid-colored markers to your HUD on every rendered Item Frame. | False |
| Toggle Marker Text Rendering | Shows the distance to each Item Frame beside its marker. Only has an effect when markers are enabled. | True |
| Marker Scale Factor | Scales all markers to suit your preference. | 1.0 (min: 0.25, max: 4.0) |
| Item Frame Marker Color | Defines the color of the markers. | Red (#FF3030) |

## Dependencies

The listed dependencies require the version beside it or higher. Install only the dependencies for your desired mod loader.

### Fabric
- [Fabric Loader](https://fabricmc.net/use/installer), v0.20.1.
- [Fabric API](https://modrinth.com/mod/fabric-api/versions?c=release), v0.141.6.
- [owo-lib](https://modrinth.com/mod/owo-lib/versions?c=release&l=fabric), v0.13.0.
- (optional) [ModMenu](https://modrinth.com/mod/modmenu/versions?c=release&l=fabric), v17.0.1.

### NeoForge
- [NeoForge](https://neoforged.net/), v21.11.48.

## Contact

Found a bug, want a feature, or need a version that isn't supported yet? You can contact me here:
- **GitHub:** [open an issue/feature request](https://github.com/theklared/NBTCrashFix/issues/new/choose)
- **Discord:** DM me, [@the.klared](https://discord.com/users/1409908278221340764)
