# Secret Herobrine lineage

Herobrine is a full primary lineage, not a subclass. Its class definition and Java behavior are included in Lineage, but it is hidden from ordinary class selection until Lineage Bosses awards the unlock.

## Unlock ownership

The seasonal encounter belongs to the separate **Lineage Bosses** plugin. Lineage exposes a public bridge for the companion plugin to unlock Herobrine on the winning player. Lineage itself does not run the Christmas event or decide the boss reward.

The companion encounter is gated by a player-caused Ender Dragon death during its configured December 24–25 UTC window. The highest-damage eligible player receives the unlock; if the winner is offline, the companion plugin delivers it on their next join.

## Switching and saved progression

- Only one primary lineage is active at a time.
- Switching to or from Herobrine is free and does not consume a Rebirth Star.
- Switching between two ordinary lineages still follows the Rebirth flow.
- Herobrine and the player's other primary lineage keep separate levels, XP, skill ranks, custom binds and prestige markers.
- Per-class snapshots are stored in `plugins/Lineage/class-progress.yml`.
- HUD and empty-hand casting preferences remain player-wide settings.

The class bridge rejects an unlock attempt if the Herobrine class definition is unavailable. The ordinary Lineage class picker does not expose the secret class before the unlock is recorded.

## Project boundary

The Lineage repository contains Herobrine's primary-class definition and the persistence/switching bridge. The seasonal encounter, boss model, altar, reward attribution and announcement are implemented in the separate Lineage Bosses repository.
