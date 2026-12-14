# Lineage Bosses

A companion plugin (`bosses-2.0.0.jar`) that needs Lineage. Each boss is a Mannequin with the character's skin, plus its Stand model when BetterModel is installed.

| Boss | Where and when | Special reward |
|---|---|---|
| [Kars](../design/bosses/kars.md) | Windswept hills, meadows, groves, snowy slopes · night | — |
| [DIO](../design/bosses/dio.md) | Desert · night | — |
| [Yoshikage Kira](../design/bosses/kira.md) | Plains, sunflower plains, meadows, savannas · any time | — |
| [Diavolo](../design/bosses/diavolo.md) | Badlands · any time | — |
| [Enrico Pucci](../design/bosses/pucci.md) | Stony peaks · any time | Stand Arrow |
| [Funny Valentine](../design/bosses/valentine.md) | Plains, sunflower plains · day | Saint's Corpse part |
| [Ringo Roadagain](../design/bosses/ringo.md) | Badlands, savanna plateaus · day | Saint's Corpse part |
| [Diego Brando](../design/bosses/diego.md) | Jungles, savannas · any time | Saint's Corpse part |
| [Pannacotta Fugo](../design/bosses/fugo.md) | Swamps, mangroves · any time | Stand Arrow |
| [Weather Report](../design/bosses/weather_report.md) | Peaks, snowy slopes, windswept hills · rain or storm | Rebirth Star |

## How a fight works

- Every few minutes each boss rolls to spawn near a survival player who is in its biome at the right time.
- Big attacks are marked on the ground (circle, line or cone) before they land. Step out of the mark.
- Bosses change phase at set health thresholds and gain new moves.
- When it dies, XP is split by each player's share of the damage. Each loot roll goes to one player, weighted by damage. The special reward goes to whoever did the most. Below 5% of the damage you get nothing.
- Leave a boss alone and it heals to full, then leaves.

The roadmap is in [design/ROADMAP.md](../design/ROADMAP.md).

## Skins

The skins live in the `resourcepack/` folder at the repo root (`assets/lineage/textures/entity/boss/<id>.png`) and every boss in `bosses.yml` points at one through `patch: "lineage:entity/boss/<id>"`. Zip the contents of `resourcepack/` (with `pack.mcmeta` at the zip root) and serve it as the server resource pack, otherwise the bosses show up with the default skin. To use a signed Mojang skin instead, fill `value` and `signature` for that boss. Credits are in `NOTICE.md`. Zipping, publishing and the `server.properties` setup are in [RESOURCEPACK.md](RESOURCEPACK.md).
