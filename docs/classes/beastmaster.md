# Beastmaster

A rider of the savanna. Every animal answers to you.

| Field | Value |
|---|---|
| Stable ID | `beastmaster` |
| Homeland | Savanna |
| Kit | Tamer's Lead |
| Behavior | `beastmaster` |
| Arcana affinities | anchor, grapple, updraft |

## Passive

Horses tame instantly and are faster and tougher under you. You take 15% less damage while riding. Starts with a horse.

## Weakness

Melee damage on foot is 10% lower.

## Abilities

### Stampede (`stampede`)

While riding, charge forward and trample every mob in your way.

- Cooldown: 14 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Stampede** (`stampede_tempo`): Stampede cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Thick Mane** (`stampede_guard`): After Stampede, Resistance I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires stampede_tempo.
- **Second Wind** (`stampede_heal`): Stampede heals you 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires stampede_tempo.
- **Thunder Hooves** (`stampede_cap`): Stampede cooldown -3s and gives Strength I for 6s. Rank 1, cost 1 point(s) per rank; requires stampede_guard, stampede_heal.

### Call the Herd (`call_the_herd`)

Summon a temporary pack of loyal wolves to fight beside you.

- Cooldown: 32 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_call_the_herd`

**Ability upgrades**

- **Quick Call the Herd** (`call_the_herd_cooldown`): Call the Herd cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Call the Herd** (`call_the_herd_branch_a`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires call_the_herd_cooldown.
- **Focused Call the Herd** (`call_the_herd_branch_b`): Count +1 per rank. Rank 3, cost 1 point(s) per rank; requires call_the_herd_cooldown.
- **Deep Call the Herd** (`call_the_herd_branch_a_plus`): Further improve seconds by 1 per rank. Rank 3, cost 1 point(s) per rank; requires call_the_herd_branch_a.
- **Refined Call the Herd** (`call_the_herd_branch_b_plus`): Further improve count by 1 per rank. Rank 2, cost 1 point(s) per rank; requires call_the_herd_branch_b.
- **Call the Herd Mastery** (`call_the_herd_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires call_the_herd_branch_a_plus, call_the_herd_branch_b_plus.

### Whistle (`whistle`)

Call a temporary horse companion to your side.

- Cooldown: 28 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_whistle`

**Ability upgrades**

- **Quick Whistle** (`whistle_cooldown`): Whistle cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Whistle** (`whistle_branch_a`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires whistle_cooldown.
- **Focused Whistle** (`whistle_branch_b`): Count +1 per rank. Rank 3, cost 1 point(s) per rank; requires whistle_cooldown.
- **Deep Whistle** (`whistle_branch_a_plus`): Further improve seconds by 1 per rank. Rank 3, cost 1 point(s) per rank; requires whistle_branch_a.
- **Refined Whistle** (`whistle_branch_b_plus`): Further improve count by 1 per rank. Rank 2, cost 1 point(s) per rank; requires whistle_branch_b.
- **Whistle Mastery** (`whistle_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires whistle_branch_a_plus, whistle_branch_b_plus.

## Main skill tree

- **Gallop** (`gallop`): Your mount is 5% faster per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Whip** (`whip`): +0.5 attack damage per rank while holding the lead. Rank 2, cost 1 point(s) per rank; requires gallop.
- **Horse Lord** (`horse_lord`): +6% damage per rank while riding. Rank 3, cost 1 point(s) per rank; requires gallop.
- **Barding** (`barding`): Your mount takes 50% less damage. Rank 1, cost 1 point(s) per rank; requires horse_lord.
- **Lancer** (`lancer`): Hits while riding have a 8% chance per rank to launch the target. Rank 3, cost 1 point(s) per rank; requires barding.
- **Hunt Meal** (`hunt_meal`): Kills restore 1 hunger per rank. Rank 2, cost 1 point(s) per rank; requires barding.
- **Cavalry Charge** (`cavalry`): +25% damage while riding and sprinting. Rank 1, cost 1 point(s) per rank; requires lancer.
- **Fertile** (`fertile`): 15% chance per rank for bred animals to have twins. Rank 3, cost 1 point(s) per rank; requires none.
- **Tough Hide** (`tough_hide`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires fertile.
- **Saddle Armor** (`saddle_armor`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires fertile.
- **Shepherd** (`shepherd`): Animals you kill drop double. Rank 1, cost 1 point(s) per rank; requires saddle_armor.
- **Rider Grit** (`rider_grit`): Take another 6% less damage per rank while riding. Rank 3, cost 1 point(s) per rank; requires shepherd.
- **Rancher** (`rancher`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires shepherd.
- **Herd Heart** (`herd_heart`): +4 max health and Regeneration while riding. Rank 1, cost 1 point(s) per rank; requires rider_grit.
- **Trample** (`trample`): Stampede deals 2 more damage per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Reach** (`long_reach`): +0.5 entity reach per rank. Rank 2, cost 1 point(s) per rank; requires trample.
- **Trail Rider** (`trail_rider`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires trample.
- **Crush** (`crush`): Stampede knocks mobs further and slows them. Rank 1, cost 1 point(s) per rank; requires trail_rider.
- **Stirrups** (`stirrups`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires crush.
- **Horseshoe** (`lucky_horseshoe`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires crush.
- **Wild Call** (`wild_call`): All cooldowns -12% and Speed I in savannas. Rank 1, cost 1 point(s) per rank; requires stirrups.
- **Unlock: Call the Herd** (`unlock_call_the_herd`): Unlocks the Call the Herd ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Whistle** (`unlock_whistle`): Unlocks the Whistle ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
