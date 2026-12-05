package lineage.px.classes.druid

import org.bukkit.entity.Bee
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

// Bees never turn on the druid.
class DruidListener(private val owner: DruidClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        if (event.entity !is Bee) return
        val player = event.target as? Player ?: return
        if (owner.playing(player)) event.isCancelled = true
    }
}
