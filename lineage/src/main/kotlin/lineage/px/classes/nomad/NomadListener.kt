package lineage.px.classes.nomad

import org.bukkit.entity.Husk
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

// Husks leave her alone.
class NomadListener(private val owner: NomadClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        if (event.entity !is Husk) return
        val player = event.target as? Player ?: return
        if (owner.playing(player)) event.isCancelled = true
    }
}
