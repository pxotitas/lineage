package lineage.px.content;

import com.google.gson.JsonObject;
import io.papermc.paper.registry.RegistryAccess;
import io.papermc.paper.registry.RegistryKey;
import lineage.px.origin.Homeland;
import net.kyori.adventure.key.Key;
import org.bukkit.World;
import org.bukkit.block.Biome;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;

public final class HomelandDef {
    private HomelandDef() {
    }

    public static Homeland of(JsonObject raw, Logger logger) {
        String type = Json.str(raw, "type", "surface").toLowerCase(Locale.ROOT);
        List<Biome> biomes = new ArrayList<>();
        var registry = RegistryAccess.registryAccess().getRegistry(RegistryKey.BIOME);
        for (String name : Json.strings(raw, "biomes")) {
            Biome biome = registry.get(Key.key(name.toLowerCase(Locale.ROOT).contains(":") ? name.toLowerCase(Locale.ROOT)
                    : "minecraft:" + name.toLowerCase(Locale.ROOT)));
            if (biome == null) {
                logger.warning("Unknown biome '" + name + "' in a homeland, skipping it.");
            } else {
                biomes.add(biome);
            }
        }
        String label = Json.str(raw, "label", "Wilds");
        return switch (type) {
            case "cave" -> new Homeland(label, World.Environment.NORMAL, biomes, Json.integer(raw, "y", 20), true);
            case "nether" -> new Homeland(label, World.Environment.NETHER, biomes, Json.integer(raw, "y", 64), true);
            case "end" -> new Homeland(label, World.Environment.THE_END, biomes, Json.integer(raw, "y", 64), false);
            default -> new Homeland(label, World.Environment.NORMAL, biomes, Json.integer(raw, "y", 80), false);
        };
    }
}
