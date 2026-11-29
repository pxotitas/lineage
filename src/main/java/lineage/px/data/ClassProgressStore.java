package lineage.px.data;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;
import java.util.Map;

/** Keeps a separate progression snapshot for each primary class a player has used. */
public final class ClassProgressStore {
    private final File file;
    private final YamlConfiguration yaml;

    public ClassProgressStore(Plugin plugin) {
        this.file = new File(plugin.getDataFolder(), "class-progress.yml");
        this.yaml = YamlConfiguration.loadConfiguration(file);
    }

    public void save(Player player, Profile profile, String classId) {
        if (classId == null || classId.isBlank()) return;
        String path = player.getUniqueId() + "." + classId;
        yaml.set(path + ".level", profile.level());
        yaml.set(path + ".xp", profile.xp());
        yaml.set(path + ".ranks", profile.ranks());
        yaml.set(path + ".binds", profile.binds());
        yaml.set(path + ".prestige", profile.prestige());
        flush();
    }

    public boolean restore(Player player, Profile profile, String classId) {
        String path = player.getUniqueId() + "." + classId;
        if (!yaml.contains(path)) return false;
        profile.level(yaml.getInt(path + ".level", 1));
        profile.xp(yaml.getInt(path + ".xp", 0));
        profile.clearRanks();
        ConfigurationSection ranks = yaml.getConfigurationSection(path + ".ranks");
        if (ranks != null) {
            for (String id : ranks.getKeys(false)) profile.rank(id, ranks.getInt(id));
        }
        profile.clearBinds();
        ConfigurationSection binds = yaml.getConfigurationSection(path + ".binds");
        if (binds != null) {
            for (String id : binds.getKeys(false)) profile.bind(id, binds.getString(id));
        }
        profile.prestige(yaml.getString(path + ".prestige"));
        return true;
    }

    private void flush() {
        file.getParentFile().mkdirs();
        try {
            yaml.save(file);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not save class progression", exception);
        }
    }
}
