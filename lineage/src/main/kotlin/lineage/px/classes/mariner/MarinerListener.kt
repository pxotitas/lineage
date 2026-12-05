package lineage.px.classes.mariner

import org.bukkit.entity.Player
import org.bukkit.entity.Trident
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.ProjectileLaunchEvent

// Her loyal tridents fly back faster.
class MarinerListener(private val owner: MarinerClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onThrow(event: ProjectileLaunchEvent) {
        val trident = event.entity as? Trident ?: return
        val player = trident.shooter as? Player ?: return
        if (!owner.playing(player) || trident.loyaltyLevel <= 0) return
        trident.loyaltyLevel = (trident.loyaltyLevel + owner.loyalty(player)).coerceAtMost(127)
    }
}
