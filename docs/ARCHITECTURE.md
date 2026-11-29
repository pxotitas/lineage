# Architecture

## Responsibilities

The JSON content defines a lineage's identity, homeland, abilities, skill trees, parameters and ready-made effects. Java supplies behavior that cannot be expressed by the JSON effect and script systems.

`LineagePlugin` initializes configuration, localization, lineage content, event listeners, Arcana integration, repeating player ticks and Paper lifecycle command registration. `Lineage` coordinates class selection, kits, homelands, Rebirth and per-lineage progression snapshots.

## Startup sequence

1. Paper loads `LineagePlugin` using `LineagePluginLoader`.
2. The loader resolves `com.maxmind.geoip2:geoip2:5.3.0` from Maven Central for the plugin classpath.
3. `onEnable` saves default configuration and creates `Lineage` and `LanguageService`.
4. `LanguageService` exports the three bundled locale files if missing and attempts to open the optional local GeoLite2 database.
5. `Lineage.reload()` exports default content without overwriting files the server owner has edited, parses class definitions, binds them to Java behaviors and registers listeners for newly loaded behavior instances.
6. Listeners, scheduled ticks, Paper commands and Arcana affinity callbacks are registered.
7. Homeland discovery is precomputed asynchronously.

## Content loading

Default class content is stored in `src/main/resources/defaults/classes/<id>/`:

```text
<id>/
├── class.json
├── tree.json
└── abilities/
    ├── ability_one.json
    └── ability_two.json
```

The defaults exporter copies missing files and updates files that still match the previously exported default. A server-edited file is preserved. The content reader parses each class independently; invalid content is logged and skipped rather than silently replacing server data.

`Classes.build()` maps the JSON `behavior` field to a Java `OriginClass` implementation. `custom` uses the JSON-only `CustomClass`. Existing behavior instances survive content reloads; their definitions are refreshed from the newly parsed JSON.

## Ability execution

Ability execution uses this precedence:

1. A Java caster registered by the lineage implementation.
2. A JSON `script`, when present.
3. The lineage's legacy primary cast handler for its first ability.

Cooldowns are tracked per ability. Unlock nodes gate abilities. Ability and class parameters are resolved from JSON defaults plus ranks in learned nodes. The skill tree therefore adjusts values without requiring Java changes when the behavior already reads the parameter.

## External plugin binds

Other plugins can add a bind to the existing profile comparator without replacing or forking the Lineage menus. They register an `ExternalBind` through `LineagePlugin.registerExternalBind`; the entry supplies its owner, stable persistence ID, default bind, localized display callbacks and action. `BindMenu` renders the entry beside the class abilities and stores the selected value in the same player profile bind map. `BindListener` dispatches the registered action after the active class's own ability binds, preserving existing ability priority and empty-hand Shift+RMB fallback behavior. The owning plugin must call `unregisterExternalBinds(this)` during disable so callbacks do not outlive the plugin.

## Effects and scripts

Ready-made effects are applied by dedicated effect handlers. Examples include attributes, potion effects, damage modifiers, resistances, on-hit effects, lifesteal, kill rewards, cast effects, XP bonuses and cooldown modifiers.

JSON scripts execute ordered actions against supported targets. Each action is implemented and registered separately. Actions can read parameters and can be gated by learned nodes. See [JSON reference](JSON_REFERENCE.md) for the schema and supported action names.

## Player state and persistence

The active primary class, level, XP, skill ranks, binds, HUD preference, empty-hand preference and prestige marker are stored in the player's Persistent Data Container.

When switching between primary classes through the Lineage/Herobrine bridge, `ClassProgressStore` snapshots each class's level, XP, ranks, binds and prestige in `plugins/Lineage/class-progress.yml`. The active class data is restored when the player switches back. HUD and empty-hand preferences are player-wide settings, not per-class values.

## Arcana integration

Lineage registers an affinity provider so Arcana can display the lineages associated with an enchantment. A player receives the configured affinity level bonus while using an enchantment matching their active lineage and reaching Lineage level 15. Callbacks are reset when Lineage disables.

## Threading

Paper entity, inventory, menu, player and world operations must run on the server thread. Homeland search work is precomputed asynchronously; any callback that touches a player or world must return to the server thread before doing so.
