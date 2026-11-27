# Comandos e permissões

| Comando | Permissão | O que faz |
|---|---|---|
| `/class` (atalho `/lineage`) | nenhuma | Abre a escolha de linhagem, ou seu perfil se você já tiver uma |
| `/skills` | nenhuma | Abre sua árvore de skills |
| `/lineageadmin set <jogador> <linhagem>` | `lineage.admin` | Muda a linhagem de um jogador. O progresso é zerado e ele vai pra nova terra natal |
| `/lineageadmin reset <jogador>` | `lineage.admin` | Tira a linhagem de um jogador e abre a escolha pra ele |
| `/lineageadmin xp <jogador> <quantidade>` | `lineage.admin` | Dá XP de linhagem |
| `/lineageadmin relocate <linhagem>` | `lineage.admin` | Procura de novo a terra natal daquela linhagem |

Os operadores têm `lineage.admin` por padrão.

Ids das linhagens pros comandos: `samurai`, `nomad`, `frostborn`, `druid`, `mariner`, `bog_witch`, `deepdelver`, `sculk_warden`, `infernal_smith`, `ranger`, `beastmaster`, `jungle_shaman`, `sporeling`, `gunslinger`, `pale_watcher`.

## O menu de perfil

O `/class` com uma linhagem mostra seu nível e XP, os detalhes da sua linhagem, sua habilidade, seus três encantamentos de afinidade e um botão pra abrir a árvore de skills.
