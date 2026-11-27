package lineage.px.spawn;

import lineage.px.origin.Homeland;
import lineage.px.origin.OriginClass;
import lineage.px.origins.Classes;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Biome;
import org.bukkit.block.Block;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.BiomeSearchResult;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public final class Homelands {
    private static final int PROBE_RADIUS_CHUNKS = 12;

    private final Plugin plugin;
    private final File file;
    private final YamlConfiguration data;
    private final Map<String, CompletableFuture<Location>> pending = new HashMap<>();

    public Homelands(Plugin plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "homelands.yml");
        this.data = YamlConfiguration.loadConfiguration(file);
    }

    public Location get(OriginClass origin) {
        Location cached = data.getLocation(origin.id());
        return cached != null && cached.isWorldLoaded() ? cached : null;
    }

    public CompletableFuture<Location> find(OriginClass origin) {
        Location cached = get(origin);
        if (cached != null) {
            return CompletableFuture.completedFuture(cached);
        }
        CompletableFuture<Location> running = pending.get(origin.id());
        if (running != null) {
            return running;
        }
        CompletableFuture<Location> search = locate(origin);
        if (!search.isDone()) {
            pending.put(origin.id(), search);
            search.whenComplete((location, error) -> pending.remove(origin.id()));
        }
        return search;
    }

    public void forget(OriginClass origin) {
        data.set(origin.id(), null);
        save();
    }

    public void precompute() {
        List<OriginClass> missing = Classes.all().stream().filter(origin -> get(origin) == null).toList();
        chain(missing, 0);
    }

    private void chain(List<OriginClass> missing, int index) {
        if (index < missing.size()) {
            plugin.getServer().getScheduler().runTaskLater(plugin,
                    () -> find(missing.get(index)).whenComplete((location, error) -> chain(missing, index + 1)), 40L);
        }
    }

    // The biome search is quick; finding dry land around it loads chunks, so that part runs chunk by chunk.
    private CompletableFuture<Location> locate(OriginClass origin) {
        Homeland homeland = origin.homeland();
        World world = plugin.getServer().getWorlds().stream()
                .filter(candidate -> candidate.getEnvironment() == homeland.environment())
                .findFirst().orElse(plugin.getServer().getWorlds().getFirst());
        Location from = world.getSpawnLocation().clone();
        from.setY(homeland.searchY());
        int radius = plugin.getConfig().getInt("search-radius", 6400);
        BiomeSearchResult result = world.locateNearestBiome(from, radius, 32, homeland.underground() ? 8 : 64,
                homeland.biomes().toArray(Biome[]::new));
        if (result == null) {
            plugin.getLogger().warning("No " + homeland.label() + " within " + radius + " blocks for " + origin.name()
                    + ", using the world spawn.");
            return CompletableFuture.completedFuture(world.getSpawnLocation());
        }
        CompletableFuture<Location> done = new CompletableFuture<>();
        probe(origin, result.getLocation(), offsets(), 0, done);
        return done;
    }

    private void probe(OriginClass origin, Location around, List<int[]> offsets, int index, CompletableFuture<Location> done) {
        World world = around.getWorld();
        if (index >= offsets.size()) {
            plugin.getLogger().warning("No safe spot in the " + origin.homeland().label() + " near "
                    + around.getBlockX() + ", " + around.getBlockZ() + " for " + origin.name() + ", using the world spawn.");
            done.complete(world.getSpawnLocation());
            return;
        }
        int chunkX = (around.getBlockX() >> 4) + offsets.get(index)[0];
        int chunkZ = (around.getBlockZ() >> 4) + offsets.get(index)[1];
        world.getChunkAtAsync(chunkX, chunkZ).thenAccept(chunk -> {
            Homeland homeland = origin.homeland();
            Location spot = null;
            for (int x = 2; x < 16 && spot == null; x += 4) {
                for (int z = 2; z < 16 && spot == null; z += 4) {
                    Location probe = new Location(world, (chunkX << 4) + x, around.getBlockY(), (chunkZ << 4) + z);
                    spot = homeland.underground() ? floorNear(probe, homeland) : surface(probe, homeland);
                }
            }
            if (spot == null) {
                probe(origin, around, offsets, index + 1, done);
                return;
            }
            plugin.getLogger().info("Homeland for " + origin.name() + " set at " + spot.getBlockX() + ", "
                    + spot.getBlockY() + ", " + spot.getBlockZ() + ".");
            data.set(origin.id(), spot);
            save();
            done.complete(spot);
        }).exceptionally(error -> {
            plugin.getLogger().warning("Homeland search for " + origin.name() + " failed: " + error);
            done.complete(world.getSpawnLocation());
            return null;
        });
    }

    private static List<int[]> offsets() {
        List<int[]> offsets = new ArrayList<>();
        for (int ring = 0; ring <= PROBE_RADIUS_CHUNKS; ring++) {
            for (int dx = -ring; dx <= ring; dx++) {
                for (int dz = -ring; dz <= ring; dz++) {
                    if (Math.max(Math.abs(dx), Math.abs(dz)) == ring) {
                        offsets.add(new int[]{dx, dz});
                    }
                }
            }
        }
        return offsets;
    }

    private static Location surface(Location probe, Homeland homeland) {
        World world = probe.getWorld();
        Block top = world.getHighestBlockAt(probe.getBlockX(), probe.getBlockZ());
        if (top.isLiquid() || !top.getType().isSolid() || !homeland.biomes().contains(top.getRelative(0, 1, 0).getBiome())) {
            return null;
        }
        return top.getLocation().add(0.5, 1, 0.5);
    }

    private static Location floorNear(Location probe, Homeland homeland) {
        World world = probe.getWorld();
        int x = probe.getBlockX();
        int z = probe.getBlockZ();
        int center = probe.getBlockY();
        int maxY = homeland.environment() == World.Environment.NETHER ? 120 : world.getMaxHeight() - 2;
        for (int offset = 0; offset <= 32; offset++) {
            for (int y : new int[]{center - offset, center + offset}) {
                if (y <= world.getMinHeight() + 1 || y >= maxY) {
                    continue;
                }
                Block floor = world.getBlockAt(x, y - 1, z);
                Block feet = world.getBlockAt(x, y, z);
                Block head = world.getBlockAt(x, y + 1, z);
                if (floor.getType().isSolid() && floor.getType() != Material.MAGMA_BLOCK && !floor.isLiquid()
                        && feet.isPassable() && !feet.isLiquid() && head.isPassable() && !head.isLiquid()
                        && homeland.biomes().contains(feet.getBiome()) && !nearShrieker(feet)) {
                    return feet.getLocation().add(0.5, 0, 0.5);
                }
            }
        }
        return null;
    }

    private static boolean nearShrieker(Block block) {
        for (int x = -6; x <= 6; x++) {
            for (int y = -3; y <= 3; y++) {
                for (int z = -6; z <= 6; z++) {
                    if (block.getRelative(x, y, z).getType() == Material.SCULK_SHRIEKER) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void save() {
        try {
            data.save(file);
        } catch (IOException exception) {
            plugin.getLogger().warning("Could not save homelands.yml: " + exception.getMessage());
        }
    }
}
