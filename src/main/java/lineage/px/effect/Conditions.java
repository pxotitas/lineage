package lineage.px.effect;

import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;

import java.util.Locale;

public final class Conditions {
    private Conditions() {
    }

    public static boolean test(String when, Player player, OriginClass origin) {
        if (when == null || when.isEmpty()) {
            return true;
        }
        for (String part : when.split("&")) {
            String condition = part.trim().toLowerCase(Locale.ROOT);
            boolean negate = condition.startsWith("!");
            if (negate) {
                condition = condition.substring(1);
            }
            if (single(condition, player, origin) == negate) {
                return false;
            }
        }
        return true;
    }

    private static boolean single(String condition, Player player, OriginClass origin) {
        var block = player.getLocation().getBlock();
        return switch (condition) {
            case "always" -> true;
            case "day" -> player.getWorld().isDayTime();
            case "night" -> !player.getWorld().isDayTime();
            case "rain" -> player.getWorld().hasStorm() && block.getLightFromSky() >= 15;
            case "sun" -> player.getWorld().isDayTime() && !player.getWorld().hasStorm() && block.getLightFromSky() >= 15;
            case "homeland" -> origin.homeland().biomes().contains(block.getBiome());
            case "water" -> player.isInWater();
            case "underground" -> block.getLightFromSky() < 4;
            case "nether" -> player.getWorld().getEnvironment() == World.Environment.NETHER;
            case "end" -> player.getWorld().getEnvironment() == World.Environment.THE_END;
            case "sneaking" -> player.isSneaking();
            case "sprinting" -> player.isSprinting();
            case "airborne" -> !player.isFlying() && player.getLocation().subtract(0, 0.2, 0).getBlock().isPassable();
            case "riding" -> player.isInsideVehicle();
            case "burning" -> player.getFireTicks() > 0;
            case "low_health" -> player.getHealth() <= max(player) * 0.4;
            case "full_health" -> player.getHealth() >= max(player);
            case "holding_kit" -> Kits.isKit(player.getInventory().getItemInMainHand(), origin.id());
            case "empty_hand" -> player.getInventory().getItemInMainHand().isEmpty();
            default -> false;
        };
    }

    private static double max(Player player) {
        var attribute = player.getAttribute(Attribute.MAX_HEALTH);
        return attribute == null ? 20 : attribute.getValue();
    }
}
