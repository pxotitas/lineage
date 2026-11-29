# Gunslinger

An outlaw from the badlands, fast on the draw.

| Field | Value |
|---|---|
| Stable ID | `gunslinger` |
| Homeland | Badlands |
| Kit | Six-Shooter |
| Behavior | `gunslinger` |
| Arcana affinities | ricochet, boomerang, phase_step |

## Passive

Your crossbow never runs out of arrows. Bolts deal 25% more damage. Gold ore drops extra gold.

## Weakness

1 fewer heart.

## Abilities

### Dynamite (`dynamite`)

Throw a stick of dynamite that blasts mobs but never breaks blocks.

- Cooldown: 12 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Dynamite** (`dynamite_tempo`): Dynamite cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Short Fuse** (`dynamite_fuse`): Dynamite explodes 5 ticks sooner per rank. Rank 2, cost 1 point(s) per rank; requires dynamite_tempo.
- **Nitro** (`dynamite_power`): Dynamite blasts harder per rank. Rank 2, cost 1 point(s) per rank; requires dynamite_tempo.
- **Powder Keg** (`dynamite_cap`): Dynamite cooldown -3s and throws one more stick. Rank 1, cost 2 point(s) per rank; requires dynamite_fuse, dynamite_power.

### Fan the Hammer (`fan_the_hammer`)

Fire six rapid shots in a tight burst.

- Cooldown: 18 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_fan_the_hammer`

**Ability upgrades**

- **Quick Fan the Hammer** (`fan_the_hammer_cooldown`): Fan the Hammer cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Fan the Hammer** (`fan_the_hammer_branch_a`): Count +1 per rank. Rank 3, cost 1 point(s) per rank; requires fan_the_hammer_cooldown.
- **Focused Fan the Hammer** (`fan_the_hammer_branch_b`): Speed +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires fan_the_hammer_cooldown.
- **Deep Fan the Hammer** (`fan_the_hammer_branch_a_plus`): Further improve count by 1 per rank. Rank 3, cost 1 point(s) per rank; requires fan_the_hammer_branch_a.
- **Refined Fan the Hammer** (`fan_the_hammer_branch_b_plus`): Further improve speed by 0.2 per rank. Rank 2, cost 1 point(s) per rank; requires fan_the_hammer_branch_b.
- **Fan the Hammer Mastery** (`fan_the_hammer_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires fan_the_hammer_branch_a_plus, fan_the_hammer_branch_b_plus.

### Lasso (`lasso`)

Hook the enemy you are looking at and yank it toward you.

- Cooldown: 18 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_lasso`

**Ability upgrades**

- **Quick Lasso** (`lasso_cooldown`): Lasso cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Lasso** (`lasso_branch_a`): Range +1 per rank. Rank 3, cost 1 point(s) per rank; requires lasso_cooldown.
- **Focused Lasso** (`lasso_branch_b`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires lasso_cooldown.
- **Deep Lasso** (`lasso_branch_a_plus`): Further improve range by 1 per rank. Rank 3, cost 1 point(s) per rank; requires lasso_branch_a.
- **Refined Lasso** (`lasso_branch_b_plus`): Further improve power by 0.2 per rank. Rank 2, cost 1 point(s) per rank; requires lasso_branch_b.
- **Lasso Mastery** (`lasso_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires lasso_branch_a_plus, lasso_branch_b_plus.

## Main skill tree

- **Deadeye** (`deadeye`): +5% bolt damage per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Bounty** (`bounty`): +6% damage per rank against players and illagers. Rank 2, cost 1 point(s) per rank; requires deadeye.
- **Hair Trigger** (`hair_trigger`): +5% bolt damage per rank. Rank 3, cost 1 point(s) per rank; requires deadeye.
- **Headshot** (`headshot`): Bolts that hit the head deal +50%. Rank 1, cost 1 point(s) per rank; requires hair_trigger.
- **Kneecap** (`kneecap`): Bolts have a 10% chance per rank to slow the target for 2s. Rank 3, cost 1 point(s) per rank; requires headshot.
- **Trophy Belt** (`trophy_belt`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires headshot.
- **High Noon** (`high_noon`): +30% bolt damage while in the sun. Rank 1, cost 1 point(s) per rank; requires kneecap.
- **Bigger Bang** (`bigger_bang`): Dynamite blast is stronger per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Grit** (`grit`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires bigger_bang.
- **Duster Coat** (`duster`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires bigger_bang.
- **Bundle** (`bundle`): Throw three sticks at once. Rank 1, cost 1 point(s) per rank; requires duster.
- **Blast Proof** (`blast_proof`): Take 15% less explosion damage per rank. Rank 3, cost 1 point(s) per rank; requires bundle.
- **Wanted** (`wanted`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires bundle.
- **Iron Will** (`iron_will`): +6 max health and Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires blast_proof.
- **Drifter** (`drifter`): Speed I in badlands and deserts. Rank 1, cost 1 point(s) per rank; requires none.
- **Quick Feet** (`quick_feet`): +0.25 step height per rank. Rank 2, cost 1 point(s) per rank; requires drifter.
- **Spurs** (`spurs`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires drifter.
- **Getaway** (`getaway`): Kills give you Speed II for 3s. Rank 1, cost 1 point(s) per rank; requires spurs.
- **Rolling Landing** (`rolling`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires getaway.
- **Gambler's Luck** (`gamblers_luck`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires getaway.
- **Desperado** (`desperado`): All cooldowns -15% and Strength I in the badlands. Rank 1, cost 1 point(s) per rank; requires rolling.
- **Unlock: Fan the Hammer** (`unlock_fan_the_hammer`): Unlocks the Fan the Hammer ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Lasso** (`unlock_lasso`): Unlocks the Lasso ability. Rank 1, cost 2 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
