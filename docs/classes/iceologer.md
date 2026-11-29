# Iceologer

An illager mage from the snowy taiga who drops glaciers on anyone in the way.

| Field | Value |
|---|---|
| Stable ID | `iceologer` |
| Homeland | Snowy Taiga |
| Kit | Frost Crossbow |
| Behavior | `iceologer` |
| Arcana affinities | frostbite, seeker, stormbrand |

## Passive

Illagers, ravagers and vexes won't attack you. Powder snow can't freeze you.

## Weakness

Villagers won't trade with you and iron golems attack you on sight.

## Abilities

### Ice Chunk (`ice_chunk`)

Summon a block of ice over the mob you're looking at. It follows them, then crashes down.

- Cooldown: 10 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Ice Chunk** (`ice_chunk_tempo`): Ice Chunk cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Rime Guard** (`chunk_guard`): After Ice Chunk, Resistance I for 3s per rank. Rank 2, cost 1 point(s) per rank; requires ice_chunk_tempo.
- **Cold Rush** (`chunk_rush`): After Ice Chunk, Speed I for 3s per rank. Rank 2, cost 1 point(s) per rank; requires ice_chunk_tempo.
- **Glacier Fall** (`chunk_cap`): Ice Chunk cooldown -3s and it heals you 2 hearts. Rank 1, cost 1 point(s) per rank; requires chunk_guard, chunk_rush.

### Blizzard (`blizzard`)

Call a localized blizzard that freezes and damages nearby enemies.

- Cooldown: 24 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_blizzard`

**Ability upgrades**

- **Quick Blizzard** (`blizzard_cooldown`): Blizzard cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Blizzard** (`blizzard_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires blizzard_cooldown.
- **Focused Blizzard** (`blizzard_branch_b`): Damage +2 per rank. Rank 3, cost 1 point(s) per rank; requires blizzard_cooldown.
- **Deep Blizzard** (`blizzard_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires blizzard_branch_a.
- **Refined Blizzard** (`blizzard_branch_b_plus`): Further improve damage by 2 per rank. Rank 2, cost 1 point(s) per rank; requires blizzard_branch_b.
- **Blizzard Mastery** (`blizzard_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires blizzard_branch_a_plus, blizzard_branch_b_plus.

### Vex Summon (`vex_summon`)

Call a temporary vex to harass your enemies.

- Cooldown: 30 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_vex_summon`

**Ability upgrades**

- **Quick Vex Summon** (`vex_summon_cooldown`): Vex Summon cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Vex Summon** (`vex_summon_branch_a`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires vex_summon_cooldown.
- **Focused Vex Summon** (`vex_summon_branch_b`): Count +1 per rank. Rank 3, cost 1 point(s) per rank; requires vex_summon_cooldown.
- **Deep Vex Summon** (`vex_summon_branch_a_plus`): Further improve seconds by 1 per rank. Rank 3, cost 1 point(s) per rank; requires vex_summon_branch_a.
- **Refined Vex Summon** (`vex_summon_branch_b_plus`): Further improve count by 1 per rank. Rank 2, cost 1 point(s) per rank; requires vex_summon_branch_b.
- **Vex Summon Mastery** (`vex_summon_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires vex_summon_branch_a_plus, vex_summon_branch_b_plus.

## Main skill tree

- **Heavy Ice** (`heavy_ice`): Ice Chunk deals 2 more damage per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Cold Aim** (`cold_aim`): +5% damage per rank against monsters. Rank 2, cost 1 point(s) per rank; requires heavy_ice.
- **Frost Bolt** (`frost_bolt`): +5% bolt damage per rank. Rank 3, cost 1 point(s) per rank; requires heavy_ice.
- **Hailstorm** (`hailstorm`): Two more chunks fall around the target. Rank 1, cost 1 point(s) per rank; requires frost_bolt.
- **Frost Touch** (`frost_touch`): Bolts have a 10% chance per rank to freeze the target. Rank 3, cost 1 point(s) per rank; requires hailstorm.
- **Frozen Meal** (`frozen_meal`): Kills give 1 heart of absorption per rank for 10s. Rank 2, cost 1 point(s) per rank; requires hailstorm.
- **Illager Lord** (`illager_lord`): +20% damage against players and golems. Rank 1, cost 1 point(s) per rank; requires frost_touch.
- **Biting Cold** (`biting_cold`): Crushed mobs stay slowed 1s longer per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Cold Blood** (`cold_blood_ice`): Take 10% less freeze damage per rank. Rank 2, cost 1 point(s) per rank; requires biting_cold.
- **Frost Robes** (`frost_robes`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires biting_cold.
- **Frozen Solid** (`frozen_solid`): Crushed mobs are frozen in place for 1.5s. Rank 1, cost 1 point(s) per rank; requires frost_robes.
- **Evoker Ward** (`evoker_ward`): Take 10% less magic damage per rank. Rank 3, cost 1 point(s) per rank; requires frozen_solid.
- **Raid Captain** (`raid_captain`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires frozen_solid.
- **Winter Heart** (`winter_heart`): +4 max health and Resistance I in snowy taigas. Rank 1, cost 1 point(s) per rank; requires evoker_ward.
- **Chill Aura** (`chill_aura`): Hostile mobs within 2 blocks, +1 per rank, get Slowness I. Rank 3, cost 1 point(s) per rank; requires none.
- **Drift Step** (`drift_step`): +0.25 step height per rank. Rank 2, cost 1 point(s) per rank; requires chill_aura.
- **Ice Skate** (`ice_skate`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires chill_aura.
- **Winter Ward** (`winter_ward`): Casting Ice Chunk gives you Resistance I for 5s. Rank 1, cost 1 point(s) per rank; requires ice_skate.
- **Snow Fall** (`snow_fall`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires winter_ward.
- **Vex Luck** (`vex_luck`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires winter_ward.
- **Mob Vote** (`mob_vote`): All cooldowns -12% and Speed I in snowy taigas. Rank 1, cost 1 point(s) per rank; requires snow_fall.
- **Unlock: Blizzard** (`unlock_blizzard`): Unlocks the Blizzard ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Vex Summon** (`unlock_vex_summon`): Unlocks the Vex Summon ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
