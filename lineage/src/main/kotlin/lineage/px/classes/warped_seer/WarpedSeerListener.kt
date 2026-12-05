package lineage.px.classes.warped_seer

import org.bukkit.entity.Enderman
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

// Endermen stay calm around the seer, even when she looks at them.
class WarpedSeerListener(private val owner: WarpedSeerClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        if (event.entity !is Enderman) return
        val player = event.target as? Player ?: return
        if (owner.playing(player)) event.isCancelled = true
    }
}
