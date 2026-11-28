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

    public static List<ClassDef> classes() {
        return List.copyOf(CLASSES.values());
    }

    public static ClassDef find(String id) {
        return CLASSES.get(id);
    }
}
