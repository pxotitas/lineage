# Magmaborn

Born in the basalt deltas, half rock and half fire.

| Field | Value |
|---|---|
| Stable ID | `magmaborn` |
| Homeland | Basalt Deltas |
| Kit | Magma Core |
| Behavior | `magmaborn` |
| Arcana affinities | ember_trail, smelting_touch, excavation |

## Passive

Fire and lava can't hurt you. Strength I in the Nether. Your magma core hits like a rock.

## Weakness

Water slows you and steals your air.

## Abilities

### Eruption (`eruption`)

A magma geyser bursts under the spot you look at, burning and launching everything there.

- Cooldown: 12 seconds
- Default bind: `F`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Eruption** (`eruption_tempo`): Eruption cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **White Heat** (`er_heat`): Eruption deals 1.5 more damage per rank. Rank 2, cost 1 point(s) per rank; requires eruption_tempo.
- **Wide Vent** (`er_wide`): Eruption radius +0.5 per rank. Rank 2, cost 1 point(s) per rank; requires eruption_tempo.
- **Supervolcano** (`er_cap`): Burns last 3s longer and Eruption cooldown drops 3s. Rank 1, cost 1 point(s) per rank; requires er_heat, er_wide.

### Magma Shell (`magma_shell`)

Harden into magma: absorption and Resistance I, and anything that hits you catches fire.

- Cooldown: 22 seconds
- Default bind: `SHIFT_RMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Magma Shell** (`magma_shell_tempo`): Magma Shell cooldown -2s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Thick Crust** (`ms_long`): Magma Shell lasts 2s longer per rank. Rank 2, cost 1 point(s) per rank; requires magma_shell_tempo.
- **Hard Shell** (`ms_hard`): Magma Shell gives 1 more heart of absorption per rank. Rank 2, cost 1 point(s) per rank; requires magma_shell_tempo.
- **Living Volcano** (`ms_cap`): Attackers burn 3s longer and Magma Shell cooldown drops 5s. Rank 1, cost 1 point(s) per rank; requires ms_long, ms_hard.
- **Quickstep** (`magma_shell_quickstep`): Casting Magma Shell grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires ms_long.
- **Resonant Ward** (`magma_shell_ward`): Casting Magma Shell grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires ms_hard.

### Bounce (`bounce`)

Leap like a magma cube. Landing slams the ground, hurting and burning mobs around you. No fall damage.

- Cooldown: 8 seconds
- Default bind: `SHIFT_LMB`
- Unlock node: `available by default`

**Ability upgrades**

- **Quick Bounce** (`bounce_tempo`): Bounce cooldown -1s per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Hard Landing** (`bo_slam`): The slam deals 1.5 more damage per rank. Rank 2, cost 1 point(s) per rank; requires bounce_tempo.
- **Shockwave** (`bo_wide`): The slam reaches 1 block further per rank. Rank 2, cost 1 point(s) per rank; requires bounce_tempo.
- **Big Cube** (`bo_cap`): Bounce goes higher and its cooldown drops 2s. Rank 1, cost 1 point(s) per rank; requires bo_slam, bo_wide.
- **Quickstep** (`bounce_quickstep`): Casting Bounce grants Speed for 4s (higher rank increases the effect). Rank 2, cost 2 point(s) per rank; requires bo_slam.
- **Resonant Ward** (`bounce_ward`): Casting Bounce grants 1 heart of absorption per rank for 8s. Rank 2, cost 2 point(s) per rank; requires bo_wide.

## Main skill tree

- **Molten Fist** (`molten_fist`): +5% damage with your lineage item per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Cinder** (`cinder`): +0.5 attack damage per rank with your lineage item. Rank 2, cost 1 point(s) per rank; requires molten_fist.
- **Scorch** (`scorch`): Hits have a 8% chance per rank to set the target on fire for 2s. Rank 3, cost 1 point(s) per rank; requires molten_fist.
- **Obsidian Core** (`obsidian_core`): Hits heal you for 6% of the damage. Rank 1, cost 1 point(s) per rank; requires scorch.
- **Lava Burst** (`lava_burst`): +6% damage per rank against monsters. Rank 3, cost 1 point(s) per rank; requires obsidian_core.
- **Ash Feast** (`ash_feast`): Kills heal 1 heart per rank. Rank 2, cost 1 point(s) per rank; requires obsidian_core.
- **Volcano** (`volcano`): +20% damage in the Basalt Deltas. Rank 1, cost 1 point(s) per rank; requires lava_burst.
- **Basalt Skin** (`basalt_skin`): +1 armor per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Magma Blood** (`magma_blood`): +1 max health per rank. Rank 2, cost 1 point(s) per rank; requires basalt_skin.
- **Cooled Crust** (`cooled_crust`): Take 8% less projectile damage per rank. Rank 3, cost 1 point(s) per rank; requires basalt_skin.
- **Pumice** (`pumice`): Resistance I while below 40% health. Rank 1, cost 1 point(s) per rank; requires cooled_crust.
- **Heavy Rock** (`heavy_rock`): +10% knockback resistance per rank. Rank 3, cost 1 point(s) per rank; requires pumice.
- **Geode** (`geode`): +5% lineage XP per rank. Rank 2, cost 1 point(s) per rank; requires pumice.
- **Mantle** (`mantle`): +6 max health. Rank 1, cost 1 point(s) per rank; requires heavy_rock.
- **Lava Surf** (`lava_surf`): +3% movement speed per rank. Rank 3, cost 1 point(s) per rank; requires none.
- **Soft Magma** (`soft_magma`): Take 15% less fall damage per rank. Rank 2, cost 1 point(s) per rank; requires lava_surf.
- **Delta Step** (`delta_step`): +0.25 step height per rank. Rank 3, cost 1 point(s) per rank; requires lava_surf.
- **Nether Born** (`nether_born`): Speed I in the Basalt Deltas. Rank 1, cost 1 point(s) per rank; requires delta_step.
- **Eruption Cycle** (`eruption_cycle`): All cooldowns -4% per rank. Rank 3, cost 1 point(s) per rank; requires nether_born.
- **Ruby Luck** (`ruby_luck`): +1 luck per rank. Rank 2, cost 1 point(s) per rank; requires nether_born.
- **Caldera** (`caldera`): All cooldowns -10% and Regeneration in the Basalt Deltas. Rank 1, cost 1 point(s) per rank; requires eruption_cycle.
- **Apex Mastery** (`late_mastery`): +5% damage with your lineage item per rank. Rank 1, cost 2 point(s) per rank; requires cinder.
- **Unyielding** (`unyielding`): Take 5% less damage from all sources. Rank 1, cost 2 point(s) per rank; requires soft_magma.

## Notes

Class and node IDs are persistent identifiers. Do not rename them after release. The in-game content files under `plugins/Lineage/classes/` are editable by server owners; the bundled defaults are under `src/main/resources/defaults/classes/`.

[Back to all lineages](../CLASSES.md)
