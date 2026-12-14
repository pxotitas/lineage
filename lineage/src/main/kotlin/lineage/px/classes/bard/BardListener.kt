package lineage.px.classes.bard

import org.bukkit.entity.IronGolem
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

// Iron golems never turn on the bard.
class BardListener(private val owner: BardClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        if (event.entity !is IronGolem) return
        val player = event.target as? Player ?: return
        if (owner.playing(player)) event.isCancelled = true
    }
}
