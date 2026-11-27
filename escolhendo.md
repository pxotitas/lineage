# Escolhendo uma linhagem

Jogadores novos veem o menu de linhagens uns segundos depois de entrar. Ele também abre com `/class`.

- Passe o mouse numa linhagem pra ver a terra natal, a habilidade, a passiva, a fraqueza e os encantamentos de afinidade.
- Clique numa e confirme. **A escolha é permanente.** Só um admin pode mudar, com `/lineageadmin set` ou `/lineageadmin reset`.

## Terras natais

Toda linhagem tem um bioma de origem. Quando você escolhe uma linhagem, é levado pra lá, com o seu item de linhagem e, em algumas linhagens, um companheiro.

- As terras natais são encontradas uma vez por mundo, perto do spawn, e são as mesmas pra todo mundo da linhagem.
- As de superfície te colocam em terra firme naquele bioma. As de caverna (Dripstone Caves, Deep Dark) te colocam em chão firme num espaço aberto, longe de sculk shriekers. A terra natal do Infernal Smith fica no Nether.
- Se um bioma não for achado dentro do `search-radius`, a linhagem usa o spawn do mundo e o console avisa. `/lineageadmin relocate <linhagem>` procura de novo.

## Respawn

Se você morrer sem cama nem âncora de renascimento, renasce na sua terra natal. Camas e âncoras continuam valendo quando você tem uma.

## Seu item de linhagem

Cada linhagem tem um item (uma katana, um arco, uma varinha...) que:

- fica com você quando você morre
- não quebra
- melhora sozinho conforme você sobe de nível
- usa sua habilidade quando você aperta a tecla de trocar de mão segurando ele

Se perder o item, abra o `/class` e use "Get your lineage item back".
