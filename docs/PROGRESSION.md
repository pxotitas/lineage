# Progression and class switching

## Levels and XP

- Maximum lineage level: **60**.
- Soft cap: **30**.
- XP requirements use the established base curve through level 30, then add a quadratic increase for levels above the soft cap.
- Levels 1–30 grant one skill point per level-up. Levels 31–60 grant two points per level-up.
- At level 60, the total available budget is **89 skill points**.

The level and XP belong to the active primary lineage. XP gains can be modified by lineage effects and Arcana affinity behavior.

## Skill trees

Each lineage has a main tree and may have a separate mini-tree for each ability. Nodes can have a maximum rank, point cost, position, required nodes, minimum lineage level, unlock target, parameter modifiers and ready-made effects.

The player spends points to learn ranks. The menu displays the active tree, ability trees, rank requirements, point costs and remaining points. If a node is removed from content, the progression system's point accounting must be reviewed before publishing that content update.

## Rebirth and prestige

A Rebirth Star lets a player change their primary lineage. The new lineage begins at level 1 with no ranks or custom binds for that class. The Rebirth Star is configurable and can be craftable.

Prestige lineages are configured through `evolves_into` and `evolves_from`. A lineage that evolves into another must meet the mastery requirements shown in the profile menu. Evolution starts the target lineage at level 1 and preserves the source lineage's passive prestige marker according to the existing prestige implementation.

## Herobrine progression snapshots

Herobrine is a special primary lineage unlocked by the companion Lineage Bosses plugin. Only switching to or from Herobrine is free. Each class's level, XP, ranks, binds and prestige are stored separately in `plugins/Lineage/class-progress.yml`. The player still has only one active primary lineage at a time.

HUD mode and empty-hand preference are player-wide settings and are not part of each class snapshot. See [Herobrine](HEROBRINE.md).
