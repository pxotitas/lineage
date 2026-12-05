# Commands and permissions

## Players: `/lineage` (alias `/lin`)

| Command | What it does |
|---|---|
| `/lineage` | Opens the main menu. |
| `/lineage select <id>` | Picks a lineage. Each lineage keeps its own level, XP and tree when you switch away and back. |
| `/lineage tree` | Opens the skill tree of your current lineage. |
| `/lineage binds` | Opens the bind menu. |
| `/lineage lang <en-US\|pt-BR\|es-ES\|auto>` | Sets your language. `auto` follows your Minecraft client language. |
| `/lineage reset` | Refunds every skill tree point. |

Made in Heaven and Gold Experience Requiem are locked until you evolve into them in game.

## Admins: `/lineage debug` (`lineage.admin`, op by default)

| Subcommand | What it does |
|---|---|
| `level <n>` | Sets your level. |
| `xp <n>` | Gives XP. |
| `class <id>` | Switches to any lineage, unlocking it if needed. |
| `unlock <id>` / `lock <id>` | Adds or removes an unlock: `love_train`, `made_in_heaven`, `giorno_requiem`, `corpse_chosen`. |
| `cooldowns` | Clears your cooldowns. |
| `points` | Shows the tree points you have left. |
| `corpse [part\|all\|reset]` | Gives you a Saint's Corpse part, all of them, or resets who owns them. |

## Bosses: `/lboss` (`lineage.bosses.admin`, op by default)

| Subcommand | What it does |
|---|---|
| `spawn <id>` | Spawns a boss next to you, for testing. |
| `list` | Lists the bosses that are alive. |
| `kill` | Removes every boss. |
