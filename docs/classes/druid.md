# Druid

Keeper of the flower forests. Things grow where you walk.

| Field | Value |
|---|---|
| Stable ID | `druid` |
| Homeland | Flower Forest |
| Kit | Druid's Staff |
| Behavior | `druid` |
| Arcana affinities | harvest, magnetism, featherstep |

## Passive

Crops near you grow faster, bees never attack you and you regenerate in flower forests. Your staff hits hard and can slow.

## Weakness

Weakness I in the Nether.

## Abilities

### Bloom (`bloom`)

Heal yourself and nearby players with a burst of flowers.

- Cooldown: 18 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Bloom** (`bloom_tempo`): Bloom cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Wide Bloom** (`bloom_wide`): Bloom reaches 1 block further per rank. Rank 2, cost 1 point(s) per rank; requires bloom_tempo.
- **Petal Shell** (`bloom_shell`): Bloom gives you 2 hearts of absorption per rank. Rank 2, cost 1 point(s) per rank; requires bloom_tempo.
- **Everbloom** (`bloom_cap`): Bloom heals 2 more hearts and gives you Resistance I for 5s. Rank 1, cost 1 point(s) per rank; requires bloom_wide, bloom_shell.

### Entangling Roots (`entangling_roots`)

Roots seize nearby enemies, slowing and weakening them.

- Cooldown: 16 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_entangling_roots`

**Ability upgrades**

- **Quick Entangling Roots** (`entangling_roots_cooldown`): Entangling Roots cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Entangling Roots** (`entangling_roots_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires entangling_roots_cooldown.
- **Focused Entangling Roots** (`entangling_roots_branch_b`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires entangling_roots_cooldown.
- **Deep Entangling Roots** (`entangling_roots_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires entangling_roots_branch_a.
- **Refined Entangling Roots** (`entangling_roots_branch_b_plus`): Further improve seconds by 1 per rank. Rank 2, cost 1 point(s) per rank; requires entangling_roots_branch_b.
- **Entangling Roots Mastery** (`entangling_roots_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires entangling_roots_branch_a_plus, entangling_roots_branch_b_plus.

### Wild Shape (`wild_shape`)

Call on the strength of the wild, empowering your body for a short time.

- Cooldown: 24 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_wild_shape`

**Ability upgrades**

- **Quick Wild Shape** (`wild_shape_cooldown`): Wild Shape cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Wild Shape** (`wild_shape_branch_a`): Seconds +1 per rank. Rank 3, cost 1 point(s) per rank; requires wild_shape_cooldown.
- **Focused Wild Shape** (`wild_shape_branch_b`): Amplifier +1 per rank. Rank 3, cost 1 point(s) per rank; requires wild_shape_cooldown.
- **Deep Wild Shape** (`wild_shape_branch_a_plus`): Further improve seconds by 1 per rank. Rank 3, cost 1 point(s) per rank; requires wild_shape_branch_a.
- **Refined Wild Shape** (`wild_shape_branch_b_plus`): Further improve amplifier by 1 per rank. Rank 2, cost 1 point(s) per rank; requires wild_shape_branch_b.
- **Wild Shape Mastery** (`wild_shape_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires wild_shape_branch_a_plus, wild_shape_branch_b_plus.

## Main skill tree

- **Verdant** (`verdant`): Growth aura radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Sap** (`sap`): Staff hits heal 4% of the damage per rank. Rank 2, cost 1 point(s) per rank; requires verdant.
- **Thorn Staff** (`thorn_staff`): +0.5 attack damage per rank while holding the staff. Rank 3, cost 1 point(s) per rank; requires verdant.
- **Overgrowth** (`overgrowth`): The growth aura works twice as often. Rank 1, cost 1 point(s) per rank; requires thorn_staff.
- **Briar** (`briar`): Staff hits have a 8% chance per rank to poison for 3s. Rank 3, cost 1 point(s) per rank; requires overgrowth.
- **Compost** (`compost`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires overgrowth.
- **Wrath of the Oak** (`wrath_of_oak`): +20% damage with your staff. Rank 1, cost 1 point(s) per rank; requires briar.
- **Mending Bloom** (`mending_bloom`): Bloom heals 1 more heart per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Dew** (`dew`): Take 10% less poison and magic damage per rank. Rank 2, cost 1 point(s) per rank; requires mending_bloom.
- **Barkskin** (`barkskin`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires mending_bloom.
- **Cleanse** (`cleanse`): Bloom removes harmful effects. Rank 1, cost 1 point(s) per rank; requires barkskin.
- **Deep Roots** (`deep_roots`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires cleanse.
- **Seasons** (`seasons`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires cleanse.
- **Heartwood** (`heartwood`): +4 max health. Rank 1, cost 1 point(s) per rank; requires deep_roots.
- **Bramble** (`bramble`): Mobs that hit you take 1 damage per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Fern Step** (`fern_step`): +0.25 step height per rank. Rank 2, cost 1 point(s) per rank; requires bramble.
- **Pollen Trail** (`pollen`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires bramble.
- **Entangle** (`entangle`): Bloom roots hostile mobs around you for 3s. Rank 1, cost 1 point(s) per rank; requires pollen.
- **Canopy** (`canopy`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires entangle.
- **Wild Luck** (`wild_luck`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires entangle.
- **Grove Keeper** (`grove_keeper`): All cooldowns -12%. Rank 1, cost 1 point(s) per rank; requires canopy.
- **Unlock: Entangling Roots** (`unlock_entangling_roots`): Unlocks the Entangling Roots ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Wild Shape** (`unlock_wild_shape`): Unlocks the Wild Shape ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
