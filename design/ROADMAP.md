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

## F10: classes que não são de JoJo

### Contexto
O Lineage 1 tinha 24 classes que não são de JoJo, e elas ficaram de fora do 2.0. Todas voltam refeitas no padrão do 2.0. A identidade de cada uma (bioma, arma, passiva, fraqueza, habilidades marcantes) vem do Lineage 1, na branch `lineage-1`.

### Objetivo
Cada classe com 3 primárias, utilitária, ultimate e passiva, árvore de 35–45 nós com keystones, status compartilhados, telegraphs, VFX e os três idiomas. Os ids continuam os mesmos do Lineage 1.

### Lotes
| Lote | Tema | Classes | Estado |
|---|---|---|---|
| A | Lâmina e pólvora | Samurai, Ranger, Gunslinger, Beastmaster | ✅ pronto |
| B | Natureza | Druid, Apiarist, Jungle Shaman, Sporeling | ✅ pronto |
| C | Frio, água e tempestade | Frostborn, Iceologer, Mariner, Stormcaller | ✅ pronto |
| D | Nether | Infernal Smith, Magmaborn, Warped Seer, Necromancer | ✅ pronto |
| E | Escuro e cavernas | Deepdelver, Sculk Warden, Pale Guardian, Arachno | ✅ pronto |
| F | Místicos | Bog Witch, Nomad, Bard, Herobrine | ✅ pronto |

### Passos por lote
1. Fichas em `design/classes/<id>.md`, que a Chloe aprova antes do código.
2. Spec em `tools/content/specs/<id>.py`: números, árvore e textos nos três idiomas.
3. Código em `classes/<id>/`, um arquivo por habilidade, e entrada no `Roster`.
4. Build, testes, commit + push por classe.

### Restrições
- Classes parecidas com as de JoJo ficam diferentes de propósito: Gunslinger × Ringo, Stormcaller × Weather Report, Necromancer × Stone Mask, os blinks de Warped Seer × Herobrine × The Hand.
- Herobrine continua secreto (`requiresUnlock`).
- Nada que quebre ou coloque blocos no mundo (anti-grief), como no resto do 2.0.

## Bosses do segundo lote (✅ prontos)
- **Ringo Roadagain** (Mandom): duelo de revólver e volta no tempo; dropa parte do Cadáver do Santo.
- **Diego Brando**: predador de selva, raptores e forma de dinossauro; dropa parte do Cadáver do Santo.
- **Pannacotta Fugo** (Purple Haze): nuvens e cargas de vírus; dropa a Flecha do Stand (Requiem).
- **Weather Report**: só com chuva ou tempestade; dropa a Estrela de Rebirth.
- Avdol, Anasui, Jolyne e Okuyasu ficaram de fora.

**Estrela de Rebirth:** trocar de linhagem passa a gastar 1 estrela (de ou pra Training é grátis, e o progresso de cada classe continua salvo). `/lineage debug star` dá uma pra teste.

## Sistemas
- **Status:** STUN, ROOT, GRAB, TIME_STOP, SLOW (magnitude), SILENCE, ANTI_HEAL, HEAVY (sem pular, puxado pro chão), SNAIL (sem pular, sem atacar). Retornos decrescentes pra jogadores, tenacidade reduz.
- **XP de caça:** classes predadoras ganham XP matando jogador (só quem deu >50% do dano recente em 30s, cooldown de 30 min por vítima). Passiva em Scary Monsters, The World, Diego AU, Stone Mask, Killer Queen; nó da árvore em King Crimson e Purple Haze.
- **Invocações** não dão XP. **Aliados** = mesmo time do scoreboard.
- **Desbloqueios** salvos no jogador: `love_train`, `made_in_heaven`, `giorno_requiem`, `corpse_chosen`.
- **Cadáver Santo:** 9 partes únicas no servidor, achadas em arqueologia e baús; bônus por parte e bônus do corpo completo; o D4C com o corpo completo ganha o Love Train.
