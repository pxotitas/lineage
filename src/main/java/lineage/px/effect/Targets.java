package lineage.px.effect;

import org.bukkit.Tag;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Boss;
import org.bukkit.entity.Enemy;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.Locale;

public final class Targets {
    private Targets() {
    }

    public static boolean matches(String vs, LivingEntity target) {
        if (vs == null || vs.isEmpty() || vs.equalsIgnoreCase("any")) {
            return true;
        }
        for (String option : vs.split("\\|")) {
            boolean match = switch (option.trim().toLowerCase(Locale.ROOT)) {
                case "any" -> true;
                case "monster", "hostile" -> target instanceof Enemy;
                case "undead" -> Tag.ENTITY_TYPES_UNDEAD.isTagged(target.getType());
                case "arthropod" -> Tag.ENTITY_TYPES_ARTHROPOD.isTagged(target.getType());
                case "aquatic" -> Tag.ENTITY_TYPES_AQUATIC.isTagged(target.getType());
                case "illager" -> Tag.ENTITY_TYPES_ILLAGER.isTagged(target.getType());
                case "animal" -> target instanceof Animals;
                case "boss" -> target instanceof Boss;
                case "player" -> target instanceof Player;
                case "burning" -> target.getFireTicks() > 0;
                default -> target.getType().getKey().getKey().equalsIgnoreCase(option.trim());
            };
            if (match) {
                return true;
            }
        }
        return false;
    }
}
