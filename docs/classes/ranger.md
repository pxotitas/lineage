# Ranger

A hunter of the taiga who never walks alone.

| Field | Value |
|---|---|
| Stable ID | `ranger` |
| Homeland | Taiga |
| Kit | Ranger's Crossbow |
| Behavior | `ranger` |
| Arcana affinities | ricochet, seeker, frostbite |

## Passive

Speed I in forests. Starts with a tamed wolf.

## Weakness

Slowness I while wearing an iron, diamond or netherite chestplate.

## Abilities

### Volley (`volley`)

Fire a fan of arrows in front of you.

- Cooldown: 12 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Volley** (`volley_tempo`): Volley cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Swift Hands** (`volley_swift`): After Volley, Speed I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires volley_tempo.
- **Hunter's Focus** (`volley_focus`): After Volley, Strength I for 3s per rank. Rank 2, cost 1 point(s) per rank; requires volley_tempo.
- **Arrow Storm** (`volley_cap`): Volley cooldown -4s and it heals you 2 hearts. Rank 1, cost 1 point(s) per rank; requires volley_swift, volley_focus.

### Bear Trap (`bear_trap`)

Snare the enemy you are looking at, slowing it and dealing damage.

- Cooldown: 16 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_bear_trap`

**Ability upgrades**

- **Quick Bear Trap** (`bear_trap_cooldown`): Bear Trap cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Bear Trap** (`bear_trap_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires bear_trap_cooldown.
- **Focused Bear Trap** (`bear_trap_branch_b`): Range +1 per rank. Rank 3, cost 1 point(s) per rank; requires bear_trap_cooldown.
- **Deep Bear Trap** (`bear_trap_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires bear_trap_branch_a.
- **Refined Bear Trap** (`bear_trap_branch_b_plus`): Further improve range by 1 per rank. Rank 2, cost 1 point(s) per rank; requires bear_trap_branch_b.
- **Bear Trap Mastery** (`bear_trap_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires bear_trap_branch_a_plus, bear_trap_branch_b_plus.

### Hawk Eye (`hawk_eye`)

Sharpen your senses with enhanced vision and a steady hand.

- Cooldown: 24 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_hawk_eye`

**Ability upgrades**

- **Quick Hawk Eye** (`hawk_eye_cooldown`): Hawk Eye cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Hawk Eye** (`hawk_eye_branch_a`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires hawk_eye_cooldown.
- **Focused Hawk Eye** (`hawk_eye_branch_b`): Amplifier +1 per rank. Rank 3, cost 1 point(s) per rank; requires hawk_eye_cooldown.
- **Deep Hawk Eye** (`hawk_eye_branch_a_plus`): Further improve seconds by 1 per rank. Rank 3, cost 1 point(s) per rank; requires hawk_eye_branch_a.
- **Refined Hawk Eye** (`hawk_eye_branch_b_plus`): Further improve amplifier by 1 per rank. Rank 2, cost 1 point(s) per rank; requires hawk_eye_branch_b.
- **Hawk Eye Mastery** (`hawk_eye_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires hawk_eye_branch_a_plus, hawk_eye_branch_b_plus.

## Main skill tree

- **Steady Aim** (`steady_aim`): +10% arrow damage per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Trophy Hunter** (`trophy`): +5% damage per rank against bosses. Rank 2, cost 1 point(s) per rank; requires steady_aim.
- **Fletcher** (`fletcher`): +5% arrow damage per rank. Rank 3, cost 1 point(s) per rank; requires steady_aim.
- **Barrage** (`barrage`): Volley fires 3 more arrows. Rank 1, cost 1 point(s) per rank; requires fletcher.
- **Crippling Shot** (`crippling`): Arrows have a 8% chance per rank to slow the target. Rank 3, cost 1 point(s) per rank; requires barrage.
- **Field Dressing** (`field_dressing`): Kills restore 1 hunger per rank. Rank 2, cost 1 point(s) per rank; requires barrage.
- **Apex Hunter** (`apex`): +20% damage against animals and monsters at range. Rank 1, cost 1 point(s) per rank; requires crippling.
- **Pack Bond** (`pack_bond`): Your wolves near you get Regeneration, and Strength at rank 3. Rank 3, cost 1 point(s) per rank; requires none.
- **Woodsman** (`woodsman`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires pack_bond.
- **Leather Coat** (`leather_coat`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires pack_bond.
- **Call of the Pack** (`call_of_the_pack`): Volley sends your wolves after the nearest hostile mob. Rank 1, cost 1 point(s) per rank; requires leather_coat.
- **Bushcraft** (`bushcraft`): +1 max health per rank. Rank 3, cost 1 point(s) per rank; requires call_of_the_pack.
- **Evasion** (`evasion`): Take 8% less projectile damage per rank. Rank 2, cost 1 point(s) per rank; requires call_of_the_pack.
- **Alpha** (`alpha`): +4 max health and Resistance I in forests. Rank 1, cost 1 point(s) per rank; requires bushcraft.
- **Forager** (`forager`): You get hungry 15% slower per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Rough Terrain** (`rough_terrain`): +0.25 step height per rank. Rank 2, cost 1 point(s) per rank; requires forager.
- **Trailblazer** (`trailblazer`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires forager.
- **Night Eyes** (`night_eyes`): Night Vision at night. Rank 1, cost 1 point(s) per rank; requires trailblazer.
- **Tree Drop** (`tree_drop`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires night_eyes.
- **Keen Scent** (`keen_scent`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires night_eyes.
- **Wild Hunt** (`wild_hunt`): All cooldowns -12% and Strength I at night. Rank 1, cost 1 point(s) per rank; requires tree_drop.
- **Unlock: Bear Trap** (`unlock_bear_trap`): Unlocks the Bear Trap ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Hawk Eye** (`unlock_hawk_eye`): Unlocks the Hawk Eye ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
