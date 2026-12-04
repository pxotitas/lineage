package lineage.px.core.progression

import org.bukkit.NamespacedKey
import org.bukkit.entity.Entity
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.CreatureSpawnEvent
import org.bukkit.persistence.PersistentDataType

// Spawner and spawn-egg mobs are marked so they never give lineage XP.
class FarmGuard : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onSpawn(event: CreatureSpawnEvent) {
        if (event.spawnReason in FARMED) event.entity.persistentDataContainer.set(KEY, PersistentDataType.BYTE, 1)
    }

    companion object {
        private val KEY = NamespacedKey("lineage", "farmed")
        private val FARMED = setOf(
            CreatureSpawnEvent.SpawnReason.SPAWNER,
            CreatureSpawnEvent.SpawnReason.SPAWNER_EGG,
            CreatureSpawnEvent.SpawnReason.TRIAL_SPAWNER,
            CreatureSpawnEvent.SpawnReason.BUILD_IRONGOLEM,
            CreatureSpawnEvent.SpawnReason.SLIME_SPLIT,
        )

        fun farmed(entity: Entity): Boolean = entity.persistentDataContainer.has(KEY)

        fun mark(entity: Entity) = entity.persistentDataContainer.set(KEY, PersistentDataType.BYTE, 1)
    }
}
