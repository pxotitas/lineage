# Lineage 2: roadmap da reescrita

## Contexto
A reescrita em Kotlin (branch `rewrite`) foi perdida junto com o PC em 04/12/2026: ela nunca tinha ido pro GitHub.
Esta branch refaz tudo a partir do que ficou registrado. **Regra nova: commit + push no fim de cada parte.**

## Decisões que continuam valendo
- Paper 26.3, Java 25, Kotlin 2.4.20, Gradle 9.5.1. Módulos `:api`, `:lineage`, `:bosses`.
- BetterModel 3.8.0 pros modelos (opcional: sem ele, cai pro item/bloco vanilla).
- Licença GPL-3.0. Modelos vêm do SVM JoJo (MIT) ou são gerados pelas ferramentas em `tools/models`.
- Nomes reais dos personagens no jogo.
- Estilo visual "Minecraft primeiro": mistura de blocos/itens vanilla como displays/rigs com modelos pixel-art nossos. Nunca copiar assets da Mojang pro repo. (Detalhes em `visual-style.md`.)
- Árvores com 35–45 nós, 3 ramos, keystones, nomes nos três idiomas (pt-BR, en-US, es-ES). Gate de 3 pontos por tier.
- Pouco comentário no código, um arquivo por parte, Conventional Commits em inglês, sem Co-Authored-By.

## Fases
| Fase | Conteúdo | Estado |
|---|---|---|
| F0 | Esqueleto Gradle, loader do Kotlin, API, fichas de design | feito |
| F1 | Núcleo: habilidades, binds, status, dano, VFX/rigs, projéteis, stands, árvore/params/stats, dados, progressão, HUD, menus, idiomas, testes | compila, testes ok |
| F2 | Hamon, Magician's Red, Echoes, November Rain, Purple Haze, Ringo, Soft & Wet, Stone Free, The Hand | compila, testes ok |
| F3 | The World, Diego AU, Star Platinum, King Crimson (Epitaph na testa do Doppio), Killer Queen, Gyro, Johnny, Scary Monsters, Crazy Diamond, D4C, Stone Mask (máscara na cabeça) | compila, testes ok (faltam os modelos) |
| F4 | Cadáver Santo e Duelos | ✅ compila |
| F5 | Ferramentas de modelo (bbmodel.py, humanoid.py, import_svm.py) e stands | ✅ 18 skins dos Stands aplicadas e prévias conferidas |
| F6 | Weather Report, Catch the Rainbow, C-Moon → Made in Heaven, Giorno → Giorno Requiem | ✅ 6 classes, Flecha do Stand (receita no config.yml), 13 testes passando |
| F7 | Lineage Bosses: Kars, DIO, Kira, Diavolo, Pucci, Funny Valentine | ✅ compila, spawn natural por bioma/horário, `/lboss spawn` pra teste |
| F8 | Revisão geral | ✅ chave YAML booleana, time stop ao sair/descarregar, autosave, céu do Pucci, nomes formatados dos bosses |
| F9 | Release | ✅ v2.0.0 (pré-release), `main` = Lineage 2, Lineage 1 na branch `lineage-1` |

## Próximos bosses
Personagens que já têm modelo ou equipamento pronto, pra um próximo lote:
- **Ringo Roadagain** (Mandom): volta 6 segundos no tempo; duelo de pistola na planície.
- **Diego Brando** (Scary Monsters / The World AU): vira dinossauro e invoca raptores; usa `stand_the_world`.
- **Pannacotta Fugo** (Purple Haze): nuvem de vírus; usa `stand_purple_haze`.
- **Weather Report** (Wes) como chefe: usa `stand_weather_report`.
- Outros com Stand já modelado: Avdol (Magician's Red), Anasui/Jolyne (Stone Free), Okuyasu (The Hand).

## Sistemas
- **Status:** STUN, ROOT, GRAB, TIME_STOP, SLOW (magnitude), SILENCE, ANTI_HEAL, HEAVY (sem pular, puxado pro chão), SNAIL (sem pular, sem atacar). Retornos decrescentes pra jogadores, tenacidade reduz.
- **XP de caça:** classes predadoras ganham XP matando jogador (só quem deu >50% do dano recente em 30s, cooldown de 30 min por vítima). Passiva em Scary Monsters, The World, Diego AU, Stone Mask, Killer Queen; nó da árvore em King Crimson e Purple Haze.
- **Invocações** não dão XP. **Aliados** = mesmo time do scoreboard.
- **Desbloqueios** salvos no jogador: `love_train`, `made_in_heaven`, `giorno_requiem`, `corpse_chosen`.
- **Cadáver Santo:** 9 partes únicas no servidor, achadas em arqueologia e baús; bônus por parte e bônus do corpo completo; o D4C com o corpo completo ganha o Love Train.
