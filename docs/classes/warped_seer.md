# Warped Seer

A seer of the warped forest, half enderman at heart.

| Field | Value |
|---|---|
| Stable ID | `warped_seer` |
| Homeland | Warped Forest |
| Kit | Seer's Rod |
| Behavior | `warped_seer` |
| Arcana affinities | phase_step, recall, abyssal_sight |

## Passive

Endermen stay calm around you and ender pearls never hurt. Your rod hits hard and can blind.

## Weakness

Water and rain burn you like an enderman.

## Abilities

### Blink (`blink`)

Teleport up to 16 blocks to the spot you look at.

- Cooldown: 6 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Blink** (`blink_tempo`): Blink cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Far Sight** (`bl_far`): Blink reaches 3 blocks further per rank. Rank 2, cost 1 point(s) per rank; requires blink_tempo.
- **Afterglow** (`bl_speed`): After Blink, Speed I for 3s per rank. Rank 2, cost 1 point(s) per rank; requires blink_tempo.
- **Endless Warp** (`bl_cap`): Blink reaches 6 blocks further and its cooldown drops 2s. Rank 1, cost 1 point(s) per rank; requires bl_far, bl_speed.

### Stare (`stare`)

Lock eyes with a mob: it freezes, weakens and glows.

- Cooldown: 14 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Stare** (`stare_tempo`): Stare cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Stare** (`st_long`): Stare lasts 1s longer per rank. Rank 2, cost 1 point(s) per rank; requires stare_tempo.
- **Hunter's Gaze** (`st_power`): After Stare, Strength I for 3s per rank. Rank 2, cost 1 point(s) per rank; requires stare_tempo.
- **Piercing Eyes** (`st_cap`): Stare reaches 8 blocks further and its cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires st_long, st_power.
- **Quickstep** (`stare_quickstep`): Casting Stare grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires st_long.
- **Resonant Ward** (`stare_ward`): Casting Stare grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires st_power.

### Swap (`swap`)

Trade places with the mob or player you look at.

- Cooldown: 12 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Swap** (`swap_tempo`): Swap cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Link** (`sw_far`): Swap reaches 6 blocks further per rank. Rank 2, cost 1 point(s) per rank; requires swap_tempo.
- **Displace** (`sw_guard`): After Swap, Resistance I for 3s per rank. Rank 2, cost 1 point(s) per rank; requires swap_tempo.
- **Switchboard** (`sw_cap`): Swap cooldown -4s and gives 2 hearts of absorption. Rank 1, cost 1 point(s) per rank; requires sw_far, sw_guard.
- **Quickstep** (`swap_quickstep`): Casting Swap grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires sw_far.
- **Resonant Ward** (`swap_ward`): Casting Swap grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires sw_guard.

## Main skill tree

- **Void Touch** (`void_touch`): +5% damage with your lineage item per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Warp Strike** (`warp_strike`): +0.5 attack damage per rank with your lineage item. Rank 2, cost 1 point(s) per rank; requires void_touch.
- **End Gaze** (`end_gaze`): Hits have a 8% chance per rank to blind the target for 2s. Rank 3, cost 1 point(s) per rank; requires void_touch.
- **Pearl Heart** (`pearl_heart`): Hits heal you for 6% of the damage. Rank 1, cost 1 point(s) per rank; requires end_gaze.
- **Rift** (`rift`): +6% damage per rank against monsters. Rank 3, cost 1 point(s) per rank; requires pearl_heart.
- **Shard Feast** (`shard_feast`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires pearl_heart.
- **Dimension Tear** (`dimension_tear`): +20% damage in the Warped Forest. Rank 1, cost 1 point(s) per rank; requires rift.
- **Fungal Robe** (`fungal_robe`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Shroomlight** (`shroomlight`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires fungal_robe.
- **Phase Skin** (`phase_skin`): Take 8% less projectile damage per rank. Rank 3, cost 1 point(s) per rank; requires fungal_robe.
- **Dry Cloak** (`dry_cloak`): Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires phase_skin.
- **Stalk Root** (`stalk_root`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires dry_cloak.
- **Vision** (`vision`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires dry_cloak.
- **Ender Body** (`ender_body`): +6 max health. Rank 1, cost 1 point(s) per rank; requires stalk_root.
- **Warp Walk** (`warp_walk`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Slow Fall** (`slow_fall`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires warp_walk.
- **Nylium Step** (`nylium_step`): +0.25 step height per rank. Rank 3, cost 1 point(s) per rank; requires warp_walk.
- **Warped Home** (`warped_home`): Speed I in the Warped Forest. Rank 1, cost 1 point(s) per rank; requires nylium_step.
- **Quick Sight** (`quick_sight`): All cooldowns -4% per rank. Rank 3, cost 1 point(s) per rank; requires warped_home.
- **Strider Luck** (`strider_luck`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires warped_home.
- **Omniscience** (`omniscience`): All cooldowns -10% and Regeneration in the Warped Forest. Rank 1, cost 1 point(s) per rank; requires quick_sight.
- **Apex Mastery** (`late_mastery`): +5% damage with your lineage item per rank. Rank 1, cost 2 point(s) per rank; requires warp_strike.
- **Unyielding** (`unyielding`): Take 5% less damage from all sources. Rank 1, cost 2 point(s) per rank; requires slow_fall.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
