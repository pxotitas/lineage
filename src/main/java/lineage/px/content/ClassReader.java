package lineage.px.content;

import com.google.gson.JsonObject;
import org.bukkit.Material;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import java.util.stream.Stream;

public final class ClassReader {
    private final Logger logger;

    public ClassReader(Logger logger) {
        this.logger = logger;
    }

    public ClassDef read(Path folder) throws IOException {
        JsonObject raw = Json.read(folder.resolve("class.json"));
        String id = Json.str(raw, "id", folder.getFileName().toString());
        List<NodeDef> nodes = Files.exists(folder.resolve("tree.json"))
                ? Json.objects(Json.read(folder.resolve("tree.json")), "nodes").stream().map(NodeDef::of).toList()
                : List.of();
        List<AbilityDef> abilities = abilities(folder, Json.strings(raw, "abilities"));
        Map<String, Double> params = new LinkedHashMap<>(Json.numbers(raw, "params"));
        for (AbilityDef ability : abilities) {
            params.putIfAbsent(ability.id() + ".cooldown", ability.cooldown());
            ability.params().forEach((key, value) -> params.putIfAbsent(ability.id() + "." + key, value));
        }
        JsonObject kit = raw.get("kit") instanceof JsonObject object ? object : null;
        ClassDef def = new ClassDef(id,
                Json.str(raw, "name", id),
                material(Json.str(raw, "icon", "BOOK"), Material.BOOK),
                Json.str(raw, "behavior", id),
                Json.integer(raw, "order", 1000),
                Json.bool(raw, "enabled", true),
                kit == null ? null : material(Json.str(kit, "material", "STICK"), Material.STICK),
                kit == null ? null : Json.str(kit, "name", Json.str(raw, "name", id)),
                Json.bool(raw, "kitless", kit == null),
                Json.strings(raw, "description"),
                HomelandDef.of(raw.getAsJsonObject("homeland") == null ? new JsonObject() : raw.getAsJsonObject("homeland"), logger),
                Json.strings(raw, "affinities"),
                Json.str(raw, "passive", ""),
                Json.str(raw, "weakness", ""),
                abilities, nodes, params,
                Json.objects(raw, "effects").stream().map(EffectDef::of).toList(),
                Json.str(raw, "evolves_into", null),
                Json.str(raw, "evolves_from", null));
        check(def);
        return def;
    }

    private List<AbilityDef> abilities(Path folder, List<String> order) throws IOException {
        Path dir = folder.resolve("abilities");
        Map<String, AbilityDef> found = new LinkedHashMap<>();
        if (Files.isDirectory(dir)) {
            try (Stream<Path> files = Files.list(dir)) {
                for (Path file : files.filter(path -> path.toString().endsWith(".json")).sorted().toList()) {
                    try {
                        AbilityDef ability = AbilityDef.of(Json.read(file));
                        found.put(ability.id(), ability);
                    } catch (Exception e) {
                        logger.warning("Skipping ability " + file + ": " + e.getMessage());
                    }
                }
            }
        }
        List<AbilityDef> sorted = new ArrayList<>();
        order.forEach(id -> {
            AbilityDef ability = found.remove(id);
            if (ability != null) {
                sorted.add(ability);
            } else {
                logger.warning("Ability '" + id + "' is listed in " + folder.getFileName() + "/class.json but has no file.");
            }
        });
        sorted.addAll(found.values());
        return sorted;
    }

    private void check(ClassDef def) {
        Set<String> ids = new HashSet<>();
        for (NodeDef node : def.allNodes()) {
            if (!ids.add(node.id())) {
                logger.warning("Node id '" + node.id() + "' is used twice in " + def.id() + ". Ranks are shared between them.");
            }
        }
        for (NodeDef node : def.allNodes()) {
            node.requires().stream().filter(required -> !ids.contains(required)).forEach(required ->
                    logger.warning("Node '" + node.id() + "' in " + def.id() + " requires unknown node '" + required + "'."));
        }
    }

    private Material material(String name, Material fallback) {
        Material material = Material.matchMaterial(name.toUpperCase(Locale.ROOT));
        if (material == null) {
            logger.warning("Unknown material '" + name + "', using " + fallback + ".");
            return fallback;
        }
        return material;
    }
}
