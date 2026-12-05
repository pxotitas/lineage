# Configuration

All files are in `plugins/Lineage/` and are created on first start.

## config.yml

| Key | Default | What it does |
|---|---|---|
| `combat.pvp-damage-multiplier` | 0.8 | Ability damage against players. |
| `combat.tag-seconds` | 15 | How long combat tag lasts. |
| `status.max-tenacity` | 0.6 | The most tenacity can shorten a status. |
| `status.diminishing-returns.window-seconds` | 15 | Window in which repeated statuses get weaker. |
| `status.diminishing-returns.steps` | [1.0, 0.6, 0.3, 0.0] | Duration multiplier for the 1st, 2nd, 3rd and 4th status in that window. |
| `vfx.particle-budget-per-tick` | 4000 | Particle cap per tick for the whole server. |
| `progression.max-level` | 50 | Level cap. |
| `progression.hunt-xp` | 250 | XP that predator lineages get for a player kill. |
| `xp.per-health` | 1.0 | Kill XP per point of the victim's max health. |
| `xp.hostile-bonus` / `xp.boss-bonus` | 1.5 / 4.0 | Multipliers for hostile mobs and vanilla bosses. |
| `xp.overrides.<mob>` | — | Fixed XP for a mob type. |
| `locale.default` | en-US | Language for players who haven't picked one. |
| `stand-arrow.*` | — | Stand Arrow recipe (shape, ingredients) and the Gold Experience level needed to use it. |

## tree.yml

`tier-gate` (points needed in a branch's lower tiers to open the next tier), `points-per-level`, `starting-points` and `reset-cost-levels`.

## corpse.yml

The Saint's Corpse:

- `one-per-server`: each part exists only once.
- `drop-on-death`: a dying holder drops one part, even with keepInventory.
- `classes`: the lineages that get the bonuses.
- `sources`: archaeology and chest chances, and the loot tables.
- `bonuses`: bonus per part, per specific part, and for the full corpse.

## classes/<id>.yml

Generated from `tools/content/specs`. Each file has the numbers of a lineage's abilities and its skill tree. To change them, edit the spec and run `python3 tools/content/build.py`.

## Lineage Bosses: plugins/LineageBosses/bosses.yml

| Key | Default | What it does |
|---|---|---|
| `spawn.check-minutes` | 5 | How often each boss rolls to spawn. |
| `spawn.max-alive` | 2 | Bosses alive at the same time. |
| `spawn.min-distance` / `max-distance` | 24 / 40 | How far from the chosen player it appears. |
| `arena-radius` | 40 | How far a boss can be pulled from its spawn before it walks back. |
| `reset-seconds` | 30 | With no one around for this long, the boss heals to full. |
| `despawn-minutes` | 3 | With no one around for this long, the boss leaves. |
| `min-share` | 0.05 | Minimum share of the damage to get any reward. |
| `damage-multiplier` | 1.0 | Scales all boss damage. |
| `health-per-extra-player` | 0.5 | Extra health per player nearby when it spawns. |
| `bosses.<id>.*` | — | `enabled`, `health`, `xp`, `chance`, `biomes`, `time` (day/night/any), `skin` and `loot` (`item`, `amount`, `chance`). |

Boss skins: paste a `value` and `signature` from mineskin.org, or set `patch` to a texture key from your resource pack.
