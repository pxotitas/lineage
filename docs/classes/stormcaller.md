# Stormcaller

A shaman of the windswept hills who talks to storms.
Made entirely of JSON, as an example.

| Field | Value |
|---|---|
| Stable ID | `stormcaller` |
| Homeland | Windswept Hills |
| Kit | Storm Rod |
| Behavior | `custom` |
| Arcana affinities | stormbrand, updraft, grapple |

## Passive

Lightning barely touches you and storms give you Speed I. Your rod hits hard.

## Weakness

Water conducts: you take 25% more damage while in water.

## Abilities

### Lightning Lance (`lightning_lance`)

Call a bolt of lightning down on the mob you look at.

- Cooldown: 10 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Lightning Lance** (`lightning_lance_tempo`): Lightning Lance cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **High Voltage** (`ll_power`): Lightning Lance deals 1.5 more damage per rank. Rank 2, cost 1 point(s) per rank; requires lightning_lance_tempo.
- **Long Bolt** (`ll_reach`): Lightning Lance reaches 8 blocks further per rank. Rank 2, cost 1 point(s) per rank; requires lightning_lance_tempo.
- **Stunning Bolt** (`ll_cap`): The bolt also stuns (Slowness III) and the cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires ll_power, ll_reach.

### Tailwind (`tailwind`)

A wind at your back: you and nearby players get Speed II and Jump Boost II.

- Cooldown: 20 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Tailwind** (`tailwind_tempo`): Tailwind cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Long Wind** (`tw_long`): Tailwind lasts 2s longer per rank. Rank 2, cost 1 point(s) per rank; requires tailwind_tempo.
- **War Wind** (`tw_strength`): Tailwind also gives Strength I. Rank 2, cost 1 point(s) per rank; requires tailwind_tempo.
- **Trade Winds** (`tw_cap`): Tailwind cooldown -5s and gives you 2 hearts of absorption. Rank 1, cost 1 point(s) per rank; requires tw_long, tw_strength.
- **Quickstep** (`tailwind_quickstep`): Casting Tailwind grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires tw_long.
- **Resonant Ward** (`tailwind_ward`): Casting Tailwind grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires tw_strength.

### Thunderclap (`thunderclap`)

A shockwave of thunder that hurts and throws back everything around you.

- Cooldown: 12 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Thunderclap** (`thunderclap_tempo`): Thunderclap cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Rolling Thunder** (`tc_wide`): Thunderclap reaches 1 block further per rank. Rank 2, cost 1 point(s) per rank; requires thunderclap_tempo.
- **Boom** (`tc_power`): Thunderclap deals 1.5 more damage per rank. Rank 2, cost 1 point(s) per rank; requires thunderclap_tempo.
- **Sonic Boom** (`tc_cap`): Thunderclap throws harder and its cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires tc_wide, tc_power.
- **Quickstep** (`thunderclap_quickstep`): Casting Thunderclap grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires tc_wide.
- **Resonant Ward** (`thunderclap_ward`): Casting Thunderclap grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires tc_power.

## Main skill tree

- **Static Rod** (`static_rod`): +5% damage with your lineage item per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Charged** (`charged`): +0.5 attack damage per rank with your lineage item. Rank 2, cost 1 point(s) per rank; requires static_rod.
- **Arc** (`arc`): Hits have a 8% chance per rank to slow the target for 2s. Rank 3, cost 1 point(s) per rank; requires static_rod.
- **Conduit** (`conduit`): Hits heal you for 6% of the damage. Rank 1, cost 1 point(s) per rank; requires arc.
- **Overcharge** (`overcharge`): +6% damage per rank against monsters. Rank 3, cost 1 point(s) per rank; requires conduit.
- **Ozone** (`ozone`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires conduit.
- **Thunder God** (`thunder_god`): +20% damage in the Windswept Hills. Rank 1, cost 1 point(s) per rank; requires overcharge.
- **Grounded** (`grounded`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Insulated** (`insulated`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires grounded.
- **Windbreak** (`windbreak`): Take 8% less projectile damage per rank. Rank 3, cost 1 point(s) per rank; requires grounded.
- **Eye of the Storm** (`eye_storm`): Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires windbreak.
- **Stand Firm** (`stand_firm`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires eye_storm.
- **Barometer** (`barometer`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires eye_storm.
- **Storm Body** (`storm_body`): +6 max health. Rank 1, cost 1 point(s) per rank; requires stand_firm.
- **Gale** (`gale`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Updraft** (`updraft_fall`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires gale.
- **Crosswind** (`crosswind`): +0.25 step height per rank. Rank 3, cost 1 point(s) per rank; requires gale.
- **Hilltop** (`hilltop`): Speed I in the Windswept Hills. Rank 1, cost 1 point(s) per rank; requires crosswind.
- **Jet Stream** (`jet_stream`): All cooldowns -4% per rank. Rank 3, cost 1 point(s) per rank; requires hilltop.
- **Four Leaf** (`four_leaf`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires hilltop.
- **Hurricane** (`hurricane`): All cooldowns -10% and Regeneration in the Windswept Hills. Rank 1, cost 1 point(s) per rank; requires jet_stream.
- **Apex Mastery** (`late_mastery`): +5% damage with your lineage item per rank. Rank 1, cost 2 point(s) per rank; requires charged.
- **Unyielding** (`unyielding`): Take 5% less damage from all sources. Rank 1, cost 2 point(s) per rank; requires updraft_fall.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
