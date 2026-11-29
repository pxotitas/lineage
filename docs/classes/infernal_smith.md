# Infernal Smith

A smith from the crimson forests, raised among piglins and lava.

| Field | Value |
|---|---|
| Stable ID | `infernal_smith` |
| Homeland | Crimson Forest |
| Kit | Bastion Axe |
| Behavior | `infernal_smith` |
| Arcana affinities | soul_siphon, ember_trail, smelting_touch |

## Passive

Permanent Fire Resistance. Piglins leave you alone.

## Weakness

Water and rain hurt you.

## Abilities

### Forge Burst (`forge_burst`)

Erupt in flames, burning and launching every mob around you.

- Cooldown: 16 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Forge Burst** (`forge_burst_tempo`): Forge Burst cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Molten Guard** (`burst_guard`): After Forge Burst, Resistance I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires forge_burst_tempo.
- **Smith's Pace** (`burst_haste`): After Forge Burst, Haste II for 6s per rank. Rank 2, cost 1 point(s) per rank; requires forge_burst_tempo.
- **Supernova** (`burst_cap`): Forge Burst cooldown -4s and gives Strength I for 6s. Rank 1, cost 1 point(s) per rank; requires burst_guard, burst_haste.

### Molten Armor (`molten_armor`)

Wrap yourself in molten protection; attackers are scorched by your fiery aura.

- Cooldown: 22 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_molten_armor`

**Ability upgrades**

- **Quick Molten Armor** (`molten_armor_cooldown`): Molten Armor cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Molten Armor** (`molten_armor_branch_a`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires molten_armor_cooldown.
- **Focused Molten Armor** (`molten_armor_branch_b`): Amount +2 per rank. Rank 3, cost 1 point(s) per rank; requires molten_armor_cooldown.
- **Deep Molten Armor** (`molten_armor_branch_a_plus`): Further improve seconds by 1 per rank. Rank 3, cost 1 point(s) per rank; requires molten_armor_branch_a.
- **Refined Molten Armor** (`molten_armor_branch_b_plus`): Further improve amount by 2 per rank. Rank 2, cost 1 point(s) per rank; requires molten_armor_branch_b.
- **Molten Armor Mastery** (`molten_armor_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires molten_armor_branch_a_plus, molten_armor_branch_b_plus.

### Anvil Drop (`anvil_drop`)

Smash the ground with a heavy impact that damages and staggers nearby enemies.

- Cooldown: 20 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_anvil_drop`

**Ability upgrades**

- **Quick Anvil Drop** (`anvil_drop_cooldown`): Anvil Drop cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Anvil Drop** (`anvil_drop_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires anvil_drop_cooldown.
- **Focused Anvil Drop** (`anvil_drop_branch_b`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires anvil_drop_cooldown.
- **Deep Anvil Drop** (`anvil_drop_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires anvil_drop_branch_a.
- **Refined Anvil Drop** (`anvil_drop_branch_b_plus`): Further improve power by 0.2 per rank. Rank 2, cost 1 point(s) per rank; requires anvil_drop_branch_b.
- **Anvil Drop Mastery** (`anvil_drop_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires anvil_drop_branch_a_plus, anvil_drop_branch_b_plus.

## Main skill tree

- **Searing** (`searing`): Forge Burst deals 2 more damage per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Heavy Hammer** (`heavy_hammer`): +0.5 attack damage per rank while holding the axe. Rank 2, cost 1 point(s) per rank; requires searing.
- **Hot Iron** (`hot_iron`): +5% axe damage per rank. Rank 3, cost 1 point(s) per rank; requires searing.
- **Magma Heart** (`magma_heart`): Forge Burst also heals you 1 heart per mob hit. Rank 1, cost 1 point(s) per rank; requires hot_iron.
- **Slag** (`slag`): Axe hits have a 8% chance per rank to slow the target. Rank 3, cost 1 point(s) per rank; requires magma_heart.
- **Bellows** (`bellows`): Kills give 1 heart of absorption per rank for 10s. Rank 2, cost 1 point(s) per rank; requires magma_heart.
- **Anvil Fury** (`anvil_fury`): +25% damage against burning mobs. Rank 1, cost 1 point(s) per rank; requires slag.
- **Hot Hands** (`hot_hands`): 15% chance per rank for mined blocks to smelt. Rank 3, cost 1 point(s) per rank; requires none.
- **Blast Apron** (`blast_apron`): Take 12% less explosion damage per rank. Rank 2, cost 1 point(s) per rank; requires hot_hands.
- **Chainmail** (`chainmail`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires hot_hands.
- **Masterwork** (`masterwork`): Your axe gets +1 Sharpness. Rank 1, cost 1 point(s) per rank; requires chainmail.
- **Tempered Steel** (`tempered_steel`): +1 armor toughness per rank. Rank 3, cost 1 point(s) per rank; requires masterwork.
- **Rain Cloak** (`rain_cloak`): Take 15% less drowning damage per rank. Rank 2, cost 1 point(s) per rank; requires masterwork.
- **Forge Heart** (`forge_heart`): +4 max health and Strength I in the Nether. Rank 1, cost 1 point(s) per rank; requires tempered_steel.
- **Bulwark** (`bulwark`): +2 armor per rank in the Nether. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Tongs** (`long_tongs`): +0.5 block reach per rank. Rank 2, cost 1 point(s) per rank; requires bulwark.
- **Ember Run** (`ember_run`): +3% movement speed per rank in the Nether. Rank 3, cost 1 point(s) per rank; requires bulwark.
- **Unyielding** (`unyielding`): +50% knockback resistance. Rank 1, cost 1 point(s) per rank; requires ember_run.
- **Ash Fall** (`ash_fall`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires unyielding.
- **Quench** (`quench`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires unyielding.
- **Master Smith** (`master_smith`): All cooldowns -12% and +10% lineage XP. Rank 1, cost 1 point(s) per rank; requires ash_fall.
- **Unlock: Molten Armor** (`unlock_molten_armor`): Unlocks the Molten Armor ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Anvil Drop** (`unlock_anvil_drop`): Unlocks the Anvil Drop ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
