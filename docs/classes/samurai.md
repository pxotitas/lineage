# Samurai

A disciplined blade from the cherry groves.

| Field | Value |
|---|---|
| Stable ID | `samurai` |
| Homeland | Cherry Grove |
| Kit | Katana |
| Behavior | `samurai` |
| Arcana affinities | hemorrhage, momentum, backstab |

## Passive

Attacks 10% faster.

## Weakness

2 less armor.

## Abilities

### Sakura Dash (`sakura_dash`)

Dash forward through enemies, cutting everything you pass.

- Cooldown: 8 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Sakura Dash** (`sakura_dash_tempo`): Sakura Dash cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Petal Wake** (`dash_wake`): After Sakura Dash, Speed II for 3s per rank. Rank 2, cost 1 point(s) per rank; requires sakura_dash_tempo.
- **Resolve** (`dash_resolve`): After Sakura Dash, Strength I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires sakura_dash_tempo.
- **Zen Flash** (`dash_zen`): Sakura Dash cooldown another -2s and it heals 2 hearts. Rank 1, cost 1 point(s) per rank; requires dash_wake, dash_resolve.

### Iai Counter (`iai_counter`)

Take a guarded stance. The next incoming hit is softened and your counter empowers you.

- Cooldown: 16 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_iai_counter`

**Ability upgrades**

- **Quick Iai Counter** (`iai_counter_cooldown`): Iai Counter cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Iai Counter** (`iai_counter_branch_a`): Damage +2 per rank. Rank 3, cost 1 point(s) per rank; requires iai_counter_cooldown.
- **Focused Iai Counter** (`iai_counter_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires iai_counter_cooldown.
- **Deep Iai Counter** (`iai_counter_branch_a_plus`): Further improve damage by 2 per rank. Rank 3, cost 1 point(s) per rank; requires iai_counter_branch_a.
- **Refined Iai Counter** (`iai_counter_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires iai_counter_branch_b.
- **Iai Counter Mastery** (`iai_counter_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires iai_counter_branch_a_plus, iai_counter_branch_b_plus.

### Petal Storm (`petal_storm`)

Spin your katana in a wide sweep, damaging nearby enemies.

- Cooldown: 18 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_petal_storm`

**Ability upgrades**

- **Quick Petal Storm** (`petal_storm_cooldown`): Petal Storm cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Petal Storm** (`petal_storm_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires petal_storm_cooldown.
- **Focused Petal Storm** (`petal_storm_branch_b`): Damage +2 per rank. Rank 3, cost 1 point(s) per rank; requires petal_storm_cooldown.
- **Deep Petal Storm** (`petal_storm_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires petal_storm_branch_a.
- **Refined Petal Storm** (`petal_storm_branch_b_plus`): Further improve damage by 2 per rank. Rank 2, cost 1 point(s) per rank; requires petal_storm_branch_b.
- **Petal Storm Mastery** (`petal_storm_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires petal_storm_branch_a_plus, petal_storm_branch_b_plus.

## Main skill tree

- **Keen Edge** (`keen_edge`): +5% damage with your katana per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Whetstone** (`whetstone`): +0.5 attack damage per rank while holding the katana. Rank 2, cost 1 point(s) per rank; requires keen_edge.
- **Blade Dance** (`blade_dance`): +4% attack speed per rank. Rank 3, cost 1 point(s) per rank; requires keen_edge.
- **Iaijutsu** (`iaijutsu`): The first hit on a full-health mob deals +30%. Rank 1, cost 1 point(s) per rank; requires blade_dance.
- **Crimson Cut** (`crimson_cut`): Katana hits have a 6% chance per rank to make the target bleed (Wither) for 2s. Rank 3, cost 1 point(s) per rank; requires iaijutsu.
- **Executioner** (`executioner`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires iaijutsu.
- **Thousand Cuts** (`thousand_cuts`): +12% katana damage against full-health or boss mobs. Rank 1, cost 1 point(s) per rank; requires crimson_cut.
- **Focus** (`focus`): Sakura Dash cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Posture** (`posture`): +1 armor per rank. Rank 2, cost 1 point(s) per rank; requires focus.
- **Breath Control** (`breath_control`): All cooldowns -3% per rank. Rank 3, cost 1 point(s) per rank; requires focus.
- **Stillness** (`stillness`): Standing still for 2s grants Resistance I. Rank 1, cost 1 point(s) per rank; requires breath_control.
- **Meditation** (`meditation`): Regeneration while sneaking. Rank 3, cost 1 point(s) per rank; requires stillness.
- **Ronin** (`ronin`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires stillness.
- **Mushin** (`mushin`): Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires meditation.
- **Petal Step** (`petal_step`): Sakura Dash travels 2 more blocks per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Soft Landing** (`soft_landing`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires petal_step.
- **Light Feet** (`light_feet`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires petal_step.
- **Blossom Ward** (`blossom_ward`): Sakura Dash grants 2 hearts of absorption. Rank 1, cost 1 point(s) per rank; requires light_feet.
- **Cherry Veil** (`cherry_veil`): Take 6% less projectile damage per rank. Rank 3, cost 1 point(s) per rank; requires blossom_ward.
- **Sakura Wind** (`sakura_wind`): +0.25 step height per rank. Rank 2, cost 1 point(s) per rank; requires blossom_ward.
- **Kensei** (`kensei`): Speed I and Strength I in cherry groves. Rank 1, cost 1 point(s) per rank; requires cherry_veil.
- **Unlock: Iai Counter** (`unlock_iai_counter`): Unlocks the Iai Counter ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Petal Storm** (`unlock_petal_storm`): Unlocks the Petal Storm ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
