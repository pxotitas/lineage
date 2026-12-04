# Ficha: Made in Heaven (Pucci) (`made_in_heaven`)

## Identidade
- **Fantasia:** O C-Moon completo. O próprio tempo acelera pra você.
- **Homeland:** Picos Pedregosos.
- **Desbloqueio:** `made_in_heaven`, ganho no C-Moon (nível 40, acima de y 200, ao ar livre, noite de lua nova).

## Moveset
| Habilidade | Id |
|---|---|
| Rajada de Imagens | `afterimage_rush` |
| Passo do Céu | `heavens_step` |
| Facas Aceleradas | `accelerated_knives` |
| Velocidade Própria | `own_speed` |
| Aceleração | `accelerate` |

## Passiva
Velocidade I sempre e mais dano de mão vazia. Mantém as passivas do C-Moon (metade do dano de queda).

## Fraqueza
Mantém a do C-Moon: explosões causam 30% a mais.

## Aceleração
Acelera só o céu de quem usa (tempo do próprio jogador, nunca o do mundo) e as recargas dele andam mais rápido. Todo mundo em volta fica com SLOW.

## Árvore
- **Velocidade**
- **Céu**
- **Tempo**
- **Keystones:** Intocável, Escada pro Céu, Universo Novo

## Nós com comportamento
- `untouchable`: A Rajada de Imagens te deixa intocável enquanto dura, mas demora mais pra recarregar.
- `stairway`: Cada Passo do Céu te dá corações de absorção.
- `new_universe`: Quando a Aceleração acaba, o universo recomeça: as outras recargas zeram e você cura tudo. Demora mais pra recarregar.

## Números
Todos em `lineage/src/main/resources/classes/made_in_heaven.yml` (gerado de `tools/content/specs/made_in_heaven.py`).
