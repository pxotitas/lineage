# Ficha: Scary Monsters (Diego) (`dinosaur`)

## Identidade
- **Fantasia:** Garras que infectam, um bando de raptors e uma forma primitiva. Um predador.

## Moveset
| Habilidade | Id |
|---|---|
| Garra | `claw` |
| Bote | `pounce` |
| Bando de Raptors | `raptor_pack` |
| Sentido de Dinossauro | `dino_sense` |
| Forma Primitiva | `primal_form` |

## Árvore
- **Garras**
- **Bando**
- **Primitivo**
- **Keystones:** Garras Dilacerantes, Evento de Extinção, Tirano

## Nós com comportamento
- `pack_count`: O Bando de Raptors chama um raptor a mais.
- `rending`: A Garra bate bem mais forte e sangra mais.
- `extinction`: O Bando de Raptors chama dois raptors a mais e a infecção levanta mais de uma vez.
- `tyrant`: A Forma Primitiva dura bem mais, bate mais forte e te deixa maior.

## Números
Todos em `lineage/src/main/resources/classes/dinosaur.yml` (gerado de `tools/content/specs/dinosaur.py`).
