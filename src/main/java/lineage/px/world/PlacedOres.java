package lineage.px.world;

import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Ores and ancient debris placed by players are remembered per chunk, so drop bonuses and lineage XP
// only come from blocks the world generated. Otherwise a silk-touched ore could be placed and mined forever.
public final class PlacedOres implements Listener {
    private static final NamespacedKey KEY = new NamespacedKey("lineage", "placed_ores");

    private final Plugin plugin;

    public PlacedOres(Plugin plugin) {
        this.plugin = plugin;
    }

    public static boolean tracked(Material type) {
        return type == Material.ANCIENT_DEBRIS || type.name().endsWith("_ORE");
    }

    public static boolean placed(Block block) {
        long[] positions = block.getChunk().getPersistentDataContainer().get(KEY, PersistentDataType.LONG_ARRAY);
        if (positions == null) {
            return false;
        }
        long packed = pack(block);
        for (long position : positions) {
            if (position == packed) {
                return true;
            }
        }
        return false;
    }

    private static long pack(Block block) {
        return ((long) block.getY() << 8) | ((block.getX() & 15) << 4) | (block.getZ() & 15);
    }

    private static void mark(Block block, boolean placed) {
        Chunk chunk = block.getChunk();
        PersistentDataContainer data = chunk.getPersistentDataContainer();
        long[] positions = data.getOrDefault(KEY, PersistentDataType.LONG_ARRAY, new long[0]);
        long packed = pack(block);
        long[] updated = Arrays.stream(positions).filter(position -> position != packed).toArray();
        if (placed) {
            updated = Arrays.copyOf(updated, updated.length + 1);
            updated[updated.length - 1] = packed;
        }
        if (updated.length == 0) {
            data.remove(KEY);
        } else if (updated.length != positions.length || placed) {
            data.set(KEY, PersistentDataType.LONG_ARRAY, updated);
        }
    }

    private void forgetLater(List<Block> blocks) {
        List<Block> placedBlocks = blocks.stream().filter(PlacedOres::placed).toList();
        if (!placedBlocks.isEmpty()) {
            plugin.getServer().getScheduler().runTask(plugin, () -> placedBlocks.forEach(block -> mark(block, false)));
        }
    }

    private static void move(List<Block> blocks, BlockFace direction) {
        List<Block> moved = new ArrayList<>();
        for (Block block : blocks) {
            if (placed(block)) {
                moved.add(block);
            }
        }
        moved.forEach(block -> mark(block, false));
        moved.forEach(block -> mark(block.getRelative(direction), true));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        Block block = event.getBlockPlaced();
        if (tracked(block.getType())) {
            mark(block, true);
        }
    }

    // Removed a tick later, after the drop event has already checked the block.
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        forgetLater(List.of(event.getBlock()));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEntityExplode(EntityExplodeEvent event) {
        forgetLater(event.blockList());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockExplode(BlockExplodeEvent event) {
        forgetLater(event.blockList());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPistonExtend(BlockPistonExtendEvent event) {
        move(event.getBlocks(), event.getDirection());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPistonRetract(BlockPistonRetractEvent event) {
        move(event.getBlocks(), event.getDirection());
    }
}
