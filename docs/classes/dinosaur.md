# Dinosaur

Carrier of an ancient virus. The beast inside comes out whenever you let it.

| Field | Value |
|---|---|
| Stable ID | `dinosaur` |
| Homeland | Lush Caves |
| Kit | Raptor Claw |
| Behavior | `dinosaur` |
| Arcana affinities | hemorrhage, momentum, featherstep |

## Passive

Raw meat fills you like cooked meat. Jump Boost I.

## Weakness

Cold-blooded: Slowness I in cold biomes.

## Abilities

### Scary Monsters (`scary_monsters`)

Turn into a raptor for 12s: bigger, faster and stronger, and everything that moves around you glows.

- Cooldown: 40 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Scary Monsters** (`scary_monsters_tempo`): Scary Monsters cooldown -3s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Monster Hide** (`monster_hide`): Transforming gives Resistance I for 6s per rank. Rank 2, cost 1 point(s) per rank; requires scary_monsters_tempo.
- **Hunger** (`monster_heal`): Transforming heals 2 hearts per rank. Rank 2, cost 1 point(s) per rank; requires scary_monsters_tempo.
- **King of Lizards** (`monster_cap`): Scary Monsters cooldown -8s and gives Strength I for 10s. Rank 1, cost 1 point(s) per rank; requires monster_hide, monster_heal.

### Tail Swipe (`tail_swipe`)

Sweep your tail around you, damaging and knocking back enemies.

- Cooldown: 16 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_tail_swipe`

**Ability upgrades**

- **Quick Tail Swipe** (`tail_swipe_cooldown`): Tail Swipe cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Tail Swipe** (`tail_swipe_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires tail_swipe_cooldown.
- **Focused Tail Swipe** (`tail_swipe_branch_b`): Power +0.2 per rank. Rank 3, cost 1 point(s) per rank; requires tail_swipe_cooldown.
- **Deep Tail Swipe** (`tail_swipe_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires tail_swipe_branch_a.
- **Refined Tail Swipe** (`tail_swipe_branch_b_plus`): Further improve power by 0.2 per rank. Rank 2, cost 1 point(s) per rank; requires tail_swipe_branch_b.
- **Tail Swipe Mastery** (`tail_swipe_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires tail_swipe_branch_a_plus, tail_swipe_branch_b_plus.

### Primal Roar (`primal_roar`)

Terrify nearby enemies, leaving them weak and slow.

- Cooldown: 22 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_primal_roar`

**Ability upgrades**

- **Quick Primal Roar** (`primal_roar_cooldown`): Primal Roar cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Primal Roar** (`primal_roar_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires primal_roar_cooldown.
- **Focused Primal Roar** (`primal_roar_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires primal_roar_cooldown.
- **Deep Primal Roar** (`primal_roar_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires primal_roar_branch_a.
- **Refined Primal Roar** (`primal_roar_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires primal_roar_branch_b.
- **Primal Roar Mastery** (`primal_roar_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires primal_roar_branch_a_plus, primal_roar_branch_b_plus.

## Main skill tree

- **Ferocity** (`ferocity`): Raptor hits deal 1 more damage per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Bite Force** (`bite_force`): +0.5 attack damage per rank. Rank 2, cost 1 point(s) per rank; requires ferocity.
- **Raptor Claws** (`raptor_claws`): +5% damage per rank. Rank 3, cost 1 point(s) per rank; requires ferocity.
- **Contagion** (`contagion`): Raptor hits leave Slowness and Weakness for 5s. Rank 1, cost 1 point(s) per rank; requires raptor_claws.
- **Rend** (`rend`): Hits have a 8% chance per rank to make the target bleed (Wither) for 2s. Rank 3, cost 1 point(s) per rank; requires contagion.
- **Feast** (`feast`): Kills restore 2 hunger per rank. Rank 2, cost 1 point(s) per rank; requires contagion.
- **Apex Predator** (`apex_predator`): +20% damage against animals and monsters. Rank 1, cost 1 point(s) per rank; requires rend.
- **Keen Eyes** (`keen_eyes`): You spot moving things 6 blocks further per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Fossil** (`fossil`): +10% knockback resistance per rank. Rank 2, cost 1 point(s) per rank; requires keen_eyes.
- **Scales** (`scales`): +1 max health per rank. Rank 3, cost 1 point(s) per rank; requires keen_eyes.
- **Stillness** (`stillness`): Standing still in raptor form turns you invisible. Rank 1, cost 1 point(s) per rank; requires scales.
- **Warm Blood** (`warm_blood`): Take 10% less freeze damage per rank. Rank 3, cost 1 point(s) per rank; requires stillness.
- **Living Fossil** (`extinct`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires stillness.
- **Rex Heart** (`rex_heart`): +6 max health. Rank 1, cost 1 point(s) per rank; requires warm_blood.
- **Thick Hide** (`thick_hide`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Tail Balance** (`tail_balance`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires thick_hide.
- **Sprinter** (`sprinter`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires thick_hide.
- **Ancient Blood** (`ancient_blood`): Transforming heals 6 hearts. Rank 1, cost 1 point(s) per rank; requires sprinter.
- **Pounce Legs** (`pounce_legs`): +5% jump strength per rank. Rank 3, cost 1 point(s) per rank; requires ancient_blood.
- **Stomp** (`swamp_stomp`): +0.25 step height per rank. Rank 2, cost 1 point(s) per rank; requires ancient_blood.
- **Primal Instinct** (`primal_instinct`): All cooldowns -12% and Speed I in lush caves. Rank 1, cost 1 point(s) per rank; requires pounce_legs.
- **Unlock: Tail Swipe** (`unlock_tail_swipe`): Unlocks the Tail Swipe ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Primal Roar** (`unlock_primal_roar`): Unlocks the Primal Roar ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
