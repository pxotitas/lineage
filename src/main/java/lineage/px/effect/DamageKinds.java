package lineage.px.effect;

import org.bukkit.damage.DamageSource;
import org.bukkit.damage.DamageType;
import org.bukkit.tag.DamageTypeTags;

import java.util.Locale;

public final class DamageKinds {
    private DamageKinds() {
    }

    public static boolean matches(String from, DamageSource source) {
        if (from == null || from.isEmpty()) {
            return true;
        }
        DamageType type = source.getDamageType();
        for (String option : from.split("\\|")) {
            boolean match = switch (option.trim().toLowerCase(Locale.ROOT)) {
                case "any" -> true;
                case "fire" -> DamageTypeTags.IS_FIRE.isTagged(type);
                case "fall" -> DamageTypeTags.IS_FALL.isTagged(type);
                case "projectile" -> DamageTypeTags.IS_PROJECTILE.isTagged(type);
                case "explosion" -> DamageTypeTags.IS_EXPLOSION.isTagged(type);
                case "freeze" -> DamageTypeTags.IS_FREEZING.isTagged(type);
                case "drowning" -> DamageTypeTags.IS_DROWNING.isTagged(type);
                case "lightning" -> DamageTypeTags.IS_LIGHTNING.isTagged(type);
                case "magic" -> DamageTypeTags.WITCH_RESISTANT_TO.isTagged(type);
                case "melee" -> type == DamageType.MOB_ATTACK || type == DamageType.PLAYER_ATTACK
                        || type == DamageType.MOB_ATTACK_NO_AGGRO;
                case "poison", "wither" -> type == DamageType.WITHER || type == DamageType.MAGIC;
                default -> type.getKey().getKey().equalsIgnoreCase(option.trim());
            };
            if (match) {
                return true;
            }
        }
        return false;
    }
}
