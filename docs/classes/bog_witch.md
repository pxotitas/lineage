# Bog Witch

A brewer from the mangroves who knows every root and rot.

| Field | Value |
|---|---|
| Stable ID | `bog_witch` |
| Homeland | Mangrove Swamp |
| Kit | Hex Wand |
| Behavior | `bog_witch` |
| Arcana affinities | amber, soulbound, magnetism |

## Passive

Potions you drink last 50% longer. Slimes and witches leave you alone. Your wand hits sting with poison.

## Weakness

1 fewer heart.

## Abilities

### Hex (`hex`)

Curse the spot you're looking at with a cloud of poison and weakness.

- Cooldown: 12 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Hex** (`hex_tempo`): Hex cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Spreading Curse** (`hex_reach`): Hex radius +1 per rank. Rank 2, cost 1 point(s) per rank; requires hex_tempo.
- **Witch Ward** (`hex_ward`): After Hex, Resistance I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires hex_tempo.
- **Grand Hex** (`hex_cap`): Hex radius +2 and it heals you 3 hearts. Rank 1, cost 2 point(s) per rank; requires hex_reach, hex_ward.

### Brew Toss (`brew_toss`)

Hurl a volatile brew at the enemy you are looking at.

- Cooldown: 12 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_brew_toss`

**Ability upgrades**

- **Quick Brew Toss** (`brew_toss_cooldown`): Brew Toss cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Brew Toss** (`brew_toss_branch_a`): Range +1 per rank. Rank 3, cost 1 point(s) per rank; requires brew_toss_cooldown.
- **Focused Brew Toss** (`brew_toss_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires brew_toss_cooldown.
- **Deep Brew Toss** (`brew_toss_branch_a_plus`): Further improve range by 1 per rank. Rank 3, cost 1 point(s) per rank; requires brew_toss_branch_a.
- **Refined Brew Toss** (`brew_toss_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires brew_toss_branch_b.
- **Brew Toss Mastery** (`brew_toss_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires brew_toss_branch_a_plus, brew_toss_branch_b_plus.

### Toad Hex (`toad_hex`)

Curse your target with weakness, slowness and a burst of witchcraft.

- Cooldown: 18 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_toad_hex`

**Ability upgrades**

- **Quick Toad Hex** (`toad_hex_cooldown`): Toad Hex cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Toad Hex** (`toad_hex_branch_a`): Range +1 per rank. Rank 3, cost 1 point(s) per rank; requires toad_hex_cooldown.
- **Focused Toad Hex** (`toad_hex_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires toad_hex_cooldown.
- **Deep Toad Hex** (`toad_hex_branch_a_plus`): Further improve range by 1 per rank. Rank 3, cost 1 point(s) per rank; requires toad_hex_branch_a.
- **Refined Toad Hex** (`toad_hex_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires toad_hex_branch_b.
- **Toad Hex Mastery** (`toad_hex_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires toad_hex_branch_a_plus, toad_hex_branch_b_plus.

## Main skill tree

- **Steeped** (`steeped`): Potions you drink last another 15% per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Bog Hex** (`bog_hex`): +5% damage per rank against monsters. Rank 2, cost 1 point(s) per rank; requires steeped.
- **Venom Wand** (`venom_wand`): +0.5 attack damage per rank while holding the wand. Rank 3, cost 1 point(s) per rank; requires steeped.
- **Restorative** (`restorative`): Drinking a potion heals 2 hearts. Rank 1, cost 1 point(s) per rank; requires venom_wand.
- **Blight** (`blight`): Wand hits have a 8% chance per rank to apply Weakness for 3s. Rank 3, cost 1 point(s) per rank; requires restorative.
- **Cauldron** (`cauldron`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires restorative.
- **Plague** (`plague`): +25% damage against undead. Rank 1, cost 1 point(s) per rank; requires blight.
- **Spreading Rot** (`spreading_rot`): Hex radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Mudguard** (`mudguard`): +1 armor per rank. Rank 2, cost 1 point(s) per rank; requires spreading_rot.
- **Toad Skin** (`toad_skin`): +1 max health per rank. Rank 3, cost 1 point(s) per rank; requires spreading_rot.
- **Withering Hex** (`wither_hex`): Hex also applies Wither. Rank 1, cost 1 point(s) per rank; requires toad_skin.
- **Antidote** (`antidote`): Take 12% less poison and magic damage per rank. Rank 3, cost 1 point(s) per rank; requires wither_hex.
- **Grimoire** (`grimoire`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires wither_hex.
- **Coven** (`coven`): +4 max health and Regeneration in swamps. Rank 1, cost 1 point(s) per rank; requires antidote.
- **Witch Sight** (`witch_sight`): Night Vision at night. Rank 1, cost 1 point(s) per rank; requires none.
- **Slime Bounce** (`slime_bounce`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires witch_sight.
- **Swamp Stride** (`swamp_stride`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires witch_sight.
- **Bog Walk** (`bog_walk`): Speed II in swamps. Rank 1, cost 1 point(s) per rank; requires swamp_stride.
- **Lily Pad** (`lily_pad`): +15% water movement per rank. Rank 3, cost 1 point(s) per rank; requires bog_walk.
- **Frog Leap** (`frog_leap`): +5% jump strength per rank. Rank 2, cost 1 point(s) per rank; requires bog_walk.
- **Old Hag** (`hag`): All cooldowns -12%. Rank 1, cost 1 point(s) per rank; requires lily_pad.
- **Unlock: Brew Toss** (`unlock_brew_toss`): Unlocks the Brew Toss ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Toad Hex** (`unlock_toad_hex`): Unlocks the Toad Hex ability. Rank 1, cost 2 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
