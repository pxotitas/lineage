# Spin

A jockey who learned the Golden Spin.

| Field | Value |
|---|---|
| Stable ID | `spin` |
| Homeland | Plains |
| Kit | Steel Ball |
| Behavior | `spin` |
| Arcana affinities | ricochet, boomerang, seeker |

## Passive

Speed I while riding. Your spins deal 50% more while riding or sprinting.

## Weakness

1 fewer heart.

## Abilities

### Steel Ball (`steel_ball`)

Throw a spinning steel ball. The target twitches and slows, and the ball comes back to you.

- Cooldown: 6 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Steel Ball** (`steel_ball_tempo`): Steel Ball cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Heavier Ball** (`sb_weight`): Steel Ball deals 1 more damage per rank. Rank 2, cost 1 point(s) per rank; requires steel_ball_tempo.
- **Nerve Spin** (`sb_spasm`): Spasms last 0.5s longer per rank. Rank 2, cost 1 point(s) per rank; requires steel_ball_tempo.
- **Fastball** (`sb_cap`): Steel Ball flies faster and its cooldown drops 1s. Rank 1, cost 1 point(s) per rank; requires sb_weight, sb_spasm.

### Golden Spin (`golden_spin`)

A perfect throw that pierces everything in a line. Stronger while riding or sprinting.

- Cooldown: 16 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Golden Spin** (`golden_spin_tempo`): Golden Spin cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Golden Rectangle** (`gs_power`): Golden Spin deals 2 more damage per rank. Rank 2, cost 1 point(s) per rank; requires golden_spin_tempo.
- **Long Throw** (`gs_range`): Golden Spin flies 5 blocks further per rank. Rank 2, cost 1 point(s) per rank; requires golden_spin_tempo.
- **Horse Power** (`gs_cap`): Riding and sprinting bonus +30% and Golden Spin cooldown -3s. Rank 1, cost 1 point(s) per rank; requires gs_power, gs_range.
- **Quickstep** (`golden_spin_quickstep`): Casting Golden Spin grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires gs_power.
- **Resonant Ward** (`golden_spin_ward`): Casting Golden Spin grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires gs_range.

### Healing Spin (`healing_spin`)

Turn the spin on yourself: heal, shake off harmful effects and regenerate.

- Cooldown: 25 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Healing Spin** (`healing_spin_tempo`): Healing Spin cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Mending Spin** (`hs_heal`): Healing Spin heals 1 more heart per rank. Rank 2, cost 1 point(s) per rank; requires healing_spin_tempo.
- **Steady Spin** (`hs_regen`): Regeneration lasts 2s longer per rank. Rank 2, cost 1 point(s) per rank; requires healing_spin_tempo.
- **Second Life** (`hs_cap`): Healing Spin cooldown -6s and gives 2 hearts of absorption. Rank 1, cost 1 point(s) per rank; requires hs_heal, hs_regen.
- **Quickstep** (`healing_spin_quickstep`): Casting Healing Spin grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires hs_heal.
- **Resonant Ward** (`healing_spin_ward`): Casting Healing Spin grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires hs_regen.

## Main skill tree

- **Rotation** (`rotation`): +5% damage with any weapon per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Scan** (`scan`): +0.5 attack damage per rank with any weapon. Rank 2, cost 1 point(s) per rank; requires rotation.
- **Spasm** (`spasm`): Hits have a 8% chance per rank to daze the target for 2s. Rank 3, cost 1 point(s) per rank; requires rotation.
- **Golden Ratio** (`golden_ratio`): Hits heal you for 6% of the damage. Rank 1, cost 1 point(s) per rank; requires spasm.
- **Infinite Rotation** (`infinite_rotation`): +6% damage per rank against monsters. Rank 3, cost 1 point(s) per rank; requires golden_ratio.
- **Zeppeli** (`zeppeli`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires golden_ratio.
- **Ball Breaker** (`ball_breaker`): +20% damage in the Plains. Rank 1, cost 1 point(s) per rank; requires infinite_rotation.
- **Jockey** (`jockey`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Reins** (`reins`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires jockey.
- **Saddle Sore** (`saddle_sore`): Take 8% less projectile damage per rank. Rank 3, cost 1 point(s) per rank; requires jockey.
- **Steel Body** (`steel_body`): Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires saddle_sore.
- **Stirrups** (`stirrups`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires steel_body.
- **Race Log** (`race_log`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires steel_body.
- **Holy Corpse** (`corpse_part`): +6 max health. Rank 1, cost 1 point(s) per rank; requires stirrups.
- **Gallop** (`gallop`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Clean Dismount** (`dismount`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires gallop.
- **Hurdle** (`hurdle`): +0.25 step height per rank. Rank 3, cost 1 point(s) per rank; requires gallop.
- **Steel Ball Run** (`steel_run`): Speed I in the Plains. Rank 1, cost 1 point(s) per rank; requires hurdle.
- **Pacing** (`pacing`): All cooldowns -4% per rank. Rank 3, cost 1 point(s) per rank; requires steel_run.
- **Horseshoe** (`horseshoe_luck`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires steel_run.
- **Finish Line** (`finish_line`): All cooldowns -10% and Regeneration in the Plains. Rank 1, cost 1 point(s) per rank; requires pacing.
- **Apex Mastery** (`late_mastery`): +5% damage with your lineage item per rank. Rank 1, cost 2 point(s) per rank; requires scan.
- **Unyielding** (`unyielding`): Take 5% less damage from all sources. Rank 1, cost 2 point(s) per rank; requires dismount.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
