# C-Moon

A Stand that turns gravity inside out.
Master it completely and it evolves.

| Field | Value |
|---|---|
| Stable ID | `c_moon` |
| Homeland | Stony Peaks |
| Kit | None |
| Behavior | `c_moon` |
| Arcana affinities | graviton, featherstep, updraft |

## Passive

Gravity bends around you: half fall damage and +2 damage with an empty hand.

## Weakness

Explosions hurt you 30% more.

## Abilities

### Gravity Inversion (`gravity_inversion`)

Punch the target and turn its gravity upside down: it floats away, then falls.

- Cooldown: 10 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Gravity Inversion** (`gravity_inversion_tempo`): Gravity Inversion cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Heavy Punch** (`gi_power`): Gravity Inversion deals 1.5 more damage per rank. Rank 2, cost 1 point(s) per rank; requires gravity_inversion_tempo.
- **Long Fall** (`gi_long`): The target floats 0.5s longer per rank. Rank 2, cost 1 point(s) per rank; requires gravity_inversion_tempo.
- **Skyward** (`gi_cap`): The target flies up faster and the cooldown drops 2s. Rank 1, cost 1 point(s) per rank; requires gi_power, gi_long.

### Gravity Field (`gravity_field`)

For a few seconds, mobs and items around you fall toward you.

- Cooldown: 15 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Gravity Field** (`gravity_field_tempo`): Gravity Field cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Wide Field** (`gf_wide`): Gravity Field reaches 2 blocks further per rank. Rank 2, cost 1 point(s) per rank; requires gravity_field_tempo.
- **Strong Pull** (`gf_pull`): Gravity Field pulls harder per rank. Rank 2, cost 1 point(s) per rank; requires gravity_field_tempo.
- **Black Hole** (`gf_cap`): Gravity Field lasts 2s longer and its cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires gf_wide, gf_pull.
- **Quickstep** (`gravity_field_quickstep`): Casting Gravity Field grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires gf_wide.
- **Resonant Ward** (`gravity_field_ward`): Casting Gravity Field grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires gf_pull.

### Wall Walk (`wall_walk`)

Walk up walls for a few seconds. Look straight up to fall onto the ceiling.

- Cooldown: 20 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Wall Walk** (`wall_walk_tempo`): Wall Walk cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Walk** (`ww_long`): Wall Walk lasts 2s longer per rank. Rank 2, cost 1 point(s) per rank; requires wall_walk_tempo.
- **Moonwalk** (`ww_speed`): Casting Wall Walk gives Speed I for 6s per rank. Rank 2, cost 1 point(s) per rank; requires wall_walk_tempo.
- **Upside Down World** (`ww_cap`): Wall Walk lasts 3s longer and its cooldown drops 5s. Rank 1, cost 1 point(s) per rank; requires ww_long, ww_speed.
- **Quickstep** (`wall_walk_quickstep`): Casting Wall Walk grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires ww_long.
- **Resonant Ward** (`wall_walk_ward`): Casting Wall Walk grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires ww_speed.

## Main skill tree

- **Inversion** (`inversion`): +5% damage with an empty hand per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Heavy Hand** (`heavy_hand`): +0.5 attack damage per rank with an empty hand. Rank 2, cost 1 point(s) per rank; requires inversion.
- **Inside Out** (`turn_inside`): Hits have a 8% chance per rank to lift the target for 2s. Rank 3, cost 1 point(s) per rank; requires inversion.
- **Orbit** (`orbit`): Hits heal you for 6% of the damage. Rank 1, cost 1 point(s) per rank; requires turn_inside.
- **Event Horizon** (`event_horizon`): +6% damage per rank against monsters. Rank 3, cost 1 point(s) per rank; requires orbit.
- **New Moon** (`new_moon`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires orbit.
- **Singularity** (`singularity`): +20% damage in the Stony Peaks. Rank 1, cost 1 point(s) per rank; requires event_horizon.
- **Center of Mass** (`center_mass`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Dense** (`dense`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires center_mass.
- **Deflect** (`deflect`): Take 8% less projectile damage per rank. Rank 3, cost 1 point(s) per rank; requires center_mass.
- **Lunar Shell** (`lunar_shell`): Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires deflect.
- **Anchor Point** (`anchor_point`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires lunar_shell.
- **Green Baby** (`green_baby`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires lunar_shell.
- **Full Moon** (`full_moon`): +6 max health. Rank 1, cost 1 point(s) per rank; requires anchor_point.
- **Low Gravity** (`low_gravity`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Feather Fall** (`feather_fall`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires low_gravity.
- **Moon Step** (`moon_step`): +0.25 step height per rank. Rank 3, cost 1 point(s) per rank; requires low_gravity.
- **Peak Climber** (`peak_climber`): Speed I in the Stony Peaks. Rank 1, cost 1 point(s) per rank; requires moon_step.
- **Tidal Lock** (`tide_lock`): All cooldowns -4% per rank. Rank 3, cost 1 point(s) per rank; requires peak_climber.
- **Cosmic Luck** (`cosmic_luck`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires peak_climber.
- **Escape Velocity** (`escape_velocity`): All cooldowns -10% and Regeneration in the Stony Peaks. Rank 1, cost 1 point(s) per rank; requires tide_lock.
- **Apex Mastery** (`late_mastery`): +5% damage with your lineage item per rank. Rank 1, cost 2 point(s) per rank; requires heavy_hand.
- **Unyielding** (`unyielding`): Take 5% less damage from all sources. Rank 1, cost 2 point(s) per rank; requires feather_fall.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
