# Deepdelver

A miner who was born under the stone and never left.

| Field | Value |
|---|---|
| Stable ID | `deepdelver` |
| Homeland | Dripstone Caves |
| Kit | Delver's Pick |
| Behavior | `deepdelver` |
| Arcana affinities | vein_seeker, excavation, smelting_touch |

## Passive

Night Vision and Haste I underground, where you also deal 15% more damage.

## Weakness

Weakness I in direct sunlight.

## Abilities

### Tremor (`tremor`)

Slam the ground, knocking up and stunning mobs around you.

- Cooldown: 18 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Tremor** (`tremor_tempo`): Tremor cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Braced** (`tremor_guard`): After Tremor, Resistance I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires tremor_tempo.
- **Rush** (`tremor_rush`): After Tremor, Haste II and Speed I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires tremor_tempo.
- **Earthshaker** (`tremor_cap`): Tremor cooldown -4s and it gives 3 hearts of absorption. Rank 1, cost 1 point(s) per rank; requires tremor_guard, tremor_rush.

### Seismic Sense (`seismic_sense`)

Reveal nearby hostile creatures with a brief glowing pulse.

- Cooldown: 22 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_seismic_sense`

**Ability upgrades**

- **Quick Seismic Sense** (`seismic_sense_cooldown`): Seismic Sense cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Seismic Sense** (`seismic_sense_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires seismic_sense_cooldown.
- **Focused Seismic Sense** (`seismic_sense_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires seismic_sense_cooldown.
- **Deep Seismic Sense** (`seismic_sense_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires seismic_sense_branch_a.
- **Refined Seismic Sense** (`seismic_sense_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires seismic_sense_branch_b.
- **Seismic Sense Mastery** (`seismic_sense_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires seismic_sense_branch_a_plus, seismic_sense_branch_b_plus.

### Cave-In (`cave_in`)

A shockwave erupts from the ground, damaging and launching nearby enemies.

- Cooldown: 20 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_cave_in`

**Ability upgrades**

- **Quick Cave-In** (`cave_in_cooldown`): Cave-In cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Cave-In** (`cave_in_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires cave_in_cooldown.
- **Focused Cave-In** (`cave_in_branch_b`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires cave_in_cooldown.
- **Deep Cave-In** (`cave_in_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires cave_in_branch_a.
- **Refined Cave-In** (`cave_in_branch_b_plus`): Further improve power by 0.2 per rank. Rank 2, cost 1 point(s) per rank; requires cave_in_branch_b.
- **Cave-In Mastery** (`cave_in_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires cave_in_branch_a_plus, cave_in_branch_b_plus.

## Main skill tree

- **Rich Vein** (`rich_vein`): 10% chance per rank for ores to drop double. Rank 3, cost 1 point(s) per rank; requires none.
- **Miner's Eye** (`miners_eye`): +0.5 block reach per rank. Rank 2, cost 1 point(s) per rank; requires rich_vein.
- **Pick Fighter** (`pick_fighter`): +0.5 attack damage per rank while holding the pick. Rank 3, cost 1 point(s) per rank; requires rich_vein.
- **Prospector** (`prospector`): Mining ores gives double lineage XP. Rank 1, cost 1 point(s) per rank; requires pick_fighter.
- **Rockfall** (`rockfall`): Pick hits have a 8% chance per rank to slow the target. Rank 3, cost 1 point(s) per rank; requires prospector.
- **Ore Glutton** (`ore_glutton`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires prospector.
- **Cave King** (`cave_king`): +20% damage underground. Rank 1, cost 1 point(s) per rank; requires rockfall.
- **Sturdy** (`sturdy`): 20% chance per rank for tools to not lose durability. Rank 3, cost 1 point(s) per rank; requires none.
- **Blast Proof** (`blast_proof`): Take 12% less explosion damage per rank. Rank 2, cost 1 point(s) per rank; requires sturdy.
- **Stone Skin** (`stone_skin`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires sturdy.
- **Tempered** (`tempered`): Your pickaxe gets +1 Efficiency. Rank 1, cost 1 point(s) per rank; requires stone_skin.
- **Bedrock** (`bedrock`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires tempered.
- **Dust Lungs** (`dust_lungs`): +1 oxygen per rank. Rank 2, cost 1 point(s) per rank; requires tempered.
- **Golem Heart** (`golem_heart`): +4 max health and Resistance I underground. Rank 1, cost 1 point(s) per rank; requires bedrock.
- **Aftershock** (`aftershock`): Tremor radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Climber** (`climber`): +0.25 step height per rank. Rank 2, cost 1 point(s) per rank; requires aftershock.
- **Tunnel Rat** (`tunnel_rat`): +3% movement speed per rank underground. Rank 3, cost 1 point(s) per rank; requires aftershock.
- **Fault Line** (`fault_line`): Tremor deals 4 more damage. Rank 1, cost 1 point(s) per rank; requires tunnel_rat.
- **Cave Drop** (`cave_drop`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires fault_line.
- **Lucky Strike** (`lucky_strike`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires fault_line.
- **Deep Haste** (`deep_haste`): Haste II underground and all cooldowns -10%. Rank 1, cost 1 point(s) per rank; requires cave_drop.
- **Unlock: Seismic Sense** (`unlock_seismic_sense`): Unlocks the Seismic Sense ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Cave-In** (`unlock_cave_in`): Unlocks the Cave-In ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
