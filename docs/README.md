# Lineage documentation

This documentation describes the current `main` implementation. It is organized by task rather than development phase.

## Start here

1. [Installation and requirements](../README.md#requirements)
2. [Architecture and lifecycle](ARCHITECTURE.md)
3. [Player commands](COMMANDS.md)
4. [Configuration](CONFIGURATION.md)
5. [Progression and class switching](PROGRESSION.md)
6. [Lineage catalogue](CLASSES.md) — all 32 primary lineages.
7. [Content JSON reference](JSON_REFERENCE.md)
8. [Localization and first-join language selection](LOCALIZATION.md)
9. [Secret Herobrine lineage](HEROBRINE.md)

## Project boundaries

- **Lineage** owns primary lineages, homelands, primary abilities, skill trees, binds, XP, prestige, Arcana affinities and the player-facing menus.
- **Arcana** owns enchantments and the affinity API used by Lineage.
- **Lineage Bosses** is a separate companion plugin. It owns biome boss encounters, summon altars, subclasses and the seasonal Herobrine encounter.
- **RP Engine** is used by Lineage Bosses for server-delivered custom models, textures, animations and resource packs. It is not a Lineage runtime dependency.

The Lineage repository does not contain the Lineage Bosses implementation. Keep their documentation and commits in their respective repositories.

## Compatibility

The current build targets Paper `26.3.build.263-stable` and Java 25. Arcana is a required server plugin and is loaded before Lineage. The GeoIP2 library is resolved at runtime by Lineage's Paper `PluginLoader`; the GeoLite2 database itself is optional and is supplied separately by the server owner.
