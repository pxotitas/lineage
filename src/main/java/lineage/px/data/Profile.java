package lineage.px.data;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.LinkedHashMap;
import java.util.Map;

public final class Profile {
    public static final int MAX_LEVEL = 30;
    private static final NamespacedKey CLASS = new NamespacedKey("lineage", "class");
    private static final NamespacedKey LEVEL = new NamespacedKey("lineage", "level");
    private static final NamespacedKey XP = new NamespacedKey("lineage", "xp");
    private static final NamespacedKey SKILLS = new NamespacedKey("lineage", "skills");

    private final PersistentDataContainer data;

    private Profile(Player player) {
        this.data = player.getPersistentDataContainer();
    }

    public static Profile of(Player player) {
        return new Profile(player);
    }

    public String classId() {
        return data.get(CLASS, PersistentDataType.STRING);
    }

    public boolean hasClass() {
        return classId() != null;
    }

    public void reset(String classId) {
        if (classId == null) {
            data.remove(CLASS);
        } else {
            data.set(CLASS, PersistentDataType.STRING, classId);
        }
        data.set(LEVEL, PersistentDataType.INTEGER, 1);
        data.set(XP, PersistentDataType.INTEGER, 0);
        data.remove(SKILLS);
    }

    public int level() {
        return data.getOrDefault(LEVEL, PersistentDataType.INTEGER, 1);
    }

    public void level(int level) {
        data.set(LEVEL, PersistentDataType.INTEGER, Math.max(1, Math.min(MAX_LEVEL, level)));
    }

    public int xp() {
        return data.getOrDefault(XP, PersistentDataType.INTEGER, 0);
    }

    public void xp(int xp) {
        data.set(XP, PersistentDataType.INTEGER, Math.max(0, xp));
    }

    public static int xpToNext(int level) {
        return 80 + level * 40;
    }

    public int rank(String skill) {
        return skills().getOrDefault(skill, 0);
    }

    public void rank(String skill, int rank) {
        Map<String, Integer> skills = skills();
        skills.put(skill, rank);
        StringBuilder encoded = new StringBuilder();
        skills.forEach((id, value) -> encoded.append(encoded.isEmpty() ? "" : ",").append(id).append(':').append(value));
        data.set(SKILLS, PersistentDataType.STRING, encoded.toString());
    }

    public int spentPoints() {
        return skills().values().stream().mapToInt(Integer::intValue).sum();
    }

    public int points() {
        return level() - 1 - spentPoints();
    }

    private Map<String, Integer> skills() {
        Map<String, Integer> skills = new LinkedHashMap<>();
        String raw = data.get(SKILLS, PersistentDataType.STRING);
        if (raw == null || raw.isEmpty()) {
            return skills;
        }
        for (String entry : raw.split(",")) {
            int split = entry.indexOf(':');
            if (split > 0) {
                skills.put(entry.substring(0, split), Integer.parseInt(entry.substring(split + 1)));
            }
        }
        return skills;
    }
}
