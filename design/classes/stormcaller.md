# Ficha: Stormcaller (`stormcaller`)

## Identidade
- **Fantasia:** xamã das colinas com vento que conversa com as tempestades e guarda a eletricidade no próprio corpo.
- **Papel:** dano em rajada e suporte de velocidade
- **Homeland:** Colinas com Vento.
- **Origem:** Lineage 1 (Lightning Lance, Tailwind, Thunderclap).
- **Não confundir com:** Weather Report. O Wes muda o clima (raio do céu, rajada, ar venenoso, arco-íris). A Stormcaller **guarda carga elétrica** e solta pelo cajado: lança de raio reta, choque em volta, salto de relâmpago.

## Orçamento
| Dano | CC | Mobilidade | Sustain | Utilidade |
|---|---|---|---|---|
| alto | baixo | alta | baixo | média |

## Mecânica: Carga
Cada habilidade usada dá 1 **Carga** (máximo 3, some em 8s sem usar). O próximo golpe do cajado gasta tudo: +2 de dano por Carga e o raio pula pra 1 inimigo perto por Carga.

## Moveset
| Slot | Habilidade | CD | Efeito | Telegraph | Contrajogo |
|---|---|---|---|---|---|
| 1 | Lança Elétrica | 6s | Uma lança de raio reta sai da sua mão (16 blocos, largura 1): dano em todos que atravessar. Não cai do céu | Faísca na mão por 0,25s | Sair da linha |
| 2 | Trovão | 12s | Onda de choque em volta (raio 4): dano e empurrão. Quem está molhado ou na água fica atordoado 0,4s (STUN) | Estalos em volta por 0,3s | Sair de perto, sair da água |
| 3 | Vento de Cauda | 20s | Você e aliados num raio de 6: Speed II e Jump Boost II por 6s | Vento em volta | — |
| Utilitária | Salto de Relâmpago | 14s | Vira um raio e vai 8 blocos pra onde olha na hora (não atravessa parede): dano leve em quem estiver no caminho | Faísca nos pés | Ficar fora do caminho |
| Ultimate | Olho da Tempestade | 100s | Por 10s uma nuvem segue você: a cada 1s um raio cai num inimigo aleatório num raio de 10, com marca no chão 0,5s antes. Você ganha Speed I e Carga máxima | Nuvem escura acima por 1s | Sair da marca, se afastar dela |

> Recargas exatas, em segundos. O build compara com o spec.

## Passiva
**Para-raios:** raios quase não machucam você (−80%) e em tempestade você ganha Speed I. O cajado (vara de relâmpago) bate forte e usa as Cargas.

## Fraqueza
A água conduz: você leva 25% a mais de dano dentro da água.

## Árvore
- **Relâmpago:** Lança Elétrica, Carga, dano do cajado.
- **Trovão:** Trovão, Salto de Relâmpago, ultimate.
- **Vento:** Vento de Cauda, velocidade, vida.
- **Keystones:** "Corrente" (a Lança Elétrica pula pra 2 inimigos perto de cada um que ela acertar), "Supercarga" (Carga máxima 5 e cada Carga dá +5% de velocidade) e "Furacão" (o Vento de Cauda também empurra inimigos pra longe de você e dá Slow Falling aos aliados).

## Modelos e VFX
| Peça | Tipo | Origem |
|---|---|---|
| Lança e Salto | partículas ELECTRIC_SPARK e END_ROD em linha | vanilla |
| Raios da ultimate | raio vanilla só visual (sem fogo) + dano do plugin | vanilla |
| Vento | partículas de nuvem | vanilla |
| Cajado | item vanilla (vara de relâmpago) | vanilla |
