<p align="center"><img src="assets/banner.png" alt="lineage"></p>

<p align="center">
  <a href="https://github.com/pxotitas/lineage/tree/docs">Documentation</a> ·
  <a href="https://github.com/pxotitas/lineage/tree/docs-pt">Documentação</a> ·
  <a href="https://github.com/pxotitas/lineage/tree/docs-es">Documentación</a> ·
  <a href="https://github.com/pxotitas/lineage/tree/docs/classes">Lineages</a> ·
  <a href="https://github.com/pxotitas/arcana">Arcana</a>
</p>

Lineage turns a vanilla+ Paper server into a light RPG. Every player picks one of 32 lineages, starts in its homeland and gets stronger the more they play.

## What's in it

- **32 lineages**: Samurai, Nomad, Frostborn, Druid, Mariner, Bog Witch, Deepdelver, Sculk Warden, Infernal Smith, Ranger, Beastmaster, Jungle Shaman, Sporeling, Gunslinger (infinite crossbow ammunition), Pale Guardian (turns nearby Creakings against players you hit), Dinosaur, The World, Necromancer, Arachno, Iceologer, King Crimson, November Rain, Hamon, Spin, C-Moon, Made in Heaven, Magmaborn, Warped Seer, Apiarist, Stormcaller, Bard and the secret Herobrine lineage (unlocked through the Lineage Bosses Christmas encounter).
- **Homelands.** Each lineage starts in its biome, found automatically in your world, and respawns there when you have no bed.
- **An ability for every lineage**, cast by pressing the swap-hands key while holding your lineage item. Lock a mob in ice, dash through enemies, shriek like a warden, throw dynamite.
- **Passives and weaknesses** that make each lineage play differently.
- **Levels and skill trees.** Lineage XP comes from what your lineage does best. You get 60 levels, class and ability skill trees, customizable binds and a lineage item that upgrades as you go.
- **Arcana affinity.** Every lineage has three [Arcana](https://github.com/pxotitas/arcana) enchantments it's tied to, which give XP and get stronger for it.
- **Chest menus** for picking a lineage, your profile and your skill tree.
- **Localized interface** in English, Brazilian Portuguese and Spanish, including the main menus, class names, ability descriptions and progression text.
- **First-join language selection** using a local GeoLite2 country database, with the Minecraft client language as fallback. The selected language is saved to the player profile; raw IP addresses are never stored.
- **Secret Herobrine lineage** support: Lineage Bosses can unlock it, and switching between Herobrine and another lineage preserves each lineage’s progression.

## Requirements

- Paper 26.3
- Java 25
- [Arcana](https://github.com/pxotitas/arcana)
- Optional: the separate Lineage Bosses companion plugin and [RP Engine](https://modrinth.com/plugin/rp-engine) for biome bosses, subclasses and the Herobrine event.

## Install

Drop the Lineage and Arcana jars into `plugins/` and restart. Homelands are found automatically a few seconds after the first boot and saved in `plugins/Lineage/homelands.yml`. For IP-country language detection, place your licensed `GeoLite2-Country.mmdb` file at `plugins/Lineage/GeoLite2-Country.mmdb`; if it is absent, Lineage falls back to the client language. For biome bosses, secondary skill trees and the seasonal Herobrine event, also install the separate Lineage Bosses companion plugin and RP Engine. Players do not install client mods; RP Engine sends the custom server resource pack, which players must accept for custom models to render.

## Build

Lineage builds against Arcana as a Gradle composite build, so keep both repos side by side:

```
git clone https://github.com/pxotitas/arcana
git clone https://github.com/pxotitas/lineage
cd lineage
./gradlew build
```

## Layout

```
src/main/java/lineage/px
├── LineagePlugin.java     wires listeners, commands and the Arcana hooks
├── Lineage.java           picking a lineage, kits, icons
├── origin/                base class, kits, skills, homeland data
├── origins/               one file per lineage
├── data/                  profile storage and progression
├── spawn/                 homeland search
├── menu/                  picker, profile and skill tree menus
├── listener/
└── command/
```

The documentation index is in [`docs/README.md`](docs/README.md). It covers [architecture](docs/ARCHITECTURE.md), [lineage catalogue](docs/CLASSES.md), [commands](docs/COMMANDS.md), [configuration](docs/CONFIGURATION.md), [progression](docs/PROGRESSION.md), [JSON content](docs/JSON_REFERENCE.md), [localization](docs/LOCALIZATION.md) and [Herobrine](docs/HEROBRINE.md).
