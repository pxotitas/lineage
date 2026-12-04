package lineage.px.core.binds

import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerDropItemEvent
import org.bukkit.event.player.PlayerItemHeldEvent
import org.bukkit.event.player.PlayerSwapHandItemsEvent

class InputListener(private val dispatcher: BindDispatcher) : Listener {
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onSwap(event: PlayerSwapHandItemsEvent) {
        val trigger = if (event.player.isSneaking) Trigger.SNEAK_SWAP_HANDS else Trigger.SWAP_HANDS
        if (dispatcher.fire(event.player, trigger)) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onDrop(event: PlayerDropItemEvent) {
        val trigger = if (event.player.isSneaking) Trigger.SNEAK_DROP else Trigger.DROP
        if (dispatcher.fire(event.player, trigger)) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onHotbar(event: PlayerItemHeldEvent) {
        val trigger = Trigger.hotbar(event.newSlot) ?: return
        if (dispatcher.fire(event.player, trigger)) event.isCancelled = true
    }
}
