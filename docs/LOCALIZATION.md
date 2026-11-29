# Localization and first-join language selection

Lineage supports three locales: `en-US`, `pt-BR` and `es-ES`. Bundled language files are stored in `src/main/resources/lang/` and copied to `plugins/Lineage/lang/` when they do not yet exist. Existing server-edited language files are not overwritten automatically.

## First-join detection

Language is selected once when a player joins without a saved language preference. The detection order is:

1. If `language.prefer-client-locale` is enabled and the client locale is supported, use it.
2. Otherwise, if `language.auto-detect-by-ip` is enabled and the local GeoLite2 database is available, map Brazil to `pt-BR` and the supported Spanish-speaking country list to `es-ES`.
3. If the address is private, loopback, unknown or not mapped, use the supported Minecraft client locale.
4. If the client locale is unsupported, use `language.default` (default `en-US`).

Existing saved preferences are not overwritten by automatic detection. `/lineage lang <en|ptbr|es>` changes and saves the preference. The localized class and skill-tree aliases also select and save a language before opening their menu.

## GeoLite2 setup

1. Obtain a GeoLite2 Country database from MaxMind under the applicable terms.
2. Place `GeoLite2-Country.mmdb` in `plugins/Lineage/`, or set `language.geoip.database` to another relative/absolute path.
3. Restart and check for the `Loaded local GeoLite2 country database` startup message.

The database file is not bundled. GeoIP2's Java library is resolved by `LineagePluginLoader`, but that does not provide the database itself. If the database is missing, language selection continues through the client-locale fallback.

The lookup is local. Lineage does not persist or log the raw IP address or send it to an external geolocation service. If the server is behind a proxy, configure Paper forwarding so it receives the real player address; otherwise the lookup may see the proxy address.

## Translation coverage

The locale service supports translated GUI labels, messages, class names/descriptions/passives/weaknesses, ability names/descriptions, skill-node names/descriptions, homeland labels and Arcana enchantment names/descriptions. Missing keys fall back to English and then to the content's own text. Keep all three locale files structurally aligned when adding keys.
