# Sporeling

Grown, not born, on the quiet mushroom isles.

| Field | Value |
|---|---|
| Stable ID | `sporeling` |
| Homeland | Mushroom Fields |
| Kit | Spore Satchel |
| Behavior | `sporeling` |
| Arcana affinities | soul_siphon, magnetism, last_breath |

## Passive

Regeneration on mycelium. Hostile mobs can't spawn within 16 blocks of you. Poison hurts you half as much and your satchel hits can poison. Right-click your satchel for a meal.

## Weakness

You get hungry 15% faster.

## Abilities

### Spore Cloud (`spore_cloud`)

Burst into a cloud of spores that poisons and confuses mobs.

- Cooldown: 18 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Spore Cloud** (`spore_cloud_tempo`): Spore Cloud cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Dense Cloud** (`cloud_wide`): Spore Cloud radius +1 per rank. Rank 2, cost 1 point(s) per rank; requires spore_cloud_tempo.
- **Rejuvenate** (`cloud_regen`): After Spore Cloud, Regeneration I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires spore_cloud_tempo.
- **Sporestorm** (`cloud_cap`): Spore Cloud cooldown -4s and radius +2. Rank 1, cost 1 point(s) per rank; requires cloud_wide, cloud_regen.

### Mycelium Patch (`mycelium_patch`)

Create a restorative pulse that heals you and nearby allies.

- Cooldown: 22 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_mycelium_patch`

**Ability upgrades**

- **Quick Mycelium Patch** (`mycelium_patch_cooldown`): Mycelium Patch cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Mycelium Patch** (`mycelium_patch_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires mycelium_patch_cooldown.
- **Focused Mycelium Patch** (`mycelium_patch_branch_b`): Amount +2 per rank. Rank 3, cost 1 point(s) per rank; requires mycelium_patch_cooldown.
- **Deep Mycelium Patch** (`mycelium_patch_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires mycelium_patch_branch_a.
- **Refined Mycelium Patch** (`mycelium_patch_branch_b_plus`): Further improve amount by 2 per rank. Rank 2, cost 1 point(s) per rank; requires mycelium_patch_branch_b.
- **Mycelium Patch Mastery** (`mycelium_patch_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires mycelium_patch_branch_a_plus, mycelium_patch_branch_b_plus.

### Shroom Launch (`shroom_launch`)

Use a springy mushroom burst to launch yourself upward and forward.

- Cooldown: 14 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_shroom_launch`

**Ability upgrades**

- **Quick Shroom Launch** (`shroom_launch_cooldown`): Shroom Launch cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Shroom Launch** (`shroom_launch_branch_a`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires shroom_launch_cooldown.
- **Focused Shroom Launch** (`shroom_launch_branch_b`): Up +0.1 per rank. Rank 3, cost 1 point(s) per rank; requires shroom_launch_cooldown.
- **Deep Shroom Launch** (`shroom_launch_branch_a_plus`): Further improve power by 0.2 per rank. Rank 3, cost 1 point(s) per rank; requires shroom_launch_branch_a.
- **Refined Shroom Launch** (`shroom_launch_branch_b_plus`): Further improve up by 0.1 per rank. Rank 2, cost 1 point(s) per rank; requires shroom_launch_branch_b.
- **Shroom Launch Mastery** (`shroom_launch_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires shroom_launch_branch_a_plus, shroom_launch_branch_b_plus.

## Main skill tree

- **Spore Reach** (`spore_reach`): Spore Cloud radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Decay** (`decay`): Satchel hits heal 4% of the damage per rank. Rank 2, cost 1 point(s) per rank; requires spore_reach.
- **Spore Fist** (`spore_fist`): +0.5 attack damage per rank while holding the satchel. Rank 3, cost 1 point(s) per rank; requires spore_reach.
- **Choking Spores** (`choking`): Spore Cloud also slows mobs. Rank 1, cost 1 point(s) per rank; requires spore_fist.
- **Mold** (`mold`): Satchel hits have a 8% chance per rank to apply Weakness for 3s. Rank 3, cost 1 point(s) per rank; requires choking.
- **Rot Feast** (`rot_feast`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires choking.
- **Fruiting Body** (`fruiting`): +20% damage against undead. Rank 1, cost 1 point(s) per rank; requires mold.
- **Nourish** (`nourish`): Satchel meal cooldown -10s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Cushion Cap** (`cushion`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires nourish.
- **Spongy** (`spongy`): +1 max health per rank. Rank 3, cost 1 point(s) per rank; requires nourish.
- **Digest** (`digest`): Eating any food heals 2 hearts. Rank 1, cost 1 point(s) per rank; requires spongy.
- **Fungal Plate** (`fungal_plate`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires digest.
- **Colony** (`colony`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires digest.
- **Mycelium Mind** (`mycelium_mind`): +4 max health and Resistance I on mushroom fields. Rank 1, cost 1 point(s) per rank; requires fungal_plate.
- **Thick Cap** (`thick_cap`): Spore Cloud gives you 1 heart of absorption per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Gills** (`gills`): +1 oxygen per rank. Rank 2, cost 1 point(s) per rank; requires thick_cap.
- **Spore Drift** (`drift`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires thick_cap.
- **Mycelial Net** (`mycelial`): Your mob-free zone grows to 32 blocks. Rank 1, cost 1 point(s) per rank; requires drift.
- **Bounce Cap** (`bounce`): +5% jump strength per rank. Rank 3, cost 1 point(s) per rank; requires mycelial.
- **Symbiosis** (`symbiosis`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires mycelial.
- **Bloom Cycle** (`bloom_cycle`): All cooldowns -12%. Rank 1, cost 1 point(s) per rank; requires bounce.
- **Unlock: Mycelium Patch** (`unlock_mycelium_patch`): Unlocks the Mycelium Patch ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Shroom Launch** (`unlock_shroom_launch`): Unlocks the Shroom Launch ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
