# Class content JSON reference

Comentários `//` e `/* */` são permitidos em qualquer arquivo.

## class.json

```jsonc
{
  "id": "gunslinger",            // nunca mude depois de lançar: o jogador é salvo por ele
  "name": "Gunslinger",
  "icon": "TNT",                  // material do ícone no /class (dá pra trocar por cabeça no config.yml)
  "behavior": "gunslinger",       // classe Java, ou "custom" pra classe só de JSON
  "order": 140,                   // posição no menu de escolha
  "enabled": true,                // false esconde a classe sem apagar
  "kit": {"material": "CROSSBOW", "name": "Six-Shooter"},   // ou null pra classe sem item
  "kitless": false,               // true: as habilidades também saem com a mão principal vazia
  "description": ["Uma linha.", "Outra linha."],
  "homeland": {"type": "surface", "label": "Badlands", "biomes": ["badlands", "eroded_badlands"]},
  //   type: surface | cave | nether | end. cave e nether aceitam "y" (altura da busca).
  "affinities": ["ricochet", "boomerang", "phase_step"],    // ids do Arcana
  "passive": "Texto da passiva.",
  "weakness": "Texto da fraqueza.",
  "abilities": ["dynamite", "fan_the_hammer", "lasso"],     // ordem = principal, segunda, terceira
  "params": {"bolt_bonus": 0.15},  // números que o Java lê com param()
  "effects": [],                   // passivas prontas, sempre ativas (rank 1)
  "evolves_into": null,            // classe de prestígio (ex.: "made_in_heaven")
  "evolves_from": null             // essa classe é um prestígio de outra e não aparece na escolha
}
```

## tree.json

```jsonc
{
  "nodes": [
    {
      "id": "deadeye",              // único dentro da classe (inclui os nós das habilidades)
      "name": "Deadeye",
      "description": "+5% bolt damage per rank.",
      "max": 3,                     // ranks
      "cost": 1,                    // pontos por rank (padrão 1)
      "pos": [0, 1],                // [linha 0-4, coluna 0-8] no menu
      "requires": ["outro_no"],     // precisa de pelo menos 1 rank em cada
      "level": 1,                   // nível mínimo da linhagem
      "unlocks": null,              // id de habilidade que esse nó destrava (aparece como estrela)
      "effects": [{"param": "gunslinger.bolt_bonus", "per_rank": 0.05}]
    }
  ]
}
```

## abilities/&lt;id&gt;.json

```jsonc
{
  "id": "dynamite",
  "name": "Dynamite",
  "description": "Throw a stick of dynamite...",
  "cooldown": 15,                  // segundos
  "bind": "F",                     // F | SHIFT_F | SHIFT_LMB | SHIFT_RMB | DOUBLE_SNEAK | NONE
  "empty_hand_bind": "SHIFT_F",    // só pra SHIFT_RMB: o que usar quando as mãos estão vazias
  "unlock": null,                  // id do nó da árvore que destrava (null = desde o começo)
  "kitless": null,                 // sobrescreve o "kitless" da classe só pra essa habilidade
  "params": {"power": 2.0},        // vira o param "dynamite.power"
  "tree": [ /* nós, igual ao tree.json */ ],
  "script": null                   // lista de ações, pra habilidade sem Java
}
```

## Efeitos prontos

Todos aceitam `"per_rank"` (o valor por rank) e `"when"` (condição). Nos que são só um número, `{"damage": 0.05}` já é o valor por rank.

| Efeito | Exemplo | O que faz |
|---|---|---|
| `attribute` | `{"attribute": "max_health", "per_rank": 1}` | Soma no atributo. `"op": "multiply"` multiplica (0.05 = +5%) |
| `param` | `{"param": "dynamite.power", "per_rank": 0.5}` | Soma num param que o Java ou o script lê |
| `potion` | `{"potion": "speed", "when": "homeland"}` | Efeito contínuo. Amplificador = rank − 1, ou `"amplifier"` |
| `damage` | `{"damage": 0.05, "vs": "undead", "with": "kit"}` | +5% de dano por rank |
| `resist` | `{"resist": "fire", "per_rank": 0.1}` | −10% de dano daquele tipo por rank (teto 80%) |
| `on_hit` | `{"on_hit": "slowness", "seconds": 2, "chance": 0.1, "per_rank": 0.05}` | Chance de aplicar no alvo. Também `fire`, `freeze`, `launch` |
| `lifesteal` | `{"lifesteal": 0.03}` | Cura 3% do dano causado por rank |
| `on_kill` | `{"on_kill": "heal", "amount": 2}` | Ao matar: `heal`, `absorption`, `food` ou um efeito de poção |
| `on_cast` | `{"on_cast": "speed", "ability": "dynamite", "seconds": 4}` | Ao lançar a habilidade: efeito de poção, `heal`, `absorption` ou `cleanse` em ti. Sem `ability`, vale pra todas |
| `xp` | `{"xp": 0.05}` | +5% de XP de linhagem |
| `cooldown` | `{"cooldown": -0.03}` | −3% em todos os cooldowns |

