# Herobrine

A presence from beyond the world. The unseen can vanish, haunt and call down the storm.

| Field | Value |
|---|---|
| Stable ID | `herobrine` |
| Homeland | Dark Forest |
| Kit | Herobrine's Mark |
| Behavior | `herobrine` |
| Arcana affinities | None |

## Passive

Night Stalker: gain Speed I while the surrounding light level is 7 or lower.

## Weakness

Sunlight Exposure: take 20% more damage under direct daylight.

## Abilities

### Blink (`blink`)

Disappear and reappear where your gaze reaches.

- Cooldown: 12 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Far Reach** (`blink_range`): Blink range +1 block per rank. Rank 3, cost 2 point(s) per rank; requires none.
- **Faster Vanishing** (`blink_cooldown`): Blink cooldown -1 second per rank. Rank 3, cost 2 point(s) per rank; requires blink_range.
- **Afterimage** (`afterimage`): Leave a brief visual afterimage when blinking. Rank 1, cost 2 point(s) per rank; requires blink_range.
- **World Skip** (`blink_mastery`): Blink range +3 and cooldown -2 seconds. Rank 1, cost 3 point(s) per rank; requires blink_cooldown, afterimage.

### Haunt (`haunt`)

Create false silhouettes and disorient nearby enemies.

- Cooldown: 24 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `unlock_haunt`

**Ability upgrades**

- **Lingering Fear** (`haunt_duration`): Decoys last +1 second per rank. Rank 3, cost 2 point(s) per rank; requires none.
- **Many Faces** (`haunt_count`): Create one additional decoy per rank. Rank 3, cost 2 point(s) per rank; requires haunt_duration.
- **Dreadful Glance** (`blind_duration`): Blindness lasts +1 second per rank. Rank 2, cost 2 point(s) per rank; requires haunt_duration.
- **The Many** (`haunt_mastery`): Create two more decoys and extend their duration. Rank 1, cost 3 point(s) per rank; requires haunt_count, blind_duration.

### Call the Storm (`lightning`)

Call down a supernatural lightning strike on nearby enemies.

- Cooldown: 22 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `unlock_lightning`

**Ability upgrades**

- **Charged Strike** (`lightning_damage`): Lightning damage +2 per rank. Rank 3, cost 2 point(s) per rank; requires none.
- **Storm Reach** (`lightning_radius`): Strike radius +1 block per rank. Rank 3, cost 2 point(s) per rank; requires lightning_damage.
- **Forked Storm** (`lightning_chain`): Lightning damage +1 per rank. Rank 2, cost 2 point(s) per rank; requires lightning_damage.
- **Herobrine's Wrath** (`storm_mastery`): Strike harder and farther; cooldown -3 seconds. Rank 1, cost 3 point(s) per rank; requires lightning_radius, lightning_chain.

## Main skill tree

- **Unseen Step** (`unseen_step`): +1% movement speed per rank. Rank 3, cost 2 point(s) per rank; requires none.
- **Haunting Presence** (`unlock_haunt`): Unlock Haunt. Rank 1, cost 2 point(s) per rank; requires unseen_step.
- **Storm Omen** (`unlock_lightning`): Unlock Call the Storm. Rank 1, cost 2 point(s) per rank; requires unseen_step.
- **Shadow Vitality** (`shadow_vitality`): +1 max health per rank. Rank 3, cost 2 point(s) per rank; requires none.
- **Void Resistance** (`void_resistance`): Take 10% less wither and poison damage per rank. Rank 2, cost 2 point(s) per rank; requires shadow_vitality.
- **Sunless Heart** (`sunless_heart`): Strengthen the darkness that fuels your passive. Rank 1, cost 6 point(s) per rank; requires void_resistance.
- **Night Terror** (`night_terror`): Haunt blinds targets for +1 second per rank. Rank 2, cost 2 point(s) per rank; requires unlock_haunt.
- **Unmistakable Presence** (`herobrine_presence`): Haunt creates one additional decoy per rank. Rank 2, cost 2 point(s) per rank; requires night_terror.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
