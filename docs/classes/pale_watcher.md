# Pale Guardian

A watcher of the pale garden. You see best when the world is dark.

| Field | Value |
|---|---|
| Stable ID | `pale_watcher` |
| Homeland | Pale Garden |
| Kit | Pale Blade |
| Behavior | `pale_watcher` |
| Arcana affinities | backstab, abyssal_sight, amber |

## Passive

Strength I at night. Creakings leave you alone. When you strike another player, nearby Creakings turn on them. Your blade grows from wood to netherite.

## Weakness

Weakness I outdoors during the day.

## Abilities

### Watchful Eye (`watchful_eye`)

Mark the mob you're looking at. It glows and takes 2 more damage, plus 25%, from you.

- Cooldown: 12 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Watchful Eye** (`watchful_eye_tempo`): Watchful Eye cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Stare Down** (`eye_haste`): After Watchful Eye, Speed I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires watchful_eye_tempo.
- **Hunter's Fury** (`eye_fury`): After Watchful Eye, Strength I for 3s per rank. Rank 2, cost 1 point(s) per rank; requires watchful_eye_tempo.
- **All-Seeing** (`eye_cap`): Watchful Eye cooldown -3s and gives 2 hearts of absorption. Rank 1, cost 1 point(s) per rank; requires eye_haste, eye_fury.

### Creaking Form (`creaking_form`)

Become still and guarded, gaining invisibility and strong resistance briefly.

- Cooldown: 26 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_creaking_form`

**Ability upgrades**

- **Quick Creaking Form** (`creaking_form_cooldown`): Creaking Form cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Creaking Form** (`creaking_form_branch_a`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires creaking_form_cooldown.
- **Focused Creaking Form** (`creaking_form_branch_b`): Amplifier +1 per rank. Rank 3, cost 1 point(s) per rank; requires creaking_form_cooldown.
- **Deep Creaking Form** (`creaking_form_branch_a_plus`): Further improve seconds by 1 per rank. Rank 3, cost 1 point(s) per rank; requires creaking_form_branch_a.
- **Refined Creaking Form** (`creaking_form_branch_b_plus`): Further improve amplifier by 1 per rank. Rank 2, cost 1 point(s) per rank; requires creaking_form_branch_b.
- **Creaking Form Mastery** (`creaking_form_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires creaking_form_branch_a_plus, creaking_form_branch_b_plus.

### Root Snare (`root_snare`)

Roots erupt beneath the target, holding it in place.

- Cooldown: 18 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_root_snare`

**Ability upgrades**

- **Quick Root Snare** (`root_snare_cooldown`): Root Snare cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Root Snare** (`root_snare_branch_a`): Range +1 per rank. Rank 3, cost 1 point(s) per rank; requires root_snare_cooldown.
- **Focused Root Snare** (`root_snare_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires root_snare_cooldown.
- **Deep Root Snare** (`root_snare_branch_a_plus`): Further improve range by 1 per rank. Rank 3, cost 1 point(s) per rank; requires root_snare_branch_a.
- **Refined Root Snare** (`root_snare_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires root_snare_branch_b.
- **Root Snare Mastery** (`root_snare_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires root_snare_branch_a_plus, root_snare_branch_b_plus.

## Main skill tree

- **Night Hunter** (`night_hunter`): +5% damage per rank at night. Rank 3, cost 1 point(s) per rank; requires none.
- **Bark Blade** (`bark_blade`): +0.5 attack damage per rank while holding the blade. Rank 2, cost 1 point(s) per rank; requires night_hunter.
- **Hollow Edge** (`hollow_edge`): +5% blade damage per rank. Rank 3, cost 1 point(s) per rank; requires night_hunter.
- **Pale Sight** (`pale_sight`): Night Vision at night. Rank 1, cost 1 point(s) per rank; requires hollow_edge.
- **Splinter** (`splinter`): Blade hits have a 8% chance per rank to slow the target. Rank 3, cost 1 point(s) per rank; requires pale_sight.
- **Sap Drink** (`sap_drink`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires pale_sight.
- **Heart of the Grove** (`heartwood_hunt`): +25% damage at night. Rank 1, cost 1 point(s) per rank; requires splinter.
- **Grasping Roots** (`grasping`): Hitting your mark slows it for 1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Moss Cloak** (`moss_cloak`): Take 8% less projectile damage per rank. Rank 2, cost 1 point(s) per rank; requires grasping.
- **Pale Bark** (`pale_bark`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires grasping.
- **Bind** (`bind`): Marking a mob also roots it for 2s. Rank 1, cost 1 point(s) per rank; requires pale_bark.
- **Rooted** (`rooted`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires bind.
- **Vigil** (`vigil`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires bind.
- **Creaking Heart** (`creaking_heart`): +4 max health and Resistance I at night. Rank 1, cost 1 point(s) per rank; requires rooted.
- **Long Gaze** (`long_gaze`): The mark lasts 3s longer per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Arms** (`long_arms`): +0.5 entity reach per rank. Rank 2, cost 1 point(s) per rank; requires long_gaze.
- **Stalk** (`stalk`): +3% movement speed per rank at night. Rank 3, cost 1 point(s) per rank; requires long_gaze.
- **Piercing Gaze** (`piercing_gaze`): Your mark takes another +25% damage. Rank 1, cost 1 point(s) per rank; requires stalk.
- **Soft Moss** (`soft_moss`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires piercing_gaze.
- **Eyeblossom** (`eyeblossom`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires piercing_gaze.
- **Unblinking** (`unblinking`): All cooldowns -12% and Speed I at night. Rank 1, cost 1 point(s) per rank; requires soft_moss.
- **Unlock: Creaking Form** (`unlock_creaking_form`): Unlocks the Creaking Form ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Root Snare** (`unlock_root_snare`): Unlocks the Root Snare ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
