# King Crimson

A Stand that erases time itself.
Only the result remains.

| Field | Value |
|---|---|
| Stable ID | `king_crimson` |
| Homeland | Stony Shore |
| Kit | None |
| Behavior | `king_crimson` |
| Arcana affinities | hemorrhage, backstab, phase_step |

## Passive

Your Stand fights for you: +3 damage with an empty hand and an 8% chance to dodge melee hits.

## Weakness

Arrogance: 2 less armor.

## Abilities

### Impalement (`impalement`)

Drive your Stand's arm through the target: heavy damage and bleeding.

- Cooldown: 10 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Impalement** (`impalement_tempo`): Impalement cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Deep Wound** (`imp_depth`): Impalement deals 2 more damage per rank. Rank 2, cost 1 point(s) per rank; requires impalement_tempo.
- **Bleed Out** (`imp_bleed`): Bleeding lasts 1s longer per rank. Rank 2, cost 1 point(s) per rank; requires impalement_tempo.
- **Heart Grab** (`imp_cap`): Impalement reaches 2 blocks further and heals you 2 hearts. Rank 1, cost 1 point(s) per rank; requires imp_depth, imp_bleed.

### Epitaph (`epitaph`)

See the next seconds: nearby mobs glow and the next hit on you misses as you appear behind the attacker.

- Cooldown: 18 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Epitaph** (`epitaph_tempo`): Epitaph cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Prophecy** (`epi_long`): Epitaph lasts 1s longer per rank. Rank 2, cost 1 point(s) per rank; requires epitaph_tempo.
- **Wide Sight** (`epi_wide`): Epitaph reveals mobs 4 blocks further per rank. Rank 2, cost 1 point(s) per rank; requires epitaph_tempo.
- **Diavolo** (`epi_cap`): Epitaph cooldown -4s and casting it gives Speed II for 5s. Rank 1, cost 1 point(s) per rank; requires epi_long, epi_wide.
- **Quickstep** (`epitaph_quickstep`): Casting Epitaph grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires epi_long.
- **Resonant Ward** (`epitaph_ward`): Casting Epitaph grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires epi_wide.

### Time Erase (`time_erase`)

Erase a few seconds: you can't be seen, hit or targeted, and projectiles pass through you. Your first hit after it lands harder.

- Cooldown: 30 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Time Erase** (`time_erase_tempo`): Time Erase cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Erased Seconds** (`erase_long`): Time Erase lasts 0.5s longer per rank. Rank 2, cost 1 point(s) per rank; requires time_erase_tempo.
- **Execution** (`erase_exit`): The first hit after Time Erase deals another 20% per rank. Rank 2, cost 1 point(s) per rank; requires time_erase_tempo.
- **King of Time** (`erase_cap`): Time Erase lasts 2 more seconds and its cooldown drops 6s. Rank 1, cost 1 point(s) per rank; requires erase_long, erase_exit.
- **Quickstep** (`time_erase_quickstep`): Casting Time Erase grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires erase_long.
- **Resonant Ward** (`time_erase_ward`): Casting Time Erase grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires erase_exit.

## Main skill tree

- **Crimson Fist** (`crimson_fist`): +5% damage with an empty hand per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Chop** (`chop`): +0.5 attack damage per rank with an empty hand. Rank 2, cost 1 point(s) per rank; requires crimson_fist.
- **Bloodline** (`bloodline`): Hits have a 8% chance per rank to make the target bleed (Wither) for 2s. Rank 3, cost 1 point(s) per rank; requires crimson_fist.
- **Vein Rip** (`vein_rip`): Hits heal you for 6% of the damage. Rank 1, cost 1 point(s) per rank; requires bloodline.
- **Overwhelm** (`overwhelm`): +6% damage per rank against monsters. Rank 3, cost 1 point(s) per rank; requires vein_rip.
- **Boss Mind** (`boss_mind`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires vein_rip.
- **Emperor** (`emperor`): +20% damage in the Stony Shore. Rank 1, cost 1 point(s) per rank; requires overwhelm.
- **Passione** (`passione`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Doppio** (`doppio`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires passione.
- **Sixth Sense** (`sixth_sense`): +2% chance per rank to dodge melee hits. Rank 3, cost 1 point(s) per rank; requires passione.
- **Survivor** (`survivor`): Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires sixth_sense.
- **Unshaken** (`unshaken`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires survivor.
- **Capo** (`capo`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires survivor.
- **Eternal Boss** (`eternal_boss`): +6 max health. Rank 1, cost 1 point(s) per rank; requires unshaken.
- **Stalker** (`stalker`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Shadow Drop** (`shadow_drop`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires stalker.
- **Skip Step** (`skip_step`): +0.25 step height per rank. Rank 3, cost 1 point(s) per rank; requires stalker.
- **Sardinia** (`sardinia`): Speed I in the Stony Shore. Rank 1, cost 1 point(s) per rank; requires skip_step.
- **Prophecy** (`prophecy`): All cooldowns -4% per rank. Rank 3, cost 1 point(s) per rank; requires sardinia.
- **Fortune** (`fortune`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires sardinia.
- **Climax** (`climax`): All cooldowns -10% and Regeneration in the Stony Shore. Rank 1, cost 1 point(s) per rank; requires prophecy.
- **Apex Mastery** (`late_mastery`): +5% damage with your lineage item per rank. Rank 1, cost 2 point(s) per rank; requires chop.
- **Unyielding** (`unyielding`): Take 5% less damage from all sources. Rank 1, cost 2 point(s) per rank; requires shadow_drop.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
