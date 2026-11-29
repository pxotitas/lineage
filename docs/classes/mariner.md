# Mariner

Raised by the tides, at home on any shore.

| Field | Value |
|---|---|
| Stable ID | `mariner` |
| Homeland | Beach |
| Kit | Tidecaller's Trident |
| Behavior | `mariner` |
| Arcana affinities | tidecaller, grapple, mirror |

## Passive

Water Breathing and Dolphin's Grace while in water.

## Weakness

Weakness I in dry biomes and in the Nether.

## Abilities

### Riptide Surge (`riptide_surge`)

Launch yourself forward like a riptide, even on dry land.

- Cooldown: 10 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Riptide Surge** (`riptide_surge_tempo`): Riptide Surge cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Bubble Guard** (`surge_shield`): After Riptide Surge, Resistance I for 3s per rank. Rank 2, cost 1 point(s) per rank; requires riptide_surge_tempo.
- **Brine** (`surge_heal`): Riptide Surge heals 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires riptide_surge_tempo.
- **Maelstrom Rider** (`surge_cap`): Riptide Surge cooldown -3s and gives Strength I for 5s. Rank 1, cost 1 point(s) per rank; requires surge_shield, surge_heal.

### Whirlpool (`whirlpool`)

A current forms around you and drags nearby enemies inward.

- Cooldown: 18 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_whirlpool`

**Ability upgrades**

- **Quick Whirlpool** (`whirlpool_cooldown`): Whirlpool cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Whirlpool** (`whirlpool_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires whirlpool_cooldown.
- **Focused Whirlpool** (`whirlpool_branch_b`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires whirlpool_cooldown.
- **Deep Whirlpool** (`whirlpool_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires whirlpool_branch_a.
- **Refined Whirlpool** (`whirlpool_branch_b_plus`): Further improve power by 0.2 per rank. Rank 2, cost 1 point(s) per rank; requires whirlpool_branch_b.
- **Whirlpool Mastery** (`whirlpool_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires whirlpool_branch_a_plus, whirlpool_branch_b_plus.

### Tidal Wave (`tidal_wave`)

Send a powerful wave outward, throwing enemies back.

- Cooldown: 18 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_tidal_wave`

**Ability upgrades**

- **Quick Tidal Wave** (`tidal_wave_cooldown`): Tidal Wave cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Tidal Wave** (`tidal_wave_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires tidal_wave_cooldown.
- **Focused Tidal Wave** (`tidal_wave_branch_b`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires tidal_wave_cooldown.
- **Deep Tidal Wave** (`tidal_wave_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires tidal_wave_branch_a.
- **Refined Tidal Wave** (`tidal_wave_branch_b_plus`): Further improve power by 0.2 per rank. Rank 2, cost 1 point(s) per rank; requires tidal_wave_branch_b.
- **Tidal Wave Mastery** (`tidal_wave_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires tidal_wave_branch_a_plus, tidal_wave_branch_b_plus.

## Main skill tree

- **Current** (`current`): Riptide Surge launches you further per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Harpooner** (`harpooner`): +0.5 attack damage per rank while holding the trident. Rank 2, cost 1 point(s) per rank; requires current.
- **Tide Edge** (`tide_edge`): +5% trident damage per rank. Rank 3, cost 1 point(s) per rank; requires current.
- **Breaker** (`breaker`): Mobs you pass through during a surge take 6 damage. Rank 1, cost 1 point(s) per rank; requires tide_edge.
- **Undertow** (`undertow`): Trident hits have a 8% chance per rank to slow the target. Rank 3, cost 1 point(s) per rank; requires breaker.
- **Fish Feast** (`fish_feast`): Kills restore 1 hunger per rank. Rank 2, cost 1 point(s) per rank; requires breaker.
- **Leviathan** (`leviathan`): +25% damage against aquatic mobs. Rank 1, cost 1 point(s) per rank; requires undertow.
- **Squall** (`squall`): +10% trident damage per rank while it rains. Rank 3, cost 1 point(s) per rank; requires none.
- **Deep Lungs** (`drowned_lungs`): +2 oxygen per rank. Rank 2, cost 1 point(s) per rank; requires squall.
- **Coral Skin** (`coral_skin`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires squall.
- **Thunderhead** (`thunderhead`): Your surge ends with a lightning strike. Rank 1, cost 1 point(s) per rank; requires coral_skin.
- **Salt Blood** (`salt_blood`): Regeneration while in water. Rank 3, cost 1 point(s) per rank; requires thunderhead.
- **Sea Legs** (`sea_legs`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires thunderhead.
- **Kraken** (`kraken`): +4 max health and Strength I while in water. Rank 1, cost 1 point(s) per rank; requires salt_blood.
- **Plunder** (`plunder`): 10% chance per rank to find an extra item in loot chests. Rank 3, cost 1 point(s) per rank; requires none.
- **Diver** (`diver`): +20% mining speed underwater per rank. Rank 2, cost 1 point(s) per rank; requires plunder.
- **Swift Current** (`swift_current`): +15% water movement per rank. Rank 3, cost 1 point(s) per rank; requires plunder.
- **Salvage** (`salvage`): Drowned you kill can drop emeralds. Rank 1, cost 1 point(s) per rank; requires swift_current.
- **Sea Spray** (`spray`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires salvage.
- **Fair Winds** (`fair_winds`): +3% movement speed per rank. Rank 2, cost 1 point(s) per rank; requires salvage.
- **Storm Born** (`storm_born`): All cooldowns -12% and Speed I in the rain. Rank 1, cost 1 point(s) per rank; requires spray.
- **Unlock: Whirlpool** (`unlock_whirlpool`): Unlocks the Whirlpool ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Tidal Wave** (`unlock_tidal_wave`): Unlocks the Tidal Wave ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
