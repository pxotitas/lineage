package lineage.px.content;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public final class Content {
    private static final Map<String, ClassDef> CLASSES = new LinkedHashMap<>();

    private Content() {
    }

    public static Path classesFolder(JavaPlugin plugin) {
        return plugin.getDataPath().resolve("classes");
    }

    public static void load(JavaPlugin plugin) {
        Path folder = classesFolder(plugin);
        try {
            int written = Defaults.export(Content.class, "classes", folder);
            if (written > 0) {
                plugin.getLogger().info("Wrote " + written + " default lineage file(s).");
            }
        } catch (IOException e) {
            plugin.getLogger().warning("Could not write the default lineages: " + e.getMessage());
        }
        migratePaleGuardianName(folder, plugin);
        ClassReader reader = new ClassReader(plugin.getLogger());
        Map<String, ClassDef> loaded = new LinkedHashMap<>();
        try (Stream<Path> dirs = Files.list(folder)) {
            for (Path dir : dirs.filter(path -> Files.isRegularFile(path.resolve("class.json"))).sorted().toList()) {
                try {
                    ClassDef def = reader.read(dir);
                    if (loaded.containsKey(def.id())) {
                        plugin.getLogger().warning("Two lineages use the id '" + def.id() + "', keeping the first.");
                        continue;
                    }
                    loaded.put(def.id(), def);
                } catch (Exception e) {
                    plugin.getLogger().warning("Skipping lineage " + dir.getFileName() + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            plugin.getLogger().warning("Could not read " + folder + ": " + e.getMessage());
        }
        CLASSES.clear();
        loaded.values().stream().sorted(Comparator.comparingInt(ClassDef::order)).forEach(def -> CLASSES.put(def.id(), def));
    }


    private static void migratePaleGuardianName(Path folder, JavaPlugin plugin) {
        Path file = folder.resolve("pale_watcher").resolve("class.json");
        if (!Files.isRegularFile(file)) {
            return;
        }
        try {
            String raw = Files.readString(file);
            String updated = raw.replaceFirst("\"name\"\\s*:\\s*\"Pale Watcher\"", "\"name\": \"Pale Guardian\"");
            updated = updated.replaceFirst(
                    "\"passive\"\\s*:\\s*\"Strength I at night\\. Creakings leave you alone\\. Your blade grows from wood to netherite\\.\"",
                    "\"passive\": \"Strength I at night. Creakings leave you alone. When you strike another player, nearby Creakings turn on them. Your blade grows from wood to netherite.\"" );
            if (!updated.equals(raw)) {
                Files.writeString(file, updated);
                plugin.getLogger().info("Migrated the default Pale Guardian display name in classes/pale_watcher/class.json.");
            }
        } catch (IOException e) {
            plugin.getLogger().warning("Could not migrate Pale Guardian class.json: " + e.getMessage());
        }
    }

    public static List<ClassDef> classes() {
        return List.copyOf(CLASSES.values());
    }

    public static ClassDef find(String id) {
        return CLASSES.get(id);
    }
}
