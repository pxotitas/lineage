# Estilo visual

## Regra
"Minecraft primeiro". Cada efeito ou modelo usa uma mistura de:
1. **Vanilla como peça:** blocos e itens do jogo em Block/Item Displays montados em rigs (`RigSpec`), partículas vanilla, `item_model` de itens existentes.
2. **Pixel-art nosso:** modelos BetterModel gerados pelas ferramentas em `tools/models`, com texturas no estilo vanilla (paleta curta, sombra em 2–3 tons, contorno opcional).

Nunca copiar texturas ou modelos da Mojang pro repositório. Usar um item vanilla pelo id (`minecraft:heart_of_the_sea`) é ok; copiar o PNG não.

## Exemplos já decididos
- Steel Ball: núcleo pesado verde (modelo nosso). A Golden Rotation usa a versão dourada.
- Unhas do Johnny: azuis (modelo nosso), versão dourada no Golden Rotation.
- Máscara de Pedra: rig na cabeça com andesito polido, frestas pretas e espinhos de osso, escondida pro próprio jogador.
- Rosto do Epitaph: rig pequeno rosa na testa do Doppio enquanto o Epitaph está ativo.
- Partes do Cadáver Santo: PAPER com `item_model` vanilla (osso, olho de ender, coração do mar, corrente, concha de náutilo, pé de coelho, couro de coelho, crânio de esqueleto), brilho e raridade épica.

## Stands
- Importados do SVM JoJo (MIT): Stone Free, C-Moon, Made in Heaven, Weather Report e os dos lotes anteriores.
- Gerados com `humanoid.py`: Echoes, Magician's Red, Purple Haze, Soft & Wet, The Hand, Gold Experience e Gold Experience Requiem, Crazy Diamond, D4C.
- Animações em comum: `idle`, `summon`, `punch`, `barrage`, `time_stop`.

## Ferramentas (`tools/models`)
- `bbmodel.py`: escreve o .bbmodel (formato free) com ossos, cubos, atlas pintado embutido e animações.
- `paint.py`: pintura estilo vanilla (luz por face, contorno, ruído) e decalques (`eyes`, `grid`, `stamp` com HEART/STAR/SKULL…).
- `humanoid.py`: corpo de Stand (humanoide ou centauro) e as animações em comum.
- `stands.py` / `props.py`: um modelo por função. `build.py` regenera tudo em `resources/models`.
- `import_svm.py`: importa um .bbmodel do SVM, renomeia ossos/animações pro nosso padrão e completa as animações que faltam. Os nomes importados vão pra `imported.txt` e o `build.py` deixa de sobrescrever.
- `preview.py`: folha PNG com frente e lado de cada modelo, pra conferir sem abrir o Blockbench.