- **`vs`** (contra quem): `any`, `monster`, `undead`, `arthropod`, `aquatic`, `illager`, `animal`, `boss`, `player`, `burning`, ou o id de um mob (`creeper`). Vários com `|`: `"undead|arthropod"`.
- **`with`** (com o quê): `any`, `melee`, `projectile`, `kit`, `empty_hand`.
- **`resist`** aceita: `any`, `fire`, `fall`, `projectile`, `explosion`, `freeze`, `drowning`, `lightning`, `magic`, `melee`, `poison`, ou o id de um tipo de dano.
- **`when`** aceita: `always`, `day`, `night`, `rain`, `sun`, `homeland`, `water`, `underground`, `nether`, `end`, `sneaking`, `sprinting`, `airborne`, `riding`, `burning`, `low_health`, `full_health`, `holding_kit`, `empty_hand`. Junta com `&` e nega com `!`: `"night&!water"`.

## Ações de script

Todas aceitam números como `"$nome"`, que lê o param `nome` da habilidade (base + mini árvore). Toda ação aceita `"requires": "<nó>"`.

**Alvos** (`"target"`):
- `self`
- `aimed` (usa `"range"`, padrão 16)
- `area` (em volta de ti, `"radius"`)
- `aimed_area` (em volta de onde tu mira)

Com `area`, jogadores só entram com `"players": true`, e teus pets nunca entram. `"player_only": true` filtra para jogadores aliados/alvos do tipo Player. `"vs"` filtra igual nos efeitos. Com `"optional": true`, a ação segue em frente mesmo sem alvo.

| Ação | Campos |
|---|---|
| `damage` | `amount`, alvo |
| `potion` | `effect`, `seconds`, `amplifier`, alvo |
| `heal` | `amount`, alvo |
| `cleanse` | alvo (tira efeitos ruins, fogo e congelamento) |
| `shield` | `amount`, `seconds` (absorção em ti) |
| `fire` / `freeze` | `seconds`, alvo |
| `dash` | `power`, `up`, `flat` |
| `launch` | `power`, `up`, alvo (empurra pra longe de ti) |
| `pull` | `power`, alvo (puxa pra ti) |
| `teleport` | `range` (até o bloco que tu mira) |
| `lightning` | `amount`, alvo (raio visual + dano) |
| `projectile` | `entity` (`snowball`, `small_fireball`, `wind_charge`, `arrow`...), `speed`, `count` (1–12) |
| `summon` | `entity`, `count`, `seconds` (domados se der) |
| `temporary_wall` | `width`, `height`, `distance`, `seconds` (parede temporária de gelo; só substitui espaços passáveis e restaura o bloco original se ninguém o alterou) |
| `temporary_web` | `range`, `radius`, `seconds` (teia temporária no alvo; restaura os blocos originais) |
| `ore_sense` | `radius`, `limit`, `seconds` (revela minérios só na tela do jogador, sem mudar o mundo) |
| `decoy` | `count`, `seconds` (aldeões-isca invulneráveis que atraem mobs; não são clones visuais) |
| `recall_mount` | `count`, `heal` (chama cavalos domesticados carregados em qualquer mundo e cura cada um) |
| `road_roller` | `range`, `radius`, `damage`, `power`, `players` (modelo 3D em ItemDisplay com dois rolos de 12 facetas rotativas, cabine e chassi; dano e repulsão calculados no impacto, sem alterar blocos do mundo) |
| `particles` | `particle`, `count`, `spread`, `speed`, alvo |
| `sound` | `sound` (`entity.blaze.shoot`), `volume`, `pitch` |

Exemplo, uma habilidade completa só em JSON:

```jsonc
{
  "id": "tidal_wave",
  "name": "Tidal Wave",
  "description": "Push everything around you away and slow it.",
  "cooldown": 14,
  "bind": "SHIFT_LMB",
  "unlock": "tidal_wave_node",
  "params": {"power": 1.2, "radius": 5},
  "tree": [
    {"id": "tw_reach", "name": "Wider Wave", "max": 3, "pos": [1, 2],
     "description": "+1 block radius per rank.", "effects": [{"param": "tidal_wave.radius", "per_rank": 1}]},
    {"id": "tw_drown", "name": "Undertow", "max": 1, "pos": [3, 2], "requires": ["tw_reach"],
     "description": "Also slows them for 3s."}
  ],
  "script": [
    {"do": "launch", "target": "area", "radius": "$radius", "power": "$power", "up": 0.4},
    {"do": "potion", "target": "area", "radius": "$radius", "effect": "slowness", "seconds": 3, "requires": "tw_drown"},
    {"do": "particles", "target": "self", "particle": "splash", "count": 80, "spread": 2},
    {"do": "sound", "sound": "entity.player.splash.high_speed"}
  ]
}
```


## Maintenance rule

The parser and registries in `src/main/java/lineage/px/content/`, `effect/` and `script/` are authoritative. When a schema value changes, update this reference and validate the default JSON files before release. Do not assume an unregistered material, particle, entity, damage type or condition is accepted.
