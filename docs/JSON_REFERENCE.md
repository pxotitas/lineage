# Class content JSON reference

Default content lives in `src/main/resources/defaults/classes/<class-id>/` and is exported to `plugins/Lineage/classes/<class-id>/`. Server copies are editable. Do not change published IDs: class, ability and node IDs are persistent identifiers used by player data and integrations.

The parser accepts JSON with `//` and `/* ... */` comments.

## `class.json`

| Field | Purpose |
|---|---|
| `id` | Stable class ID. Never rename after release. |
| `name`, `description` | Display name and description. |
| `icon` | Bukkit material used by the class picker. |
| `behavior` | Registered Java behavior key, or `custom` for JSON-only behavior. |
| `order`, `enabled` | Picker ordering and visibility. |
| `kit` | Optional item material and display name; `null` means no kit. |
| `kitless` | Allows the class's abilities to be cast with an empty main hand. |
| `homeland` | Homeland type, label, optional Y search value and biome registry keys. |
| `affinities` | Arcana enchantment IDs associated with the lineage. |
| `passive`, `weakness` | Player-facing descriptions. |
| `abilities` | Ordered ability IDs; the first is the primary ability. |
| `params`, `effects` | Base parameters and ready-made passive effects. |
| `evolves_into`, `evolves_from` | Optional prestige relationship. |

## `tree.json` and ability `tree`

Each node supports `id`, `name`, `description`, `max`, `cost`, `pos`, `requires`, `level`, `unlocks` and `effects`.

- `id` must be unique across the class tree and its ability mini-trees.
- `max` is the maximum rank; `cost` is the number of points per rank.
- `pos` is `[row, column]` in the skill-tree menu.
- Every ID in `requires` must be learned before this node can be purchased.
- `level` sets the minimum lineage level.
- `unlocks` names an ability ID unlocked by the node.

## `abilities/<id>.json`

An ability defines `id`, `name`, `description`, `cooldown` (seconds), `bind`, optional `empty_hand_bind`, optional `unlock`, optional `kitless`, `params`, `tree` and optional `script`.

Supported bind values are `F`, `SHIFT_F`, `SHIFT_LMB`, `SHIFT_RMB`, `DOUBLE_SNEAK` and `NONE`.

## Parameters

A parameter is resolved from its JSON base value plus the sum of ranks of learned nodes that modify that parameter. Java behaviors read values through `param()`. JSON scripts can read them with `$parameter`.

## Ready-made effects

The current effect system includes:

| Effect | Purpose |
|---|---|
| `attribute` | Add or multiply a player attribute. |
| `param` | Modify a class or ability parameter per rank. |
| `potion` | Apply a conditional potion effect. |
| `damage` | Increase damage, optionally filtered by target and attack type. |
| `resist` | Reduce incoming damage by damage category. |
| `on_hit` | Apply a supported status or control effect on hit. |
| `lifesteal` | Heal a fraction of damage dealt. |
| `on_kill` | Apply a reward/effect after a kill. |
| `on_cast` | Apply an effect when an ability is cast. |
| `xp` | Modify lineage XP gains. |
| `cooldown` | Modify ability cooldowns. |

Supported `when` conditions include `always`, `day`, `night`, `rain`, `sun`, `homeland`, `water`, `underground`, `nether`, `end`, `sneaking`, `sprinting`, `airborne`, `riding`, `burning`, `low_health`, `full_health`, `holding_kit` and `empty_hand`. Conditions can be combined with `&` and negated with `!`.

Target filters include `any`, `monster`, `undead`, `arthropod`, `aquatic`, `illager`, `animal`, `boss`, `player`, `burning` and entity IDs. Attack filters include `any`, `melee`, `projectile`, `kit` and `empty_hand`. Confirm supported values in `effect/Conditions.java`, `effect/Targets.java` and the relevant effect implementation before using them.

## JSON script actions

Scripts are ordered lists of actions. The current action registry includes:

- `damage`, `potion`, `heal`, `cleanse`, `shield`
- `fire`, `freeze`, `dash`, `launch`, `pull`, `teleport`, `lightning`
- `projectile`, `summon`, `recall_mount`, `decoy`
- `temporary_wall`, `temporary_web`, `ore_sense`, `road_roller`
- `particles`, `sound`

Actions can target `self`, `aimed`, `area` or `aimed_area` where supported. `requires` gates an action behind a learned node. The action implementation is authoritative for its accepted fields, entity names, particle names, target filters and limits.

## Validation and maintenance

When adding a schema field, condition, effect or script action, update the parser/registry, tests and this reference together. Validate every changed JSON file and run `./gradlew build`. An example in this document is not a promise that arbitrary Bukkit materials, potion effects, particles, entities or damage types are accepted by the current Paper version.
