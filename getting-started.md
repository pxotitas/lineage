# Getting started

## Requirements

- Paper 26.3
- Java 25
- [Arcana](https://github.com/pxotitas/arcana) 1.0.0 or newer

## Installing

1. Put `arcana-1.0.0.jar` and `lineage-1.0.0.jar` in the server's `plugins` folder.
2. Restart the server.
3. Lineage starts looking for every homeland a few seconds after boot, one lineage at a time. The console logs each one, for example `[Lineage] Homeland for Samurai set at -1982, 101, 610.` This only happens once per world; the spots are saved in `plugins/Lineage/homelands.yml`.

## Config

`plugins/Lineage/config.yml`:

```yaml
# Optional head textures for the class icons in /class.
icons: {}

# How far from world spawn to look for each homeland, in blocks.
search-radius: 6400
```

To use a custom head as a lineage icon, add the texture id from a `textures.minecraft.net/texture/<id>` URL:

```yaml
icons:
  samurai: 7f3c2a...
```

## Building

Lineage is built against Arcana as a Gradle composite build, so clone both side by side:

```
git clone https://github.com/pxotitas/arcana
git clone https://github.com/pxotitas/lineage
cd lineage
./gradlew build
```

The jar ends up in `build/libs`.
