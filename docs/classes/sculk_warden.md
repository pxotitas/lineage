# Sculk Warden

A listener from the deep dark. The sculk knows you as one of its own.

| Field | Value |
|---|---|
| Stable ID | `sculk_warden` |
| Homeland | Deep Dark |
| Kit | Echo Blade |
| Behavior | `sculk_warden` |
| Arcana affinities | echo_strike, abyssal_sight, featherstep |

## Passive

You never trigger sculk and Darkness can't affect you.

## Weakness

Slowness I in direct sunlight.

## Abilities

### Sonic Shriek (`sonic_shriek`)

Release a sonic boom in a line that hits everything in its path.

- Cooldown: 20 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Sonic Shriek** (`sonic_shriek_tempo`): Sonic Shriek cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Resonant Guard** (`shriek_guard`): After Sonic Shriek, Resistance I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires sonic_shriek_tempo.
- **Echo Feast** (`shriek_feed`): Sonic Shriek heals 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires sonic_shriek_tempo.
- **Boom** (`shriek_cap`): Sonic Shriek cooldown -4s and gives Strength I for 5s. Rank 1, cost 1 point(s) per rank; requires shriek_guard, shriek_feed.

### Echolocate (`echolocate`)

Send a sonic pulse that outlines nearby enemies.

- Cooldown: 20 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_echolocate`

**Ability upgrades**

- **Quick Echolocate** (`echolocate_cooldown`): Echolocate cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Echolocate** (`echolocate_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires echolocate_cooldown.
- **Focused Echolocate** (`echolocate_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires echolocate_cooldown.
- **Deep Echolocate** (`echolocate_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires echolocate_branch_a.
- **Refined Echolocate** (`echolocate_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires echolocate_branch_b.
- **Echolocate Mastery** (`echolocate_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires echolocate_branch_a_plus, echolocate_branch_b_plus.

### Sculk Grasp (`sculk_grasp`)

Sculk energy pulls nearby enemies toward you and weakens them.

- Cooldown: 18 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_sculk_grasp`

**Ability upgrades**

- **Quick Sculk Grasp** (`sculk_grasp_cooldown`): Sculk Grasp cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Sculk Grasp** (`sculk_grasp_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires sculk_grasp_cooldown.
- **Focused Sculk Grasp** (`sculk_grasp_branch_b`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires sculk_grasp_cooldown.
- **Deep Sculk Grasp** (`sculk_grasp_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires sculk_grasp_branch_a.
- **Refined Sculk Grasp** (`sculk_grasp_branch_b_plus`): Further improve power by 0.2 per rank. Rank 2, cost 1 point(s) per rank; requires sculk_grasp_branch_b.
- **Sculk Grasp Mastery** (`sculk_grasp_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires sculk_grasp_branch_a_plus, sculk_grasp_branch_b_plus.

## Main skill tree

- **Resonance** (`resonance`): Sonic Shriek deals 2 more damage per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Vibration** (`vibration`): +0.5 attack damage per rank while holding the blade. Rank 2, cost 1 point(s) per rank; requires resonance.
- **Echo Edge** (`echo_edge`): +5% sword damage per rank. Rank 3, cost 1 point(s) per rank; requires resonance.
- **Reverberation** (`reverberation`): The shriek echoes once more a second later. Rank 1, cost 1 point(s) per rank; requires echo_edge.
- **Deafen** (`deafen`): Sword hits have a 8% chance per rank to give Darkness for 3s. Rank 3, cost 1 point(s) per rank; requires reverberation.
- **Soul Feed** (`soul_feed`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires reverberation.
- **Warden's Wrath** (`warden_wrath`): +20% damage in the dark (underground). Rank 1, cost 1 point(s) per rank; requires deafen.
- **Muffled** (`muffled`): Sneak 10% faster per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Catalyst** (`catalyst`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires muffled.
- **Sculk Hide** (`sculk_hide`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires muffled.
- **Shadow** (`shadow`): Sneaking in the dark makes you invisible. Rank 1, cost 1 point(s) per rank; requires sculk_hide.
- **Ancient City** (`ancient_city`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires shadow.
- **Hushed** (`hushed`): Take 10% less projectile damage per rank. Rank 2, cost 1 point(s) per rank; requires shadow.
- **Warden Body** (`warden_body`): +6 max health. Rank 1, cost 1 point(s) per rank; requires ancient_city.
- **Bellow** (`bellow`): Sonic Shriek cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Wide Ears** (`wide_ears`): +0.5 entity reach per rank. Rank 2, cost 1 point(s) per rank; requires bellow.
- **Silent Step** (`silent_step`): +3% movement speed per rank underground. Rank 3, cost 1 point(s) per rank; requires bellow.
- **Dread** (`dread`): Shrieked mobs get Darkness and Weakness for 5s. Rank 1, cost 1 point(s) per rank; requires silent_step.
- **Soft Steps** (`soft_steps`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires dread.
- **Sculk Lungs** (`sculk_lungs`): +1 oxygen per rank. Rank 2, cost 1 point(s) per rank; requires dread.
- **Deep Dark** (`deep_dark`): Strength I and Resistance I underground. Rank 1, cost 1 point(s) per rank; requires soft_steps.
- **Unlock: Echolocate** (`unlock_echolocate`): Unlocks the Echolocate ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Sculk Grasp** (`unlock_sculk_grasp`): Unlocks the Sculk Grasp ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
