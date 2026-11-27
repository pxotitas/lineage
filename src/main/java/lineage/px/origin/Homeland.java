package lineage.px.origin;

import org.bukkit.World;
import org.bukkit.block.Biome;

import java.util.List;

public record Homeland(String label, World.Environment environment, List<Biome> biomes, int searchY, boolean underground) {
    public static Homeland surface(String label, Biome... biomes) {
        return new Homeland(label, World.Environment.NORMAL, List.of(biomes), 80, false);
    }

    public static Homeland cave(String label, int searchY, Biome... biomes) {
        return new Homeland(label, World.Environment.NORMAL, List.of(biomes), searchY, true);
    }

    public static Homeland nether(String label, Biome... biomes) {
        return new Homeland(label, World.Environment.NETHER, List.of(biomes), 64, true);
    }
}
