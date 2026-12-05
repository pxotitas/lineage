# API

Other plugins reach Lineage through `LineageApi` (module `api`), registered in Bukkit's ServicesManager:

```kotlin
val api = server.servicesManager.load(LineageApi::class.java) ?: return
```

| Method | What it does |
|---|---|
| `lineageOf(player)`, `level(player)` | The player's current lineage id and level. |
| `giveXp(player, amount)` | Gives lineage XP. |
| `hasUnlock(player, id)`, `unlock(player, id)` | Reads or adds an unlock. |
| `awardCorpsePart(player)` | Gives a random free Saint's Corpse part. Returns false when none are left. |
| `locale(player)` | The player's language (`en-US`, `pt-BR`, `es-ES`). |
| `applyStatus(target, status, ticks, source, magnitude)`, `clearStatus(...)` | Uses Lineage's statuses (`STUN`, `ROOT`, `SLOW`...), with diminishing returns and tenacity. |
| `isControlled(entity)` | True while the entity is stunned, rooted or in stopped time. |
| `telegraphCircle/Line/Cone(...)` | Draws a warning on the ground, then runs `onDone`. |
| `excludeFromXp(entity)` | Killing this entity gives no lineage XP. |
| `item(id, player)` | Lineage items. For now: `stand_arrow`. |
