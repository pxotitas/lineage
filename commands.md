# Commands and permissions

| Command | Permission | What it does |
|---|---|---|
| `/class` (alias `/lineage`) | none | Opens the lineage picker, or your profile if you already have one |
| `/skills` | none | Opens your skill tree |
| `/lineageadmin set <player> <lineage>` | `lineage.admin` | Changes a player's lineage. Progress is reset and they're sent to the new homeland |
| `/lineageadmin reset <player>` | `lineage.admin` | Removes a player's lineage and opens the picker for them |
| `/lineageadmin xp <player> <amount>` | `lineage.admin` | Gives lineage XP |
| `/lineageadmin relocate <lineage>` | `lineage.admin` | Searches for that lineage's homeland again |

`lineage.admin` is given to operators by default.

Lineage ids for commands: `samurai`, `nomad`, `frostborn`, `druid`, `mariner`, `bog_witch`, `deepdelver`, `sculk_warden`, `infernal_smith`, `ranger`, `beastmaster`, `jungle_shaman`, `sporeling`, `gunslinger`, `pale_watcher`.

## The profile menu

`/class` with a lineage shows your level and XP, your lineage's details, your ability, your three affinity enchantments and a button to open the skill tree.
