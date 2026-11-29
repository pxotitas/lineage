# November Rain

A Stand that turns rain into hammers.

| Field | Value |
|---|---|
| Stable ID | `november_rain` |
| Homeland | Sparse Jungle |
| Kit | None |
| Behavior | `november_rain` |
| Arcana affinities | tidecaller, frostbite, anchor |

## Passive

Rain heals you and gives you Strength I. Your Stand hits for +2 with an empty hand.

## Weakness

Dry air: Weakness I in the Nether.

## Abilities

### Heavy Rain (`heavy_rain`)

A column of crushing rain falls on the target, hurting and slowing it. It never touches you.

- Cooldown: 12 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Heavy Rain** (`heavy_rain_tempo`): Heavy Rain cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Heavy Drops** (`hr_drops`): Each drop deals 0.5 more damage per rank. Rank 2, cost 1 point(s) per rank; requires heavy_rain_tempo.
- **Long Shower** (`hr_long`): Heavy Rain lasts 1s longer per rank. Rank 2, cost 1 point(s) per rank; requires heavy_rain_tempo.
- **Torrent** (`hr_cap`): Heavy Rain reaches 8 blocks further and its cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires hr_drops, hr_long.

### Downpour (`downpour`)

A curtain of rain around you knocks every enemy projectile out of the air.

- Cooldown: 20 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Downpour** (`downpour_tempo`): Downpour cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Wide Curtain** (`dp_wide`): Downpour radius +1 per rank. Rank 2, cost 1 point(s) per rank; requires downpour_tempo.
- **Steady Rain** (`dp_long`): Downpour lasts 2s longer per rank. Rank 2, cost 1 point(s) per rank; requires downpour_tempo.
- **Wall of Water** (`dp_cap`): Downpour cooldown -4s and casting it gives Resistance I for 6s. Rank 1, cost 1 point(s) per rank; requires dp_wide, dp_long.
- **Quickstep** (`downpour_quickstep`): Casting Downpour grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires dp_wide.
- **Resonant Ward** (`downpour_ward`): Casting Downpour grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires dp_long.

### Crush (`crush`)

One huge drop crushes a single target into the ground, or smashes the block you look at.

- Cooldown: 14 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Crush** (`crush_tempo`): Crush cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Weight of Water** (`cr_weight`): Crush deals 2 more damage per rank. Rank 2, cost 1 point(s) per rank; requires crush_tempo.
- **Erosion** (`cr_break`): Crush breaks harder blocks per rank. Rank 2, cost 1 point(s) per rank; requires crush_tempo.
- **Pinned** (`cr_cap`): Crush pins for 2s longer and its cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires cr_weight, cr_break.
- **Quickstep** (`crush_quickstep`): Casting Crush grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires cr_weight.
- **Resonant Ward** (`crush_ward`): Casting Crush grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires cr_break.

## Main skill tree

- **Drizzle** (`drizzle`): +5% damage with an empty hand per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Hail Fist** (`hail_fist`): +0.5 attack damage per rank with an empty hand. Rank 2, cost 1 point(s) per rank; requires drizzle.
- **Soaked** (`soaked`): Hits have a 8% chance per rank to slow the target for 2s. Rank 3, cost 1 point(s) per rank; requires drizzle.
- **Drink the Deluge** (`deluge_drink`): Hits heal you for 6% of the damage. Rank 1, cost 1 point(s) per rank; requires soaked.
- **Flood** (`flood`): +6% damage per rank against monsters. Rank 3, cost 1 point(s) per rank; requires deluge_drink.
- **Cloudburst** (`cloudburst`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires deluge_drink.
- **Monsoon** (`monsoon`): +20% damage in the Sparse Jungle. Rank 1, cost 1 point(s) per rank; requires flood.
- **Wet Skin** (`wet_skin`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Puddle** (`puddle`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires wet_skin.
- **Raincoat** (`raincoat`): Take 8% less projectile damage per rank. Rank 3, cost 1 point(s) per rank; requires wet_skin.
- **Shelter** (`shelter`): Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires raincoat.
- **Mudslide** (`mudslide`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires shelter.
- **Forecast** (`forecast`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires shelter.
- **Eye of the Storm** (`eye_of_storm`): +6 max health. Rank 1, cost 1 point(s) per rank; requires mudslide.
- **Runoff** (`runoff`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Splash Down** (`splash_down`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires runoff.
- **Stream** (`stream`): +0.25 step height per rank. Rank 3, cost 1 point(s) per rank; requires runoff.
- **Jungle Mist** (`jungle_mist`): Speed I in the Sparse Jungle. Rank 1, cost 1 point(s) per rank; requires stream.
- **Petrichor** (`petrichor`): All cooldowns -4% per rank. Rank 3, cost 1 point(s) per rank; requires jungle_mist.
- **Rainbow** (`rainbow`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires jungle_mist.
- **Endless Rain** (`endless_rain`): All cooldowns -10% and Regeneration in the Sparse Jungle. Rank 1, cost 1 point(s) per rank; requires petrichor.
- **Apex Mastery** (`late_mastery`): +5% damage with your lineage item per rank. Rank 1, cost 2 point(s) per rank; requires hail_fist.
- **Unyielding** (`unyielding`): Take 5% less damage from all sources. Rank 1, cost 2 point(s) per rank; requires splash_down.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
