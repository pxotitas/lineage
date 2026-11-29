# Apiarist

A beekeeper from the meadows, never alone.

| Field | Value |
|---|---|
| Stable ID | `apiarist` |
| Homeland | Meadow |
| Kit | Hive Staff |
| Behavior | `apiarist` |
| Arcana affinities | harvest, magnetism, soul_siphon |

## Passive

Bees never turn on you and honey bottles heal 3 hearts. Regeneration in meadows. Your staff hits hard.

## Weakness

Smoke bothers you: fire hurts you 25% more.

## Abilities

### Swarm (`swarm`)

Release friendly bees that chase the mob you look at, or your mark.

- Cooldown: 15 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Swarm** (`swarm_tempo`): Swarm cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Bigger Hive** (`sw_hive`): One more bee per rank. Rank 2, cost 1 point(s) per rank; requires swarm_tempo.
- **Sharp Stingers** (`sw_sting`): Bee stings deal 1 more damage per rank. Rank 2, cost 1 point(s) per rank; requires swarm_tempo.
- **Endless Swarm** (`sw_cap`): Bees stay 6s longer and Swarm cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires sw_hive, sw_sting.

### Royal Jelly (`royal_jelly`)

Splash honey around you: you and nearby players regenerate and shake off effects, mobs slow down.

- Cooldown: 20 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Royal Jelly** (`royal_jelly_tempo`): Royal Jelly cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Sticky Splash** (`rj_wide`): Royal Jelly reaches 1 block further per rank. Rank 2, cost 1 point(s) per rank; requires royal_jelly_tempo.
- **Rich Jelly** (`rj_long`): Effects last 2s longer per rank. Rank 2, cost 1 point(s) per rank; requires royal_jelly_tempo.
- **Queen's Feast** (`rj_cap`): Royal Jelly cooldown -5s and gives you 2 hearts of absorption. Rank 1, cost 1 point(s) per rank; requires rj_wide, rj_long.
- **Quickstep** (`royal_jelly_quickstep`): Casting Royal Jelly grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires rj_wide.
- **Resonant Ward** (`royal_jelly_ward`): Casting Royal Jelly grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires rj_long.

### Hive Mind (`hive_mind`)

Mark a mob: it glows, your bees all go after it and it takes 20% more damage from you.

- Cooldown: 10 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Hive Mind** (`hive_mind_tempo`): Hive Mind cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Focused Hive** (`hm_focus`): Your mark takes another 10% per rank. Rank 2, cost 1 point(s) per rank; requires hive_mind_tempo.
- **Scent Trail** (`hm_long`): The mark lasts 3s longer per rank. Rank 2, cost 1 point(s) per rank; requires hive_mind_tempo.
- **One Mind** (`hm_cap`): Hive Mind reaches 8 blocks further and its cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires hm_focus, hm_long.
- **Quickstep** (`hive_mind_quickstep`): Casting Hive Mind grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires hm_focus.
- **Resonant Ward** (`hive_mind_ward`): Casting Hive Mind grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires hm_long.

## Main skill tree

- **Stinger** (`stinger`): +5% damage with your lineage item per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Wax Club** (`wax_club`): +0.5 attack damage per rank with your lineage item. Rank 2, cost 1 point(s) per rank; requires stinger.
- **Venom Sac** (`venom_sac`): Hits have a 8% chance per rank to poison the target for 2s. Rank 3, cost 1 point(s) per rank; requires stinger.
- **Honey Drain** (`honey_drain`): Hits heal you for 6% of the damage. Rank 1, cost 1 point(s) per rank; requires venom_sac.
- **Hornet** (`hornet`): +6% damage per rank against monsters. Rank 3, cost 1 point(s) per rank; requires honey_drain.
- **Nectar** (`nectar`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires honey_drain.
- **Queen's Wrath** (`queen_wrath`): +20% damage in the Meadow. Rank 1, cost 1 point(s) per rank; requires hornet.
- **Beeswax** (`beeswax`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Royal Blood** (`royal_blood`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires beeswax.
- **Smoker** (`smoker`): Take 8% less projectile damage per rank. Rank 3, cost 1 point(s) per rank; requires beeswax.
- **Hive Guard** (`hive_guard`): Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires smoker.
- **Comb Wall** (`comb_wall`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires hive_guard.
- **Keeper** (`keeper`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires hive_guard.
- **Queen's Body** (`queen_body`): +6 max health. Rank 1, cost 1 point(s) per rank; requires comb_wall.
- **Pollinate** (`pollinate`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Flutter** (`flutter`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires pollinate.
- **Meadow Walk** (`meadow_walk`): +0.25 step height per rank. Rank 3, cost 1 point(s) per rank; requires pollinate.
- **Wildflower** (`wildflower`): Speed I in the Meadow. Rank 1, cost 1 point(s) per rank; requires meadow_walk.
- **Buzz** (`buzz`): All cooldowns -4% per rank. Rank 3, cost 1 point(s) per rank; requires wildflower.
- **Clover** (`clover`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires wildflower.
- **Swarm Season** (`swarm_season`): All cooldowns -10% and Regeneration in the Meadow. Rank 1, cost 1 point(s) per rank; requires buzz.
- **Apex Mastery** (`late_mastery`): +5% damage with your lineage item per rank. Rank 1, cost 2 point(s) per rank; requires wax_club.
- **Unyielding** (`unyielding`): Take 5% less damage from all sources. Rank 1, cost 2 point(s) per rank; requires flutter.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
