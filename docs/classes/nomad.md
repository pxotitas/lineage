# Nomad

A wanderer of the dunes who never runs out of road.

| Field | Value |
|---|---|
| Stable ID | `nomad` |
| Homeland | Desert |
| Kit | Dune Bow |
| Behavior | `nomad` |
| Arcana affinities | ricochet, seeker, featherstep |

## Passive

Heat and fire deal half damage. Husks leave you alone.

## Weakness

Slowness I in cold biomes.

## Abilities

### Sandstorm (`sandstorm`)

Raise a sandstorm around you that blinds and slows mobs for 4s.

- Cooldown: 20 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Sandstorm** (`sandstorm_tempo`): Sandstorm cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Eye of the Storm** (`storm_eye`): After Sandstorm, Speed I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires sandstorm_tempo.
- **Sand Veil** (`storm_veil`): After Sandstorm, 2 hearts of absorption per rank. Rank 2, cost 1 point(s) per rank; requires sandstorm_tempo.
- **Haboob** (`storm_cap`): Sandstorm radius +2 and cooldown -3s. Rank 1, cost 2 point(s) per rank; requires storm_eye, storm_veil.

### Mirage (`mirage`)

Create a brief distraction: nearby enemies are weakened and lose their momentum.

- Cooldown: 18 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_mirage`

**Ability upgrades**

- **Quick Mirage** (`mirage_cooldown`): Mirage cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Mirage** (`mirage_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires mirage_cooldown.
- **Focused Mirage** (`mirage_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires mirage_cooldown.
- **Deep Mirage** (`mirage_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires mirage_branch_a.
- **Refined Mirage** (`mirage_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires mirage_branch_b.
- **Mirage Mastery** (`mirage_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires mirage_branch_a_plus, mirage_branch_b_plus.

### Dune Dash (`dune_dash`)

Ride a burst of desert wind in the direction you face.

- Cooldown: 12 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_dune_dash`

**Ability upgrades**

- **Quick Dune Dash** (`dune_dash_cooldown`): Dune Dash cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Dune Dash** (`dune_dash_branch_a`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires dune_dash_cooldown.
- **Focused Dune Dash** (`dune_dash_branch_b`): Up +0.1 per rank. Rank 3, cost 1 point(s) per rank; requires dune_dash_cooldown.
- **Deep Dune Dash** (`dune_dash_branch_a_plus`): Further improve power by 0.2 per rank. Rank 3, cost 1 point(s) per rank; requires dune_dash_branch_a.
- **Refined Dune Dash** (`dune_dash_branch_b_plus`): Further improve up by 0.1 per rank. Rank 2, cost 1 point(s) per rank; requires dune_dash_branch_b.
- **Dune Dash Mastery** (`dune_dash_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires dune_dash_branch_a_plus, dune_dash_branch_b_plus.

## Main skill tree

- **Dune Reach** (`dune_reach`): Sandstorm radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Desert Quiver** (`quiver`): +5% arrow damage per rank against monsters. Rank 2, cost 1 point(s) per rank; requires dune_reach.
- **Sand Sight** (`sand_sight`): +6% arrow damage per rank. Rank 3, cost 1 point(s) per rank; requires dune_reach.
- **Scouring Wind** (`scouring`): Sandstorm deals 1 damage every second. Rank 1, cost 1 point(s) per rank; requires sand_sight.
- **Dust Devil** (`dust_devil`): Arrows have a 8% chance per rank to blind the target for 2s. Rank 3, cost 1 point(s) per rank; requires scouring.
- **Scavenger** (`scavenger`): Kills restore 1 hunger per rank. Rank 2, cost 1 point(s) per rank; requires scouring.
- **Mirage Shot** (`mirage_shot`): +20% arrow damage at night. Rank 1, cost 1 point(s) per rank; requires dust_devil.
- **Sunstride** (`sunstride`): Speed I while standing in daylight. Rank 1, cost 1 point(s) per rank; requires none.
- **Cloth Wrap** (`cloth_wrap`): +1 armor per rank. Rank 2, cost 1 point(s) per rank; requires sunstride.
- **Heat Skin** (`heat_skin`): Take another 10% less fire damage per rank. Rank 3, cost 1 point(s) per rank; requires sunstride.
- **Sun Blessed** (`sun_blessed`): Slow regeneration while in daylight. Rank 1, cost 1 point(s) per rank; requires heat_skin.
- **Oasis** (`oasis`): Regeneration while standing in water in the desert. Rank 3, cost 1 point(s) per rank; requires sun_blessed.
- **Caravan** (`caravan`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires sun_blessed.
- **Pharaoh** (`pharaoh`): Resistance I and Strength I in deserts. Rank 1, cost 1 point(s) per rank; requires oasis.
- **Vanish** (`vanish`): Sandstorm makes you invisible for 2s + 1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Stride** (`long_stride`): +0.25 step height per rank. Rank 2, cost 1 point(s) per rank; requires vanish.
- **Dune Runner** (`dune_runner`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires vanish.
- **Ambush** (`ambush`): Arrows shot while invisible deal +30% damage. Rank 1, cost 1 point(s) per rank; requires dune_runner.
- **Sand Step** (`sand_step`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires ambush.
- **Camel Lungs** (`camel_lungs`): +1 oxygen per rank. Rank 2, cost 1 point(s) per rank; requires ambush.
- **Sirocco** (`sirocco`): All cooldowns -10%. Rank 1, cost 1 point(s) per rank; requires sand_step.
- **Unlock: Mirage** (`unlock_mirage`): Unlocks the Mirage ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Dune Dash** (`unlock_dune_dash`): Unlocks the Dune Dash ability. Rank 1, cost 2 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
