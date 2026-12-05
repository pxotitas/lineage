<p align="center"><img src="assets/banner.png" alt="lineage"></p>

<p align="center">
  <a href="docs/README.md">Documentation</a> ·
  <a href="design/classes">Lineages</a> ·
  <a href="design/bosses">Bosses</a> ·
  <a href="https://github.com/pxotitas/arcana">Arcana</a>
</p>

Lineage 2 is a JoJo-inspired RPG layer for vanilla+ Paper servers. Each player picks a lineage, gets its Stand or fighting style, and grows it through levels and a skill tree. It is a full rewrite of Lineage 1 in Kotlin.

## What's in it

- **27 lineages**, from Part 1 to JoJolion, using the characters' real names: The World, Star Platinum, King Crimson, Killer Queen, Gyro, Tusk, Diego (Scary Monsters and Another World), Crazy Diamond, D4C, Stone Mask, C-Moon, Made in Heaven, Gold Experience, Gold Experience Requiem, Weather Report, Catch the Rainbow, Hamon, Magician's Red, Echoes, November Rain, Purple Haze, Ringo, Soft & Wet, Stone Free and The Hand. A Training class teaches the controls.
- **Stands on screen.** Stands are 3D models that follow you and step forward to attack. This needs BetterModel; without it, abilities still work with vanilla visuals.
- **Six abilities per lineage**: three primaries, a utility, an ultimate and a passive. You cast them with F, Shift + F and Q, or with keys 1–6 in combat mode. Every key can be rebound in a menu.
- **Skill trees** with 35–45 nodes in three branches, tier gates and keystones.
- **Shared status effects**: stun, root, grab, stopped time, slow, silence, anti-heal, heavy and snail. Each repeat of an effect lands weaker, and tenacity shortens them.
- **Evolutions.** C-Moon becomes Made in Heaven. Gold Experience becomes Requiem with the craftable Stand Arrow.
- **The Saint's Corpse.** Nine unique parts per server, found through archaeology and in chests. They give bonuses to the Steel Ball Run lineages, and a D4C who holds the whole corpse unlocks Love Train.
- **Hunting XP.** Predator lineages earn XP for player kills, with farm protection.
- **Ringo's duels**: the two duelists hit each other harder and everyone else softer.
- **Localized** in English, Brazilian Portuguese and Spanish, chosen per player.

## Lineage Bosses (optional)

A companion plugin with six world bosses, one villain per part: **Kars, DIO, Kira, Diavolo, Pucci and Funny Valentine**.

- Each boss spawns on its own in its home biome, at its time of day.
- Each fight has phases, moves that are marked on the ground before they land, and the boss's own trick: ZA WARUDO, Bites the Dust, Epitaph, Made in Heaven, Love Train.
- XP and loot are split by how much damage each player did.
- Pucci also drops a Stand Arrow, and Valentine drops a Saint's Corpse part.

See [`docs/BOSSES.md`](docs/BOSSES.md).

## Requirements

- Paper 26.3
- Java 25
- Optional: [BetterModel](https://modrinth.com/plugin/bettermodel) 3.8+ for the Stand models

## Install

1. Put `lineage-2.0.0.jar` in `plugins/`. For the bosses, also add `bosses-2.0.0.jar`.
2. Optional: install BetterModel and copy the `.bbmodel` files from `lineage/src/main/resources/models` into BetterModel's models folder.
3. Restart. Players open the menu with `/lineage` (or `/lin`).

## Build

```
git clone https://github.com/pxotitas/lineage
cd lineage
python3 tools/content/build.py   # regenerates the class YAML and lang files from tools/content/specs
./gradlew build
```

The jars end up in `lineage/build/libs` and `bosses/build/libs`.

## Layout

```
api/        LineageApi, the service other plugins (bosses, Arcana) talk to
lineage/    the main plugin
  core/     abilities, binds, status, combat, VFX, models, tree, progression, corpse, menus, locale
  classes/  one folder per lineage, one file per ability
bosses/     Lineage Bosses: core/ plus one folder per boss
tools/      content generator (specs → YAML and lang) and model tools (bbmodel, humanoid, SVM import)
design/     design sheets for every lineage and boss, and the roadmap
```

## License

GPL-3.0 (see [LICENSE](LICENSE)). Some Stand models are adapted from SVM JoJo (MIT); see [NOTICE.md](NOTICE.md).
