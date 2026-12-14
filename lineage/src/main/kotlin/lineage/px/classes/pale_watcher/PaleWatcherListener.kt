package lineage.px.classes.pale_watcher

import org.bukkit.entity.Creaking
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

// Wild creakings leave her alone.
class PaleWatcherListener(private val owner: PaleWatcherClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        if (event.entity !is Creaking) return
        val player = event.target as? Player ?: return
        if (owner.playing(player)) event.isCancelled = true
    }
}
