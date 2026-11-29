# Necromancer

A grave-keeper from the soul sand valleys who never lets the dead rest.

| Field | Value |
|---|---|
| Stable ID | `necromancer` |
| Homeland | Soul Sand Valley |
| Kit | Soul Scythe |
| Behavior | `necromancer` |
| Arcana affinities | soul_siphon, last_breath, soulbound |

## Passive

Undead mobs leave you alone until you strike them. Your scythe hits harder than a hoe should.

## Weakness

Healing potions and Regeneration heal you 50% less.

## Abilities

### Raise Dead (`raise_dead`)

Raise 2 undead thralls for 20s that fight whatever you fight.

- Cooldown: 35 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Raise Dead** (`raise_dead_tempo`): Raise Dead cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Bone Ward** (`raise_ward`): Raising the dead gives Resistance I for 5s per rank. Rank 2, cost 1 point(s) per rank; requires raise_dead_tempo.
- **Soul Tithe** (`raise_feed`): Raising the dead heals 2 hearts per rank. Rank 2, cost 1 point(s) per rank; requires raise_dead_tempo.
- **Army of Darkness** (`raise_cap`): Raise Dead cooldown -8s and gives Strength I for 10s. Rank 1, cost 1 point(s) per rank; requires raise_ward, raise_feed.

### Bone Spear (`bone_spear`)

Launch a piercing bone projectile toward your target.

- Cooldown: 16 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_bone_spear`

**Ability upgrades**

- **Quick Bone Spear** (`bone_spear_cooldown`): Bone Spear cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Bone Spear** (`bone_spear_branch_a`): Range +1 per rank. Rank 3, cost 1 point(s) per rank; requires bone_spear_cooldown.
- **Focused Bone Spear** (`bone_spear_branch_b`): Damage +2 per rank. Rank 3, cost 1 point(s) per rank; requires bone_spear_cooldown.
- **Deep Bone Spear** (`bone_spear_branch_a_plus`): Further improve range by 1 per rank. Rank 3, cost 1 point(s) per rank; requires bone_spear_branch_a.
- **Refined Bone Spear** (`bone_spear_branch_b_plus`): Further improve damage by 2 per rank. Rank 2, cost 1 point(s) per rank; requires bone_spear_branch_b.
- **Bone Spear Mastery** (`bone_spear_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires bone_spear_branch_a_plus, bone_spear_branch_b_plus.

### Corpse Explosion (`corpse_explosion`)

Detonate dark energy around you, damaging and weakening nearby enemies.

- Cooldown: 24 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_corpse_explosion`

**Ability upgrades**

- **Quick Corpse Explosion** (`corpse_explosion_cooldown`): Corpse Explosion cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Greater Corpse Explosion** (`corpse_explosion_branch_a`): Radius +1 per rank. Rank 3, cost 1 point(s) per rank; requires corpse_explosion_cooldown.
- **Focused Corpse Explosion** (`corpse_explosion_branch_b`): Damage +2 per rank. Rank 3, cost 1 point(s) per rank; requires corpse_explosion_cooldown.
- **Deep Corpse Explosion** (`corpse_explosion_branch_a_plus`): Further improve radius by 1 per rank. Rank 3, cost 1 point(s) per rank; requires corpse_explosion_branch_a.
- **Refined Corpse Explosion** (`corpse_explosion_branch_b_plus`): Further improve damage by 2 per rank. Rank 2, cost 1 point(s) per rank; requires corpse_explosion_branch_b.
- **Corpse Explosion Mastery** (`corpse_explosion_mastery`): Increase its main parameter and reduce cooldown by another 3s. Rank 1, cost 3 point(s) per rank; requires corpse_explosion_branch_a_plus, corpse_explosion_branch_b_plus.

## Main skill tree

- **Legion** (`legion`): Raise 1 more thrall per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Grave Blade** (`grave_blade`): +0.5 attack damage per rank while holding the scythe. Rank 2, cost 1 point(s) per rank; requires legion.
- **Reaper** (`reaper`): +5% scythe damage per rank. Rank 3, cost 1 point(s) per rank; requires legion.
- **Wither Knights** (`wither_knights`): Your thralls rise as wither skeletons. Rank 1, cost 1 point(s) per rank; requires reaper.
- **Wither Touch** (`wither_touch`): Scythe hits have a 8% chance per rank to apply Wither for 3s. Rank 3, cost 1 point(s) per rank; requires wither_knights.
- **Bone Meal** (`bone_meal`): +5% damage per rank against undead. Rank 2, cost 1 point(s) per rank; requires wither_knights.
- **Soul Reap** (`soul_reap`): Scythe hits heal 8% of the damage. Rank 1, cost 1 point(s) per rank; requires wither_touch.
- **Soul Harvest** (`soul_harvest`): Kills by you or your thralls heal 1 heart per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Marrow** (`marrow`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires soul_harvest.
- **Ossified** (`ossified`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires soul_harvest.
- **Phylactery** (`phylactery`): Once every 10 minutes, survive a killing blow with 2 hearts. Rank 1, cost 1 point(s) per rank; requires ossified.
- **Cold Flesh** (`cold_flesh`): Take 10% less wither and poison damage per rank. Rank 3, cost 1 point(s) per rank; requires phylactery.
- **Black Tome** (`tome`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires phylactery.
- **Lich** (`lich`): +4 max health and Resistance I at night. Rank 1, cost 1 point(s) per rank; requires cold_flesh.
- **Grave Chill** (`grave_chill`): Thrall hits slow the target for 1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Scythe** (`long_scythe`): +0.5 entity reach per rank. Rank 2, cost 1 point(s) per rank; requires grave_chill.
- **Shade Walk** (`shade_walk`): +3% movement speed per rank at night. Rank 3, cost 1 point(s) per rank; requires grave_chill.
- **Death Pact** (`death_pact`): Fallen thralls burst in soul fire, hurting enemies nearby. Rank 1, cost 1 point(s) per rank; requires shade_walk.
- **Grave Fall** (`grave_fall`): Take 15% less fall damage per rank. Rank 3, cost 1 point(s) per rank; requires death_pact.
- **Omen** (`omen`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires death_pact.
- **Dark Ritual** (`dark_ritual`): All cooldowns -12%. Rank 1, cost 1 point(s) per rank; requires grave_fall.
- **Unlock: Bone Spear** (`unlock_bone_spear`): Unlocks the Bone Spear ability. Rank 1, cost 1 point(s) per rank; requires none.
- **Unlock: Corpse Explosion** (`unlock_corpse_explosion`): Unlocks the Corpse Explosion ability. Rank 1, cost 1 point(s) per rank; requires none.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
