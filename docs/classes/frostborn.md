# Frostborn

Born on the frozen peaks, cold runs in your veins.

| Field | Value |
|---|---|
| Stable ID | `frostborn` |
| Homeland | Frozen Peaks |
| Kit | Glacier Axe |
| Behavior | `frostborn` |
| Arcana affinities | frostbite, anchor, stormbrand |

## Passive

Immune to freezing. Cold biomes give you Resistance I.

## Weakness

Fire and lava deal 50% more damage.

## Abilities

### Glacial Prison (`glacial_prison`)

Lift the mob you're looking at and lock it inside ice, then shatter it.

- Cooldown: 15 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Glacial Prison** (`glacial_prison_tempo`): Glacial Prison cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Cold Guard** (`prison_guard`): After Glacial Prison, Resistance I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires glacial_prison_tempo.
- **Chill Rush** (`prison_chill`): After Glacial Prison, Speed I for 4s per rank. Rank 2, cost 1 point(s) per rank; requires glacial_prison_tempo.
- **Permafrost** (`prison_cap`): Glacial Prison cooldown -4s and it grants 3 hearts of absorption. Rank 1, cost 2 point(s) per rank; requires prison_guard, prison_chill.

### Frost Nova (`frost_nova`)

Release a freezing ring that damages and slows nearby enemies.

- Cooldown: 18 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_frost_nova`

**Ability upgrades**

- **Quick Frost Nova** (`frost_nova_cooldown`): Frost Nova cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Frost Nova** (`frost_nova_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires frost_nova_cooldown.
- **Focused Frost Nova** (`frost_nova_branch_b`): Damage +2 per rank. Rank 3, cost 1 point(s) per rank; requires frost_nova_cooldown.
- **Deep Frost Nova** (`frost_nova_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires frost_nova_branch_a.
- **Refined Frost Nova** (`frost_nova_branch_b_plus`): Further improve damage by 2 per rank. Rank 2, cost 1 point(s) per rank; requires frost_nova_branch_b.
- **Frost Nova Mastery** (`frost_nova_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires frost_nova_branch_a_plus, frost_nova_branch_b_plus.

### Ice Wall (`ice_wall`)

Raise a defensive frost ward around yourself, granting temporary protection.

- Cooldown: 22 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_ice_wall`

**Ability upgrades**

- **Quick Ice Wall** (`ice_wall_cooldown`): Ice Wall cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Ice Wall** (`ice_wall_branch_a`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires ice_wall_cooldown.
- **Focused Ice Wall** (`ice_wall_branch_b`): Width +1 per rank. Rank 3, cost 1 point(s) per rank; requires ice_wall_cooldown.
- **Deep Ice Wall** (`ice_wall_branch_a_plus`): Further improve seconds by 1 per rank. Rank 3, cost 1 point(s) per rank; requires ice_wall_branch_a.
- **Refined Ice Wall** (`ice_wall_branch_b_plus`): Further improve width by 1 per rank. Rank 2, cost 1 point(s) per rank; requires ice_wall_branch_b.
- **Ice Wall Mastery** (`ice_wall_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires ice_wall_branch_a_plus, ice_wall_branch_b_plus.

## Main skill tree

- **Deep Freeze** (`deep_freeze`): Glacial Prison lasts 0.5s longer per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Heft** (`heft`): +0.5 attack damage per rank while holding the axe. Rank 2, cost 1 point(s) per rank; requires deep_freeze.
- **Frostbite Edge** (`frostbite_edge`): +5% axe damage per rank. Rank 3, cost 1 point(s) per rank; requires deep_freeze.
- **Shatter** (`shatter`): The shatter deals 3 more damage and slows mobs around it. Rank 1, cost 1 point(s) per rank; requires frostbite_edge.
- **Rime** (`rime`): Axe hits have a 10% chance per rank to freeze the target. Rank 3, cost 1 point(s) per rank; requires shatter.
- **Cold Kill** (`cold_kill`): Kills give 1 heart of absorption per rank for 10s. Rank 2, cost 1 point(s) per rank; requires shatter.
- **Avalanche** (`avalanche`): +25% damage against burning mobs. Rank 1, cost 1 point(s) per rank; requires rime.
- **Chill Edge** (`chill_edge`): Axe hits slow the target for 1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Snow Blood** (`snow_blood`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires chill_edge.
- **Thick Fur** (`thick_fur`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires chill_edge.
- **Brittle** (`brittle`): Frozen or slowed mobs take +40% damage from your axe. Rank 1, cost 1 point(s) per rank; requires thick_fur.
- **Hearth** (`hearth`): Take 8% less fire damage per rank (eases your weakness). Rank 3, cost 1 point(s) per rank; requires brittle.
- **Glacier** (`glacier`): +10% knockback resistance per rank. Rank 2, cost 1 point(s) per rank; requires brittle.
- **Yeti** (`yeti`): +4 max health in cold biomes. Rank 1, cost 1 point(s) per rank; requires hearth.
- **Cold Blood** (`cold_blood`): Regeneration in cold biomes. Rank 1, cost 1 point(s) per rank; requires none.
- **Powder Feet** (`powder_feet`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires cold_blood.
- **Snowstep** (`snowstep`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires cold_blood.
- **Winter's Hide** (`winter_hide`): +4 armor in cold biomes. Rank 1, cost 1 point(s) per rank; requires snowstep.
- **Frozen Lungs** (`frozen_lungs`): +1 oxygen per rank. Rank 3, cost 1 point(s) per rank; requires winter_hide.
- **Ice Scholar** (`ice_scholar`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires winter_hide.
- **Blizzard Born** (`blizzard_born`): Speed I and Strength I in cold biomes. Rank 1, cost 1 point(s) per rank; requires frozen_lungs.
- **Unlock: Frost Nova** (`unlock_frost_nova`): Unlocks the Frost Nova ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Ice Wall** (`unlock_ice_wall`): Unlocks the Ice Wall ability. Rank 1, cost 2 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
