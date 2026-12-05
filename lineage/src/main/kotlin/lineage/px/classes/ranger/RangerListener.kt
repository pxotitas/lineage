package lineage.px.classes.ranger

import org.bukkit.entity.AbstractArrow
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityShootBowEvent
import kotlin.random.Random

// Trailblazer: some arrows aren't spent. The saved arrow can't be picked up, so nothing gets duplicated.
class RangerListener(private val owner: RangerClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onShoot(event: EntityShootBowEvent) {
        val player = event.entity as? Player ?: return
        if (!owner.playing(player) || Random.nextDouble() >= owner.passive(player, "save-chance", 0.3)) return
        event.setConsumeItem(false)
        (event.projectile as? AbstractArrow)?.pickupStatus = AbstractArrow.PickupStatus.CREATIVE_ONLY
        player.updateInventory()
    }
}
