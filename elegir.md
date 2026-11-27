# Elegir un linaje

Los jugadores nuevos ven el menú de linajes unos segundos después de entrar. También se abre con `/class`.

- Pasa el ratón por un linaje para ver su tierra natal, su habilidad, su pasiva, su debilidad y sus encantamientos de afinidad.
- Haz clic en uno y confirma. **La elección es permanente.** Solo un admin puede cambiarla, con `/lineageadmin set` o `/lineageadmin reset`.

## Tierras natales

Cada linaje tiene un bioma de origen. Cuando eliges un linaje, te lleva allí, con tu objeto de linaje y, en algunos linajes, un compañero.

- Las tierras natales se buscan una vez por mundo, cerca del spawn, y son las mismas para todo el linaje.
- Las de superficie te dejan en tierra firme en ese bioma. Las de cueva (Dripstone Caves, Deep Dark) te dejan en suelo firme en un espacio abierto, lejos de los sculk shriekers. La tierra natal del Infernal Smith está en el Nether.
- Si un bioma no se encuentra dentro de `search-radius`, ese linaje usa el spawn del mundo y la consola avisa. `/lineageadmin relocate <linaje>` vuelve a buscar.

## Respawn

Si mueres sin cama ni nexo de reaparición, reapareces en tu tierra natal. Las camas y los nexos siguen teniendo prioridad cuando tienes uno.

## Tu objeto de linaje

Cada linaje tiene un objeto (una katana, un arco, una varita...) que:

- se queda contigo al morir
- no se rompe
- mejora solo a medida que subes de nivel
- usa tu habilidad cuando pulsas la tecla de cambiar de mano con él en la mano

Si lo pierdes, abre `/class` y usa "Get your lineage item back".
