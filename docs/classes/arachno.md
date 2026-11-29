# Arachno

Raised among the swamp spiders, you climb, bite and spin like one of them.

| Field | Value |
|---|---|
| Stable ID | `arachno` |
| Homeland | Swamp |
| Kit | Spider Fang |
| Behavior | `arachno` |
| Arcana affinities | grapple, featherstep, backstab |

## Passive

Walk into a wall to climb it, sneak to cling. Spiders are friendly and poison can't touch you.

## Weakness

Bane of Arthropods hurts you like it hurts spiders.

## Abilities

### Web Shot (`web_shot`)

Snare the mob you're looking at in webs for 3s, or zip to the block you're looking at.

- Cooldown: 12 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Web Shot** (`web_shot_tempo`): Web Shot cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Silk Rush** (`web_rush`): After Web Shot, Speed I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires web_shot_tempo.
- **Ambush** (`web_bite`): After Web Shot, Strength I for 3s per rank. Rank 2, cost 1 point(s) per rank; requires web_shot_tempo.
- **Spider Queen** (`web_cap`): Web Shot cooldown -3s and gives 2 hearts of absorption. Rank 1, cost 1 point(s) per rank; requires web_rush, web_bite.

### Web Field (`web_field`)

Cover the area around you in spectral webbing that slows enemies.

- Cooldown: 18 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_web_field`

**Ability upgrades**

- **Quick Web Field** (`web_field_cooldown`): Web Field cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Web Field** (`web_field_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires web_field_cooldown.
- **Focused Web Field** (`web_field_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires web_field_cooldown.
- **Deep Web Field** (`web_field_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires web_field_branch_a.
- **Refined Web Field** (`web_field_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires web_field_branch_b.
- **Web Field Mastery** (`web_field_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires web_field_branch_a_plus, web_field_branch_b_plus.

### Pounce (`pounce`)

Spring forward with a predatory leap.

- Cooldown: 14 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_pounce`

**Ability upgrades**

- **Quick Pounce** (`pounce_cooldown`): Pounce cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Pounce** (`pounce_branch_a`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires pounce_cooldown.
- **Focused Pounce** (`pounce_branch_b`): Up +0.1 per rank. Rank 3, cost 1 point(s) per rank; requires pounce_cooldown.
- **Deep Pounce** (`pounce_branch_a_plus`): Further improve power by 0.2 per rank. Rank 3, cost 1 point(s) per rank; requires pounce_branch_a.
- **Refined Pounce** (`pounce_branch_b_plus`): Further improve up by 0.1 per rank. Rank 2, cost 1 point(s) per rank; requires pounce_branch_b.
- **Pounce Mastery** (`pounce_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires pounce_branch_a_plus, pounce_branch_b_plus.

## Main skill tree

- **Venom Fangs** (`venom_fangs`): Fang hits poison for 1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Chelicerae** (`chelicerae`): +0.5 attack damage per rank while holding the fang. Rank 2, cost 1 point(s) per rank; requires venom_fangs.
- **Fang Edge** (`fang_edge`): +5% fang damage per rank. Rank 3, cost 1 point(s) per rank; requires venom_fangs.
- **Necrotic Bite** (`necrotic_bite`): Poisoned targets take 30% more damage from your fang. Rank 1, cost 1 point(s) per rank; requires fang_edge.
- **Paralysis** (`paralysis`): Fang hits have a 8% chance per rank to slow the target heavily. Rank 3, cost 1 point(s) per rank; requires necrotic_bite.
- **Drain** (`drain`): Fang hits heal 4% of the damage per rank. Rank 2, cost 1 point(s) per rank; requires necrotic_bite.
- **Broodmother** (`broodmother`): +20% damage at night. Rank 1, cost 1 point(s) per rank; requires paralysis.
- **Strong Silk** (`strong_silk`): Snares last 1s longer per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Exoskeleton** (`exoskeleton`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires strong_silk.
- **Carapace** (`carapace`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires strong_silk.
- **Reel** (`reel`): Snaring a mob also pulls it to you. Rank 1, cost 1 point(s) per rank; requires carapace.
- **Silk Padding** (`silk_padding`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires reel.
- **Nest** (`nest`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires reel.
- **Arachnid Body** (`arachnid_body`): +4 max health and Resistance I at night. Rank 1, cost 1 point(s) per rank; requires silk_padding.
- **Wall Runner** (`wall_runner`): Climb 20% faster per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Many Legs** (`many_legs`): +0.25 step height per rank. Rank 2, cost 1 point(s) per rank; requires wall_runner.
- **Skitter** (`skitter`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires wall_runner.
- **Eight Eyes** (`eight_eyes`): Night Vision. Rank 1, cost 1 point(s) per rank; requires skitter.
- **Hunter Leap** (`hunter_leap`): +5% jump strength per rank. Rank 3, cost 1 point(s) per rank; requires eight_eyes.
- **Trapdoor** (`trapdoor`): +0.5 entity reach per rank. Rank 2, cost 1 point(s) per rank; requires eight_eyes.
- **Web Weaver** (`web_weaver`): All cooldowns -12% and Speed I in swamps. Rank 1, cost 1 point(s) per rank; requires hunter_leap.
- **Unlock: Web Field** (`unlock_web_field`): Unlocks the Web Field ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Pounce** (`unlock_pounce`): Unlocks the Pounce ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
