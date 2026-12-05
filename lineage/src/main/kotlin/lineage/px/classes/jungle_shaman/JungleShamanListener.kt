package lineage.px.classes.jungle_shaman

import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.CreatureSpawnEvent

// Keeps the shoulder parrot on the shoulder when vanilla would drop it.
class JungleShamanListener(private val owner: JungleShamanClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onDrop(event: CreatureSpawnEvent) {
        if (event.spawnReason == CreatureSpawnEvent.SpawnReason.SHOULDER_ENTITY && Parrot.tagged(event.entity)) event.isCancelled = true
    }
}
