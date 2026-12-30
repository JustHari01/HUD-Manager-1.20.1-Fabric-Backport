# HUD Manager (UNOFFICIAL)

An independent Fabric 1.20.1 backport of [HUD Manager by i5wear](https://www.curseforge.com/minecraft/mc-mods/hud-manager). Based on the [MIT-licensed 1.5.1 source for 1.21.1](https://github.com/i5wear/HUD-Manager/tree/be625392f3bb0410d6b4451811e0df5da6088a01). Original license included.

## Getting started

Install Fabric Loader 0.16.14 or later and Fabric API on your Minecraft 1.20.1 client. Use Mod Menu 7.2.2 for the settings screen. No server installation is needed.

Select HUD Manager in Mod Menu and open its settings. Pick a group, adjust scale and offsets, then press Done. Reset affects the selected group. The scale range is 0–200 percent. Each offset is a percentage of the screen size from -100 to 100. A scale of zero hides the group. Large offsets can move elements off screen.

The available groups are action bar, boss bar, subtitles, crosshair, debug overlay, hotbar and player stats, player list, scoreboard, titles, status effects, toast notifications and tooltips.

## Port details

Minecraft 1.20.1 draws titles and action bar messages inline. This port adjusts the corresponding pose transforms and wraps individual hotbar rendering calls. It uses a built-in editor and config/hudmanager.json. Existing Forge Config API Port TOML files are not imported. Test other HUD mods separately.

Build with JDK 21 and Gradle 8.14.3 using gradle build. Output in build/libs targets Java 17.

AI tools assisted with porting, testing, icon design and documentation.
