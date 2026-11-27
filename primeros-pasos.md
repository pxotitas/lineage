# Primeros pasos

## Requisitos

- Paper 26.3
- Java 25
- [Arcana](https://github.com/pxotitas/arcana) 1.0.0 o más reciente

## Instalación

1. Pon `arcana-1.0.0.jar` y `lineage-1.0.0.jar` en la carpeta `plugins` del servidor.
2. Reinicia el servidor.
3. Unos segundos después de arrancar, Lineage empieza a buscar la tierra natal de cada linaje, de uno en uno. La consola registra cada una, por ejemplo `[Lineage] Homeland for Samurai set at -1982, 101, 610.` Esto solo pasa una vez por mundo; los lugares se guardan en `plugins/Lineage/homelands.yml`.

## Configuración

`plugins/Lineage/config.yml`:

```yaml
# Optional head textures for the class icons in /class.
icons: {}

# How far from world spawn to look for each homeland, in blocks.
search-radius: 6400
```

Para usar una cabeza personalizada como icono de un linaje, añade el id de la textura de una URL `textures.minecraft.net/texture/<id>`:

```yaml
icons:
  samurai: 7f3c2a...
```

## Compilación

Lineage se compila junto con Arcana en un composite build de Gradle, así que clona los dos uno al lado del otro:

```
git clone https://github.com/pxotitas/arcana
git clone https://github.com/pxotitas/lineage
cd lineage
./gradlew build
```

El jar queda en `build/libs`.
