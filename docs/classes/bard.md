# Bard

A wandering musician from the old birch woods.
Made entirely of JSON, as an example.

| Field | Value |
|---|---|
| Stable ID | `bard` |
| Homeland | Old Growth Birch Forest |
| Kit | Bard's Horn |
| Behavior | `custom` |
| Arcana affinities | echo_strike, mirror, soulbound |

## Passive

Your music lifts you: +10% lineage XP and Luck II.

## Weakness

Fragile: 1 fewer heart.

## Abilities

### Battle Hymn (`battle_hymn`)

Play a war song: you and nearby players get Strength I and Speed I.

- Cooldown: 25 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Battle Hymn** (`battle_hymn_tempo`): Battle Hymn cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Song** (`bh_long`): Battle Hymn lasts 3s longer per rank. Rank 2, cost 1 point(s) per rank; requires battle_hymn_tempo.
- **Loud Song** (`bh_wide`): Battle Hymn reaches 3 blocks further per rank. Rank 2, cost 1 point(s) per rank; requires battle_hymn_tempo.
- **Anthem of Heroes** (`bh_cap`): Battle Hymn also gives Resistance I and its cooldown drops 6s. Rank 1, cost 1 point(s) per rank; requires bh_long, bh_wide.

### Lullaby (`lullaby`)

A soft song: mobs around you fall asleep for a few seconds.

- Cooldown: 20 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Lullaby** (`lullaby_tempo`): Lullaby cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Soft Echo** (`lb_wide`): Lullaby reaches 1 block further per rank. Rank 2, cost 1 point(s) per rank; requires lullaby_tempo.
- **Deep Sleep** (`lb_long`): Lullaby lasts 1s longer per rank. Rank 2, cost 1 point(s) per rank; requires lullaby_tempo.
- **Sandman** (`lb_cap`): Lullaby cooldown -5s and gives you Regeneration I for 6s. Rank 1, cost 1 point(s) per rank; requires lb_wide, lb_long.
- **Quickstep** (`lullaby_quickstep`): Casting Lullaby grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires lb_wide.
- **Resonant Ward** (`lullaby_ward`): Casting Lullaby grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires lb_long.

### Discord (`discord`)

A sour chord: enemies around you are weakened, dazed and glowing.

- Cooldown: 14 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Discord** (`discord_tempo`): Discord cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Lingering Chord** (`dc_long`): Discord lasts 2s longer per rank. Rank 2, cost 1 point(s) per rank; requires discord_tempo.
- **Cacophony** (`dc_wide`): Discord reaches 2 blocks further per rank. Rank 2, cost 1 point(s) per rank; requires discord_tempo.
- **Tritone** (`dc_cap`): Discord also slows and its cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires dc_long, dc_wide.
- **Quickstep** (`discord_quickstep`): Casting Discord grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires dc_long.
- **Resonant Ward** (`discord_ward`): Casting Discord grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires dc_wide.

## Main skill tree

- **Sharp Note** (`sharp_note`): +5% damage with your lineage item per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Crescendo** (`crescendo`): +0.5 attack damage per rank with your lineage item. Rank 2, cost 1 point(s) per rank; requires sharp_note.
- **Dissonance** (`dissonance`): Hits have a 8% chance per rank to daze the target for 2s. Rank 3, cost 1 point(s) per rank; requires sharp_note.
- **Refrain** (`refrain`): Hits heal you for 6% of the damage. Rank 1, cost 1 point(s) per rank; requires dissonance.
- **Fortissimo** (`fortissimo`): +6% damage per rank against monsters. Rank 3, cost 1 point(s) per rank; requires refrain.
- **Encore** (`encore`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires refrain.
- **Magnum Opus** (`magnum_opus`): +20% damage in the Old Growth Birch Forest. Rank 1, cost 1 point(s) per rank; requires fortissimo.
- **Tuned Body** (`tuned_body`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Harmony** (`harmony`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires tuned_body.
- **Deflecting Tune** (`deflecting_tune`): Take 8% less projectile damage per rank. Rank 3, cost 1 point(s) per rank; requires tuned_body.
- **Steady Hands** (`steady_hands`): Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires deflecting_tune.
- **Low Note** (`low_note`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires steady_hands.
- **Muse** (`muse`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires steady_hands.
- **Anthem** (`anthem`): +6 max health. Rank 1, cost 1 point(s) per rank; requires low_note.
- **Tempo** (`tempo`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Soft Landing** (`soft_landing_bard`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires tempo.
- **Dance** (`dance`): +0.25 step height per rank. Rank 3, cost 1 point(s) per rank; requires tempo.
- **Birch Song** (`birch_song`): Speed I in the Old Growth Birch Forest. Rank 1, cost 1 point(s) per rank; requires dance.
- **Rhythm** (`rhythm`): All cooldowns -4% per rank. Rank 3, cost 1 point(s) per rank; requires birch_song.
- **Lucky Tune** (`lucky_tune`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires birch_song.
- **Grand Tour** (`grand_tour`): All cooldowns -10% and Regeneration in the Old Growth Birch Forest. Rank 1, cost 1 point(s) per rank; requires rhythm.
- **Apex Mastery** (`late_mastery`): +5% damage with your lineage item per rank. Rank 1, cost 2 point(s) per rank; requires crescendo.
- **Unyielding** (`unyielding`): Take 5% less damage from all sources. Rank 1, cost 2 point(s) per rank; requires soft_landing_bard.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
