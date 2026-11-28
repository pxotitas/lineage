package lineage.px.data;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.LinkedHashMap;
import java.util.Map;

public final class Profile {
    public static final int MAX_LEVEL = 60;
    public static final int SOFT_CAP = 30;
    private static final NamespacedKey CLASS = new NamespacedKey("lineage", "class");
    private static final NamespacedKey LEVEL = new NamespacedKey("lineage", "level");
    private static final NamespacedKey XP = new NamespacedKey("lineage", "xp");
    private static final NamespacedKey SKILLS = new NamespacedKey("lineage", "skills");
    private static final NamespacedKey BINDS = new NamespacedKey("lineage", "binds");
    private static final NamespacedKey HUD = new NamespacedKey("lineage", "hud");
    private static final NamespacedKey EMPTY_HAND = new NamespacedKey("lineage", "empty_hand");
    private static final NamespacedKey PRESTIGE = new NamespacedKey("lineage", "prestige");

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
        data.remove(BINDS);
        data.remove(PRESTIGE);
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

    // Same curve as before up to the soft cap, then a quadratic climb so levels 31-60 take a while.
    public static int xpToNext(int level) {
        int base = 80 + level * 40;
        return level < SOFT_CAP ? base : base + 5 * (level - SOFT_CAP + 1) * (level - SOFT_CAP + 1);
    }

    public static int pointsAt(int level) {
        return level - 1 + Math.max(0, level - SOFT_CAP);
    }

    public static int pointsFor(int level) {
        return level > SOFT_CAP ? 2 : 1;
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

    public int spentPoints(java.util.function.ToIntFunction<String> cost) {
        int spent = 0;
        for (Map.Entry<String, Integer> entry : skills().entrySet()) {
            spent += entry.getValue() * cost.applyAsInt(entry.getKey());
        }
        return spent;
    }

    public int points(java.util.function.ToIntFunction<String> cost) {
        return pointsAt(level()) - spentPoints(cost);
    }

    public Map<String, Integer> ranks() {
        return skills();
    }

    public void clearRanks() {
        data.remove(SKILLS);
    }

    public Map<String, String> binds() {
        Map<String, String> binds = new LinkedHashMap<>();
        String raw = data.get(BINDS, PersistentDataType.STRING);
        if (raw != null && !raw.isEmpty()) {
            for (String entry : raw.split(",")) {
                int split = entry.indexOf(':');
                if (split > 0) {
                    binds.put(entry.substring(0, split), entry.substring(split + 1));
                }
            }
        }
        return binds;
    }

    public void bind(String ability, String bind) {
        Map<String, String> binds = binds();
        if (bind == null) {
            binds.remove(ability);
        } else {
            binds.put(ability, bind);
        }
        StringBuilder encoded = new StringBuilder();
        binds.forEach((id, value) -> encoded.append(encoded.isEmpty() ? "" : ",").append(id).append(':').append(value));
        data.set(BINDS, PersistentDataType.STRING, encoded.toString());
    }

    public void clearBinds() {
        data.remove(BINDS);
    }

    public String hud() {
        return data.getOrDefault(HUD, PersistentDataType.STRING, "hud");
    }

    public void hud(String mode) {
        data.set(HUD, PersistentDataType.STRING, mode);
    }

    public boolean emptyHand() {
        return data.getOrDefault(EMPTY_HAND, PersistentDataType.BOOLEAN, true);
    }

    public void emptyHand(boolean allowed) {
        data.set(EMPTY_HAND, PersistentDataType.BOOLEAN, allowed);
    }

    public String prestige() {
        return data.get(PRESTIGE, PersistentDataType.STRING);
    }

    public void prestige(String from) {
        if (from == null) {
            data.remove(PRESTIGE);
        } else {
            data.set(PRESTIGE, PersistentDataType.STRING, from);
        }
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
