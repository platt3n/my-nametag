# My Nametag

A tiny client side Fabric mod for Minecraft 26.4.x that shows your own name tag when you play in third person.

Vanilla Minecraft always hides your own name tag, even in third person view. This mod removes that restriction for your own player only, while keeping all the normal rules: the name still hides when the HUD is hidden (F1), when you are invisible, and at long range while sneaking.

## Toggle

Install [Mod Menu](https://modrinth.com/mod/modmenu), open the mods list, select My Nametag, and press the config button. A single "Show Own Nametag" switch turns the mod on or off. The setting is saved to `config/mynametag.json`.

Mod Menu is optional. Without it the mod is simply always on.

## Requirements

- Minecraft 26.4 or 26.4.1
- Fabric Loader 0.20.1 or newer
- Java 25 or newer

## Building

```
./gradlew build
```

The finished jar ends up in `build/libs/`.
