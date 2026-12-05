package lineage.px.classes.gunslinger

import org.bukkit.Material
import org.bukkit.entity.AbstractArrow
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.BlockDropItemEvent
import org.bukkit.event.entity.EntityShootBowEvent
import org.bukkit.inventory.ItemStack
import kotlin.random.Random

// Endless Ammo: crossbow bolts are never spent (and can't be picked up again), and gold ore sometimes gives extra gold.
class GunslingerListener(private val owner: GunslingerClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onShoot(event: EntityShootBowEvent) {
        val player = event.entity as? Player ?: return
        if (!owner.playing(player) || event.bow?.type != Material.CROSSBOW) return
        event.setConsumeItem(false)
        (event.projectile as? AbstractArrow)?.pickupStatus = AbstractArrow.PickupStatus.CREATIVE_ONLY
        player.updateInventory()
    }

    @EventHandler(ignoreCancelled = true)
    fun onDrop(event: BlockDropItemEvent) {
        val player = event.player
        val extra = GOLD[event.blockState.type] ?: return
        if (!owner.playing(player) || event.items.none { it.itemStack.type == extra }) return
        if (Random.nextDouble() < owner.passive(player, "gold-chance", 0.5)) event.block.world.dropItemNaturally(event.block.location.add(0.5, 0.5, 0.5), ItemStack(extra))
    }

    private companion object {
        val GOLD = mapOf(Material.GOLD_ORE to Material.RAW_GOLD, Material.DEEPSLATE_GOLD_ORE to Material.RAW_GOLD, Material.NETHER_GOLD_ORE to Material.GOLD_NUGGET)
    }
}
