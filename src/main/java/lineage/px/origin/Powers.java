package lineage.px.origin;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Tameable;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

// Small shared helpers for the newer lineages, so every class doesn't write its own targeting.
public final class Powers {
    private Powers() {
    }

    public static boolean foe(Player player, Entity entity) {
        if (!(entity instanceof LivingEntity living) || living.isDead() || entity.equals(player)
                || entity instanceof org.bukkit.entity.ArmorStand) {
            return false;
        }
        if (entity instanceof Tameable pet && player.equals(pet.getOwner())) {
            return false;
        }
        return !(entity instanceof Player other) || other.getGameMode() == org.bukkit.GameMode.SURVIVAL
                || other.getGameMode() == org.bukkit.GameMode.ADVENTURE;
    }

    public static List<LivingEntity> foes(Player player, Location center, double radius) {
        List<LivingEntity> found = new ArrayList<>();
        for (Entity entity : center.getWorld().getNearbyEntities(center, radius, radius, radius)) {
            if (foe(player, entity) && entity.getLocation().distanceSquared(center) <= radius * radius) {
                found.add((LivingEntity) entity);
            }
        }
        return found;
    }

    // Everything a box of the given width touches along the player's view, nearest first, stopping at walls.
    public static List<LivingEntity> line(Player player, double range, double width) {
        Location eye = player.getEyeLocation();
        Vector step = eye.getDirection().multiply(0.5);
        Set<LivingEntity> hit = new LinkedHashSet<>();
        Location at = eye.clone();
        for (double travelled = 0; travelled < range; travelled += 0.5) {
            at.add(step);
            if (!at.getBlock().isPassable()) {
                break;
            }
            BoundingBox box = BoundingBox.of(at, width, width, width);
            for (Entity entity : at.getWorld().getNearbyEntities(box)) {
                if (foe(player, entity)) {
                    hit.add((LivingEntity) entity);
                }
            }
        }
        return new ArrayList<>(hit);
    }

    public static LivingEntity first(Player player, double range, double width) {
        List<LivingEntity> hit = line(player, range, width);
        return hit.isEmpty() ? null : hit.getFirst();
    }

    public static Location behind(LivingEntity target) {
        Vector back = target.getLocation().getDirection().setY(0);
        if (back.lengthSquared() < 1.0E-4) {
            back = new Vector(1, 0, 0);
        }
        Location spot = target.getLocation().subtract(back.normalize().multiply(1.6));
        spot.setDirection(target.getLocation().toVector().subtract(spot.toVector()));
        return safe(spot) ? spot : null;
    }

    public static boolean safe(Location spot) {
        Block feet = spot.getBlock();
        return feet.isPassable() && feet.getRelative(0, 1, 0).isPassable() && feet.getType() != Material.LAVA;
    }

    public static void heal(LivingEntity entity, double amount) {
        var max = entity.getAttribute(Attribute.MAX_HEALTH);
        if (!entity.isDead() && amount > 0) {
            entity.setHealth(Math.min(max == null ? 20 : max.getValue(), entity.getHealth() + amount));
        }
    }

    public static boolean solid(Block block) {
        return block.getType().isSolid() && !block.isPassable();
    }
}
