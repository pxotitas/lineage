# Ficha: Necromancer (`necromancer`)

## Identidade
- **Fantasia:** guardiã de túmulos do vale das almas que não deixa os mortos descansarem. Junta almas e levanta esqueletos.
- **Papel:** invocadora e dano em área
- **Homeland:** Vale das Almas.
- **Origem:** Lineage 1 (Raise Dead, Bone Spear, Corpse Explosion).
- **Não confundir com:** Máscara de Pedra (vampiro que drena sangue e transforma em zumbi). A Necromancer não drena sangue nem faz zumbis: ela junta **Almas**, levanta **esqueletos** e explode os próprios servos.

## Orçamento
| Dano | CC | Mobilidade | Sustain | Utilidade |
|---|---|---|---|---|
| médio | médio | baixa | médio | alta |

## Mecânica: Almas
Quando algo morre a até 12 blocos de você, você ganha 1 **Alma** (máximo 5). Erguer Mortos gasta as Almas pra levantar esqueletos a mais.

## Moveset
| Slot | Habilidade | CD | Efeito | Telegraph | Contrajogo |
|---|---|---|---|---|---|
| 1 | Foice das Almas | 5s | Golpe largo de foice (4 blocos, 120°): dano e você cura 25% do dano causado | Rastro azul da foice | Sair do arco |
| 2 | Lança de Osso | 12s | Uma lança de osso que atravessa todo mundo na linha (20 blocos): dano e SLOW 1,5s | Ossos se juntando na mão por 0,3s | Desviar |
| 3 | Explosão de Cadáver | 18s | Explode um dos seus servos (o mais perto de onde você mira): dano em raio 4 e Weakness 4s. Sem servo, explode em volta de você com metade do dano | Servo inchando e brilhando por 0,5s | Se afastar dos servos dela |
| Utilitária | Erguer Mortos | 30s | Levanta 2 esqueletos arqueiros por 20s, mais 1 por Alma gasta (até +3) | Mãos de osso saindo do chão | Matar os esqueletos |
| Ultimate | Vale das Almas | 100s | Área de fogo azul no lugar mirado (raio 7) por 8s: inimigos dentro levam dano por segundo e não curam (ANTI_HEAL). Quem morrer dentro volta como esqueleto wither seu por 15s | Fogo azul subindo por 1s | Sair da área |

> Recargas exatas, em segundos. O build compara com o spec.

## Passiva
**Guardiã dos Túmulos:** mortos-vivos não atacam você até você bater neles. A foice (enxada) bate forte. Você junta Almas.

## Fraqueza
Poções de cura e Regeneração curam 50% menos.

## Árvore
- **Ceifa:** Foice das Almas, Lança de Osso, dano da foice.
- **Ossos:** Erguer Mortos, Explosão de Cadáver, servos.
- **Almas:** Almas, ultimate, vida.
- **Keystones:** "Ceifadora" (cada inimigo atingido pela Foice das Almas dá 1 Alma), "Ossuário" (a Lança de Osso estoura em 3 estilhaços quando para) e "Senhora dos Mortos" (os servos são esqueletos wither e duram o dobro).

## Modelos e VFX
| Peça | Tipo | Origem |
|---|---|---|
| Foice | item vanilla (enxada) | vanilla |
| Lança de Osso | display de item (osso) | vanilla |
| Servos | esqueleto e esqueleto wither vanilla (invocação) | vanilla |
| Almas e vale | partículas SOUL, SOUL_FIRE_FLAME, SCULK_SOUL | vanilla |
