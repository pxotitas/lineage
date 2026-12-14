# Resource pack

The boss skins ship as a resource pack in `resourcepack/`. Each boss in `bosses.yml` points at one texture through `patch: "lineage:entity/boss/<id>"`, and players only see the skin if the server sends them this pack.

## Layout

```
resourcepack/
  pack.mcmeta
  assets/lineage/textures/entity/boss/<id>.png
```

Textures are 64x64 skins named after the boss id: `kars`, `dio`, `kira`, `diavolo`, `pucci`, `valentine`, `ringo`, `diego`, `fugo`, `weather_report`. Credits are in `NOTICE.md`.

## Build the zip

`pack.mcmeta` has to sit at the root of the zip, so zip from inside the folder:

```
cd resourcepack
zip -r ../lineage-resourcepack.zip pack.mcmeta assets
sha1sum ../lineage-resourcepack.zip
```

## Publish it

Each pack version gets its own release tag (`pack-1`, `pack-2`, ...). Clients cache the pack by URL and hash, so reusing a tag can leave players on the old version.

```
gh release create pack-2 lineage-resourcepack.zip --title "Resource pack 2" --notes "Boss skins"
```

The direct link is:

```
https://github.com/pxotitas/lineage/releases/download/<tag>/lineage-resourcepack.zip
```

It has to be a direct download link, not a page link.

## Point the server at it

In `server.properties`:

```
resource-pack=<direct link>
resource-pack-sha1=<sha1 of the zip>
require-resource-pack=true
resource-pack-prompt=Lineage boss skins
```

Restart the server. The sha1 has to match the zip behind the link, so recompute it every time the zip changes. While testing, `require-resource-pack=false` avoids kicking players who decline.

## Updating a skin

1. Replace the PNG in `resourcepack/assets/lineage/textures/entity/boss/`.
2. Zip again and take the new sha1.
3. Publish under a new tag.
4. Update `resource-pack` and `resource-pack-sha1` in `server.properties` and restart.

## Current release

| Tag | sha1 |
|---|---|
| `pack-1` | `4c8bb355bc9de83a2c339a932b2729ee539886c5` |
