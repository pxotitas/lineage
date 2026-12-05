package lineage.px.classes.sporeling

import org.bukkit.Sound
import org.bukkit.entity.Monster
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.entity.CreatureSpawnEvent
import org.bukkit.event.entity.EntityExhaustionEvent
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.inventory.EquipmentSlot

// Keeps hostile spawns away, makes her hungrier and turns the satchel into a snack.
class SporelingListener(private val owner: SporelingClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onSpawn(event: CreatureSpawnEvent) {
        if (event.entity !is Monster || event.spawnReason != CreatureSpawnEvent.SpawnReason.NATURAL) return
        val at = event.location
        if (owner.players().any { it.world == at.world && it.location.distanceSquared(at) <= RANGE * RANGE }) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true)
    fun onExhaust(event: EntityExhaustionEvent) {
        val player = event.entity as? Player ?: return
        if (owner.playing(player)) event.exhaustion *= owner.hunger(player).toFloat()
    }

    @EventHandler
    fun onSnack(event: PlayerInteractEvent) {
        if (event.hand != EquipmentSlot.HAND || (event.action != Action.RIGHT_CLICK_AIR && event.action != Action.RIGHT_CLICK_BLOCK)) return
        val player = event.player
        if (!owner.playing(player) || event.item?.type != SporelingClass.SATCHEL || player.isSneaking) return
        if (player.foodLevel >= 20 || !owner.eat(player)) return
        event.isCancelled = true
        player.world.playSound(player.location, Sound.ENTITY_GENERIC_EAT, 1f, 1f)
    }

    private companion object {
        const val RANGE = 16.0
    }
}
