# Ficha: C-Moon (Pucci) (`c_moon`)

## Identidade
- **Fantasia:** Vira a gravidade do avesso. Domine-o numa noite de lua nova e ele evolui pro Made in Heaven.
- **Homeland:** Picos Pedregosos.
- **Evolução:** nível 40 + estar acima de y 200, ao ar livre, numa noite de lua nova → desbloqueia `made_in_heaven`.

## Moveset
| Habilidade | Id |
|---|---|
| Inversão | `gravity_inversion` |
| Campo Gravitacional | `gravity_field` |
| Andar nas Paredes | `wall_walk` |
| Repulsão | `repulsion` |
| Centro de Gravidade | `center_of_gravity` |

## Passiva
Metade do dano de queda e mais dano de mão vazia.

## Fraqueza
Explosões causam 30% a mais.

## Árvore
- **Inversão**
- **Gravidade**
- **Lua**
- **Keystones:** De Cabeça Pra Baixo, Horizonte de Eventos, Lua Nova

## Nós com comportamento
- `upside_down`: A Inversão joga o alvo pro alto duas vezes antes de ele cair, mas demora mais pra recarregar.
- `event_horizon`: O Campo Gravitacional machuca tudo que estiver dentro e devolve projéteis pra quem atirou.
- `new_moon`: Andar nas Paredes dura mais e você não toma dano de queda enquanto ele estiver ativo.

## Números
Todos em `lineage/src/main/resources/classes/c_moon.yml` (gerado de `tools/content/specs/c_moon.py`).
