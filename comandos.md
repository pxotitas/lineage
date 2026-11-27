# Comandos y permisos

| Comando | Permiso | Qué hace |
|---|---|---|
| `/class` (alias `/lineage`) | ninguno | Abre la selección de linaje, o tu perfil si ya tienes uno |
| `/skills` | ninguno | Abre tu árbol de habilidades |
| `/lineageadmin set <jugador> <linaje>` | `lineage.admin` | Cambia el linaje de un jugador. Su progreso se reinicia y va a la nueva tierra natal |
| `/lineageadmin reset <jugador>` | `lineage.admin` | Quita el linaje a un jugador y le abre la selección |
| `/lineageadmin xp <jugador> <cantidad>` | `lineage.admin` | Da XP de linaje |
| `/lineageadmin relocate <linaje>` | `lineage.admin` | Vuelve a buscar la tierra natal de ese linaje |

Los operadores tienen `lineage.admin` por defecto.

Ids de los linajes para los comandos: `samurai`, `nomad`, `frostborn`, `druid`, `mariner`, `bog_witch`, `deepdelver`, `sculk_warden`, `infernal_smith`, `ranger`, `beastmaster`, `jungle_shaman`, `sporeling`, `gunslinger`, `pale_watcher`.

## El menú de perfil

`/class` con un linaje muestra tu nivel y XP, los detalles de tu linaje, tu habilidad, tus tres encantamientos de afinidad y un botón para abrir el árbol de habilidades.
