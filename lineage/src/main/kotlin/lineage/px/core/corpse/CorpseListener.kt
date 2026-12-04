package lineage.px.core.corpse

import org.bukkit.GameRules
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.block.BrushableBlock
import org.bukkit.entity.Item
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.event.entity.EntityRemoveEvent
import org.bukkit.event.entity.PlayerDeathEvent
import org.bukkit.event.inventory.PrepareItemCraftEvent
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.event.player.PlayerQuitEvent
import org.bukkit.event.world.LootGenerateEvent
import org.bukkit.persistence.PersistentDataType
import kotlin.random.Random

// Where parts come from (archaeology and chosen loot chests), and where they go (death drops, destruction).
class CorpseListener(private val corpse: CorpseService, private val config: () -> CorpseConfig) : Listener {
    private val rolled = NamespacedKey("lineage", "corpse_rolled")

    // Each suspicious block gets one roll, the first time someone brushes it.
    @EventHandler(ignoreCancelled = true)
    fun onBrush(event: PlayerInteractEvent) {
        if (event.action != Action.RIGHT_CLICK_BLOCK || event.item?.type != Material.BRUSH) return
        val block = event.clickedBlock ?: return
        if (block.type != Material.SUSPICIOUS_SAND && block.type != Material.SUSPICIOUS_GRAVEL) return
        val state = block.state as? BrushableBlock ?: return
        if (state.persistentDataContainer.has(rolled)) return
        state.persistentDataContainer.set(rolled, PersistentDataType.BYTE, 1)
        if (Random.nextDouble() < config().archaeologyChance) corpse.newPart(event.player)?.let { state.setItem(it) }
        state.update()
    }

    @EventHandler(ignoreCancelled = true)
    fun onLoot(event: LootGenerateEvent) {
        val table = event.lootTable.key.key
        if (config().chestTables.none { table.endsWith(it) } || Random.nextDouble() >= config().chestChance) return
        corpse.newPart(event.entity as? org.bukkit.entity.Player)?.let { event.loot.add(it) }
    }

    // With keepInventory, death still costs one part: it falls where the player died.
    @EventHandler(priority = EventPriority.HIGH)
    fun onDeath(event: PlayerDeathEvent) {
        val player = event.player
        if (!config().dropOnDeath || player.world.getGameRuleValue(GameRules.KEEP_INVENTORY) != true) return
        val slot = (0 until player.inventory.size).firstOrNull { corpse.items.read(player.inventory.getItem(it)) != null } ?: return
        val item = player.inventory.getItem(slot) ?: return
        event.itemsToKeep.remove(item)
        player.inventory.setItem(slot, null)
        player.world.dropItemNaturally(player.location, item)
    }

    // A part that burns, falls out of the world or despawns is free to be found again.
    @EventHandler
    fun onRemove(event: EntityRemoveEvent) {
        if (event.cause !in GONE) return
        val item = event.entity as? Item ?: return
        val (_, id) = corpse.items.read(item.itemStack) ?: return
        corpse.registry.release(id)
    }

    @EventHandler
    fun onEntityDeath(event: EntityDeathEvent) {
        event.drops.removeIf { item -> corpse.items.read(item)?.let { (part, id) -> !corpse.registry.valid(part, id, config().onePerServer) } ?: false }
    }

    @EventHandler
    fun onCraft(event: PrepareItemCraftEvent) {
        if (event.inventory.matrix.any { corpse.items.read(it) != null }) event.inventory.result = null
    }

    @EventHandler
    fun onQuit(event: PlayerQuitEvent) = corpse.forget(event.player)

    private companion object {
        val GONE = setOf(EntityRemoveEvent.Cause.DEATH, EntityRemoveEvent.Cause.DESPAWN, EntityRemoveEvent.Cause.OUT_OF_WORLD)
    }
}
