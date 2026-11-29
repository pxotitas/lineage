# Jungle Shaman

A spirit-speaker of the deep jungle, quick in the canopy.

| Field | Value |
|---|---|
| Stable ID | `jungle_shaman` |
| Homeland | Jungle |
| Kit | Blowpipe |
| Behavior | `jungle_shaman` |
| Arcana affinities | seeker, amber, harvest |

## Passive

Your blowpipe darts poison. Jump Boost in jungles, no fall damage on leaves. Starts with a parrot.

## Weakness

Explosions deal 50% more damage.

## Abilities

### Spirit Totem (`spirit_totem`)

Raise a totem that heals players and poisons mobs around it.

- Cooldown: 25 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Spirit Totem** (`spirit_totem_tempo`): Spirit Totem cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Totem Ward** (`totem_ward`): After Spirit Totem, Resistance I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires spirit_totem_tempo.
- **Vigor** (`totem_vigor`): After Spirit Totem, Strength I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires spirit_totem_tempo.
- **Great Spirit** (`totem_cap`): Spirit Totem cooldown -5s and it gives 3 hearts of absorption. Rank 1, cost 1 point(s) per rank; requires totem_ward, totem_vigor.

### Vine Swing (`vine_swing`)

Launch yourself forward in a sweeping arc.

- Cooldown: 14 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_vine_swing`

**Ability upgrades**

- **Quick Vine Swing** (`vine_swing_cooldown`): Vine Swing cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Vine Swing** (`vine_swing_branch_a`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires vine_swing_cooldown.
- **Focused Vine Swing** (`vine_swing_branch_b`): Up +0.1 per rank. Rank 3, cost 1 point(s) per rank; requires vine_swing_cooldown.
- **Deep Vine Swing** (`vine_swing_branch_a_plus`): Further improve power by 0.2 per rank. Rank 3, cost 1 point(s) per rank; requires vine_swing_branch_a.
- **Refined Vine Swing** (`vine_swing_branch_b_plus`): Further improve up by 0.1 per rank. Rank 2, cost 1 point(s) per rank; requires vine_swing_branch_b.
- **Vine Swing Mastery** (`vine_swing_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires vine_swing_branch_a_plus, vine_swing_branch_b_plus.

### Poison Fog (`poison_fog`)

Release a toxic cloud that poisons and weakens nearby enemies.

- Cooldown: 20 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_poison_fog`

**Ability upgrades**

- **Quick Poison Fog** (`poison_fog_cooldown`): Poison Fog cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Poison Fog** (`poison_fog_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires poison_fog_cooldown.
- **Focused Poison Fog** (`poison_fog_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires poison_fog_cooldown.
- **Deep Poison Fog** (`poison_fog_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires poison_fog_branch_a.
- **Refined Poison Fog** (`poison_fog_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires poison_fog_branch_b.
- **Poison Fog Mastery** (`poison_fog_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires poison_fog_branch_a_plus, poison_fog_branch_b_plus.

## Main skill tree

- **Toxin** (`toxin`): Dart poison lasts 2s longer per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Fang Paste** (`fang_paste`): +5% damage per rank against monsters. Rank 2, cost 1 point(s) per rank; requires toxin.
- **Dart Tip** (`dart_tip`): +5% dart damage per rank. Rank 3, cost 1 point(s) per rank; requires toxin.
- **Rot** (`rot`): Poisoned mobs take +20% damage from you. Rank 1, cost 1 point(s) per rank; requires dart_tip.
- **Curare** (`curare`): Darts have a 8% chance per rank to slow the target. Rank 3, cost 1 point(s) per rank; requires rot.
- **Offering** (`offering`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires rot.
- **Jaguar** (`jaguar`): +20% damage at night. Rank 1, cost 1 point(s) per rank; requires curare.
- **Leap** (`leap`): Stronger Jump Boost in jungles per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Jungle Blood** (`jungle_blood`): Take 10% less poison damage per rank. Rank 2, cost 1 point(s) per rank; requires leap.
- **Vine Armor** (`vine_armor`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires leap.
- **Glide** (`glide`): Sneak in mid-air to fall slowly. Rank 1, cost 1 point(s) per rank; requires vine_armor.
- **Blast Ward** (`blast_ward`): Take 10% less explosion damage per rank (eases your weakness). Rank 3, cost 1 point(s) per rank; requires glide.
- **Elder** (`elder`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires glide.
- **Spirit Host** (`spirit_host`): +4 max health and Regeneration in jungles. Rank 1, cost 1 point(s) per rank; requires blast_ward.
- **Ancestors** (`ancestors`): Spirit Totem lasts 2s longer per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Tree Climber** (`tree_climber`): +0.25 step height per rank. Rank 2, cost 1 point(s) per rank; requires ancestors.
- **Canopy Run** (`canopy_run`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires ancestors.
- **Spirit Bloom** (`spirit_bloom`): Spirit Totem also gives Regeneration II. Rank 1, cost 1 point(s) per rank; requires canopy_run.
- **Vine Catch** (`vine_catch`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires spirit_bloom.
- **Parrot Luck** (`parrot_luck`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires spirit_bloom.
- **Ancestral** (`ancestral`): All cooldowns -12% and Speed I in jungles. Rank 1, cost 1 point(s) per rank; requires vine_catch.
- **Unlock: Vine Swing** (`unlock_vine_swing`): Unlocks the Vine Swing ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Poison Fog** (`unlock_poison_fog`): Unlocks the Poison Fog ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
