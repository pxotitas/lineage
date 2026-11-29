# Hamon

The ripple of the sun, carried by your breath.

| Field | Value |
|---|---|
| Stable ID | `hamon` |
| Homeland | Sunflower Plains |
| Kit | None |
| Behavior | `hamon` |
| Arcana affinities | last_breath, momentum, ember_trail |

## Passive

Regeneration in sunlight and +20% damage against undead. Hamon fills up on its own, faster in the sun.

## Weakness

You can't breathe Hamon underwater, and water slows you.

## Abilities

### Sunlight Yellow Overdrive (`overdrive`)

A punch of pure sunlight. Uses 30 Hamon for full power and hits the undead twice as hard.

- Cooldown: 10 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Sunlight Yellow Overdrive** (`overdrive_tempo`): Sunlight Yellow Overdrive cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Sunlight** (`ov_power`): Overdrive deals 1.5 more damage per rank. Rank 2, cost 1 point(s) per rank; requires overdrive_tempo.
- **Efficient Breath** (`ov_cost`): Overdrive costs 5 less Hamon per rank. Rank 2, cost 1 point(s) per rank; requires overdrive_tempo.
- **Yellow Overdrive** (`ov_cap`): Overdrive hurts the undead even more and gives Strength I for 4s. Rank 1, cost 1 point(s) per rank; requires ov_power, ov_cost.

### Hamon Breathing (`hamon_breathing`)

Stand still and breathe: fills your Hamon bar and heals you while you hold still.

- Cooldown: 12 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Hamon Breathing** (`hamon_breathing_tempo`): Hamon Breathing cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Full Lungs** (`hb_gain`): Each breath gives 4 more Hamon per rank. Rank 2, cost 1 point(s) per rank; requires hamon_breathing_tempo.
- **Healing Ripple** (`hb_heal`): Each breath heals 0.25 more hearts per rank. Rank 2, cost 1 point(s) per rank; requires hamon_breathing_tempo.
- **Long Breath** (`hb_cap`): Breathing lasts 2s longer and its cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires hb_gain, hb_heal.
- **Quickstep** (`hamon_breathing_quickstep`): Casting Hamon Breathing grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires hb_gain.
- **Resonant Ward** (`hamon_breathing_ward`): Casting Hamon Breathing grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires hb_heal.

### Zoom Punch (`zoom_punch`)

Dislocate your arm to punch something 6 blocks away. Uses 15 Hamon for full power.

- Cooldown: 8 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Zoom Punch** (`zoom_punch_tempo`): Zoom Punch cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Snap** (`zp_power`): Zoom Punch deals 1.5 more damage per rank. Rank 2, cost 1 point(s) per rank; requires zoom_punch_tempo.
- **Longer Arm** (`zp_reach`): Zoom Punch reaches 1 block further per rank. Rank 2, cost 1 point(s) per rank; requires zoom_punch_tempo.
- **Free Ripple** (`zp_cap`): Zoom Punch costs 8 less Hamon and its cooldown drops 2s. Rank 1, cost 1 point(s) per rank; requires zp_power, zp_reach.
- **Quickstep** (`zoom_punch_quickstep`): Casting Zoom Punch grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires zp_power.
- **Resonant Ward** (`zoom_punch_ward`): Casting Zoom Punch grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires zp_reach.

## Main skill tree

- **Ripple** (`ripple`): +5% damage with an empty hand per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Sendo** (`sendo`): +0.5 attack damage per rank with an empty hand. Rank 2, cost 1 point(s) per rank; requires ripple.
- **Scarlet Overdrive** (`scarlet`): Hits have a 8% chance per rank to set the target on fire for 2s. Rank 3, cost 1 point(s) per rank; requires ripple.
- **Turquoise Blue** (`turquoise`): Hits heal you for 6% of the damage. Rank 1, cost 1 point(s) per rank; requires scarlet.
- **Metal Silver** (`metal_silver`): +6% damage per rank against monsters. Rank 3, cost 1 point(s) per rank; requires turquoise.
- **Clacker Volley** (`clacker`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires turquoise.
- **Fist of the Sun** (`sun_fist`): +20% damage in the Sunflower Plains. Rank 1, cost 1 point(s) per rank; requires metal_silver.
- **Deep Breath** (`breath`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Stone Mask Hunter** (`mask_of_stone`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires breath.
- **Pillar Guard** (`pillar_guard`): Take 8% less projectile damage per rank. Rank 3, cost 1 point(s) per rank; requires breath.
- **Inner Sun** (`inner_sun`): Hamon refills 0.5 faster per second. Rank 1, cost 1 point(s) per rank; requires pillar_guard.
- **Rooted Stance** (`rooted_stance`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires inner_sun.
- **Training** (`training`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires inner_sun.
- **Ultimate Breath** (`ultimate_breath`): +6 max health. Rank 1, cost 1 point(s) per rank; requires rooted_stance.
- **Sun Step** (`sun_step`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Ripple Walk** (`ripple_walk`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires sun_step.
- **Water Walk** (`water_walk`): +0.25 step height per rank. Rank 3, cost 1 point(s) per rank; requires sun_step.
- **Sunflower** (`sunflower`): Speed I in the Sunflower Plains. Rank 1, cost 1 point(s) per rank; requires water_walk.
- **Rhythm** (`breath_rhythm`): All cooldowns -4% per rank. Rank 3, cost 1 point(s) per rank; requires sunflower.
- **Lucky Clover** (`lucky_clover`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires sunflower.
- **Sunlight Body** (`sunlight_body`): All cooldowns -10% and Regeneration in the Sunflower Plains. Rank 1, cost 1 point(s) per rank; requires breath_rhythm.
- **Apex Mastery** (`late_mastery`): +5% damage with your lineage item per rank. Rank 1, cost 2 point(s) per rank; requires sendo.
- **Unyielding** (`unyielding`): Take 5% less damage from all sources. Rank 1, cost 2 point(s) per rank; requires ripple_walk.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
