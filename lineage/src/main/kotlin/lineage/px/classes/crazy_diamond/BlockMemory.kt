package lineage.px.classes.crazy_diamond

import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.block.Block
import org.bukkit.block.data.BlockData
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.event.block.BlockBurnEvent
import org.bukkit.event.block.BlockExplodeEvent
import org.bukkit.event.block.BlockPistonExtendEvent
import org.bukkit.event.block.BlockPistonRetractEvent
import org.bukkit.event.entity.EntityChangeBlockEvent
import org.bukkit.event.entity.EntityExplodeEvent

// Remembers blocks that were broken or blown up, so Restore can put them back.
// Restored blocks never drop anything and can't be moved by pistons, gravity or endermen (no duplication).
class BlockMemory : Listener {
    class Broken(val data: BlockData, val tick: Int)

    private val broken = LinkedHashMap<Location, Broken>()
    private val restored = HashSet<Location>()

    fun near(center: Location, radius: Double, maxAgeTicks: Int): List<Pair<Location, BlockData>> {
        val now = Bukkit.getCurrentTick()
        broken.entries.removeIf { now - it.value.tick > MAX_AGE }
        return broken.entries.filter { (at, entry) -> at.world == center.world && at.distanceSquared(center) <= radius * radius && now - entry.tick <= maxAgeTicks }
            .map { it.key to it.value.data }
    }

    fun restore(at: Location, data: BlockData): Boolean {
        val block = at.block
        if (!block.type.isAir && !block.isLiquid) return false
        block.setBlockData(data, false)
        broken.remove(at)
        restored += at
        return true
    }

    private fun remember(block: Block) {
        val at = block.location
        if (at in restored) {
            restored.remove(at)
            return
        }
        broken[at] = Broken(block.blockData.clone(), Bukkit.getCurrentTick())
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    fun onBreak(event: BlockBreakEvent) {
        if (event.block.location in restored) {
            event.isDropItems = false
            event.expToDrop = 0
        }
        remember(event.block)
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onEntityExplode(event: EntityExplodeEvent) = explode(event.blockList())

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onBlockExplode(event: BlockExplodeEvent) = explode(event.blockList())

    private fun explode(blocks: MutableList<Block>) {
        blocks.removeIf { block ->
            if (block.location in restored) {
                restored.remove(block.location)
                block.type = org.bukkit.Material.AIR
                true
            } else {
                remember(block)
                false
            }
        }
    }

    @EventHandler(ignoreCancelled = true)
    fun onBurn(event: BlockBurnEvent) = remember(event.block)

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onPistonExtend(event: BlockPistonExtendEvent) {
        if (event.blocks.any { it.location in restored }) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onPistonRetract(event: BlockPistonRetractEvent) {
        if (event.blocks.any { it.location in restored }) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onChange(event: EntityChangeBlockEvent) {
        if (event.block.location in restored) event.isCancelled = true
    }

    private companion object {
        const val MAX_AGE = 15 * 60 * 20
    }
}
