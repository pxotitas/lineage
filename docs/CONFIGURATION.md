# Configuration

The default file is `plugins/Lineage/config.yml`. Lineage copies defaults on startup while preserving the server owner's existing values.

```yaml
language:
  auto-detect-by-ip: true
  prefer-client-locale: false
  default: en-US
  geoip:
    database: GeoLite2-Country.mmdb
icons: {}
search-radius: 6400
rebirth:
  name: "<gradient:#fcd34d:#f97316>Rebirth Star</gradient>"
  material: NETHER_STAR
  craftable: true
  recipe:
    shape:
      - " D "
      - "DSD"
      - " D "
    ingredients:
      D: ANCIENT_DEBRIS
      S: NETHER_STAR
```

## Language

- `language.auto-detect-by-ip`: enable local GeoLite2 country lookup on first join.
- `language.prefer-client-locale`: when true, supported client language takes priority over IP country.
- `language.default`: fallback locale; supported values are `en-US`, `pt-BR` and `es-ES`.
- `language.geoip.database`: path to the optional `.mmdb` file. Relative paths are resolved under `plugins/Lineage/`.

A player's selected language is stored in their Persistent Data Container. Automatic detection runs only when no saved language exists. See [localization](LOCALIZATION.md).

## Icons

`icons` maps a class ID to a Minecraft texture ID for a player-head icon. If a class has no configured texture, its normal material icon is used.

```yaml
icons:
  samurai: "texture-id-from-textures.minecraft.net"
```

## Homelands

`search-radius` is the maximum search distance, in blocks, used by homeland discovery. The selected homeland is cached in the plugin data folder so it does not need to be rediscovered on every join.

## Rebirth Star

`rebirth` configures the item name (MiniMessage), material, whether it can be crafted, and its shaped recipe. If an older `config.yml` does not contain this section or its recipe shape/ingredients, Lineage restores the default recipe (four Ancient Debris around one Nether Star) and saves the completed section. Rebirth allows a player to select a different primary lineage; the new lineage starts at level 1 with a fresh skill tree. This is distinct from the special free Herobrine switching flow, which preserves each class's progression.

## GeoIP database privacy and licensing

The GeoLite2 database is not included in the plugin JAR. The server owner must obtain it under MaxMind's terms and keep it updated. The lookup is local; Lineage does not persist or log the raw IP address. If the database is absent or the address cannot be mapped, the client locale and configured default are used.
