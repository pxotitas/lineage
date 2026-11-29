# The World

A vampire lord who learned to seize the seconds themselves.

| Field | Value |
|---|---|
| Stable ID | `world` |
| Homeland | Dark Forest |
| Kit | Vampire's Knife |
| Behavior | `world` |
| Arcana affinities | recall, momentum, phase_step |

## Passive

Regeneration I at night. Melee hits heal you for 10% of the damage.

## Weakness

Weakness I in direct sunlight.

## Abilities

### Za Warudo (`za_warudo`)

Stop time. Everything within 20 blocks freezes for 3s, growing to 200 blocks and 9s at max level. Damage you deal lands when time flows again.

- Cooldown: 120 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Za Warudo** (`za_warudo_tempo`): Za Warudo cooldown -5s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Toki wo Tomare** (`zw_haste`): Stopping time gives Speed II for 4s per rank. Rank 2, cost 1 point(s) per rank; requires za_warudo_tempo.
- **Muda Muda** (`zw_strength`): Stopping time gives Strength I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires za_warudo_tempo.
- **Toki wa Ugokidasu** (`zw_cap`): Za Warudo cooldown -15s and gives 4 hearts of absorption. Rank 1, cost 1 point(s) per rank; requires zw_haste, zw_strength.

### Knife Throw (`knife_throw`)

Throw a quick volley of knives toward the direction you face.

- Cooldown: 14 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_knife_throw`

**Ability upgrades**

- **Quick Knife Throw** (`knife_throw_cooldown`): Knife Throw cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Knife Throw** (`knife_throw_branch_a`): Count +1 per rank. Rank 3, cost 1 point(s) per rank; requires knife_throw_cooldown.
- **Focused Knife Throw** (`knife_throw_branch_b`): Speed +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires knife_throw_cooldown.
- **Deep Knife Throw** (`knife_throw_branch_a_plus`): Further improve count by 1 per rank. Rank 3, cost 1 point(s) per rank; requires knife_throw_branch_a.
- **Refined Knife Throw** (`knife_throw_branch_b_plus`): Further improve speed by 0.2 per rank. Rank 2, cost 1 point(s) per rank; requires knife_throw_branch_b.
- **Knife Throw Mastery** (`knife_throw_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires knife_throw_branch_a_plus, knife_throw_branch_b_plus.

### Road Roller (`road_roller`)

Leap and crash down with a devastating shockwave around you.

- Cooldown: 28 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_road_roller`

**Ability upgrades**

- **Quick Road Roller** (`road_roller_cooldown`): Road Roller cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Road Roller** (`road_roller_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires road_roller_cooldown.
- **Focused Road Roller** (`road_roller_branch_b`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires road_roller_cooldown.
- **Deep Road Roller** (`road_roller_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires road_roller_branch_a.
- **Refined Road Roller** (`road_roller_branch_b_plus`): Further improve power by 0.2 per rank. Rank 2, cost 1 point(s) per rank; requires road_roller_branch_b.
- **Road Roller Mastery** (`road_roller_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires road_roller_branch_a_plus, road_roller_branch_b_plus.

## Main skill tree

- **Chronos** (`chronos`): Za Warudo cooldown -10s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Stand Rush** (`stand_rush`): +4% attack speed per rank. Rank 2, cost 1 point(s) per rank; requires chronos.
- **MUDA** (`muda`): +5% damage per rank. Rank 3, cost 1 point(s) per rank; requires chronos.
- **Counterpart** (`counterpart`): You can move for 2s inside another World's stopped time. Rank 1, cost 1 point(s) per rank; requires muda.
- **Vampire Fang** (`vampire_fang`): Hits have a 6% chance per rank to apply Weakness for 3s. Rank 3, cost 1 point(s) per rank; requires counterpart.
- **Blood Feast** (`blood_feast`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires counterpart.
- **WRYYY** (`wryyy`): +20% damage at night. Rank 1, cost 1 point(s) per rank; requires vampire_fang.
- **Knife Barrage** (`knife_barrage`): Swinging your blade in stopped time throws 1 knife per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Sunshade** (`sun_shade`): Take 10% less fire damage per rank. Rank 2, cost 1 point(s) per rank; requires knife_barrage.
- **Undying** (`undying`): +1 max health per rank. Rank 3, cost 1 point(s) per rank; requires knife_barrage.
- **Road Roller** (`road_roller`): Damage dealt in stopped time lands 25% harder. Rank 1, cost 1 point(s) per rank; requires undying.
- **Stone Mask** (`dio_skin`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires road_roller.
- **Diary** (`diary`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires road_roller.
- **Body of Heaven** (`heaven_body`): +6 max health and Resistance I at night. Rank 1, cost 1 point(s) per rank; requires dio_skin.
- **Blood Drain** (`blood_drain`): Melee hits heal another 5% of the damage per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Stand Reach** (`far_reach`): +0.5 entity reach per rank. Rank 2, cost 1 point(s) per rank; requires blood_drain.
- **Vampire Step** (`vampire_step`): +3% movement speed per rank at night. Rank 3, cost 1 point(s) per rank; requires blood_drain.
- **Night Lord** (`night_lord`): Strength I at night. Rank 1, cost 1 point(s) per rank; requires vampire_step.
- **Levitate** (`levitate`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires night_lord.
- **Over Heaven** (`the_world_over`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires night_lord.
- **Time Master** (`time_master`): All cooldowns -10%. Rank 1, cost 1 point(s) per rank; requires levitate.
- **Unlock: Knife Throw** (`unlock_knife_throw`): Unlocks the Knife Throw ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Road Roller** (`unlock_road_roller`): Unlocks the Road Roller ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
