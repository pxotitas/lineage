package lineage.px.script.actions;

import arcana.px.util.Damage;
import com.google.gson.JsonObject;
import lineage.px.content.Json;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Villager;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.scheduler.BukkitRunnable;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

public final class WorldActions {
    private WorldActions() {
    }

    public static final class TemporaryWall implements Action {
        @Override
        public boolean run(ScriptContext context, JsonObject args) {
            Player player = context.player();
            Vector forward = player.getLocation().getDirection().setY(0);
            if (forward.lengthSquared() < 1.0E-5) return false;
            forward.normalize();
            Vector side = new Vector(-forward.getZ(), 0, forward.getX());
            double distance = context.num(args, "distance", 2);
            int width = Math.max(1, Math.min(9, (int) context.num(args, "width", 5)));
            int height = Math.max(1, Math.min(5, (int) context.num(args, "height", 3)));
            Location center = player.getLocation().add(forward.multiply(distance));
            List<BlockState> originals = new ArrayList<>();
            for (int x = -(width / 2); x <= width / 2; x++) {
                for (int y = 0; y < height; y++) {
                    Block block = center.clone().add(side.clone().multiply(x)).add(0, y, 0).getBlock();
                    if (!block.isPassable() || block.isLiquid()) continue;
                    originals.add(block.getState());
                    block.setType(Material.PACKED_ICE, false);
                }
            }
            if (originals.isEmpty()) return false;
            long ticks = Math.max(20, Math.round(context.num(args, "seconds", 5) * 20));
            Bukkit.getScheduler().runTaskLater(context.origin().pluginRef(), () -> {
                for (BlockState state : originals) {
                    if (state.getBlock().getType() == Material.PACKED_ICE) state.update(true, false);
                }
            }, ticks);
            return true;
        }
    }

    public static final class TemporaryWeb implements Action {
        @Override
        public boolean run(ScriptContext context, JsonObject args) {
            Location point = context.aimedPoint(args);
            if (point == null) return false;
            Block center = point.getBlock();
            if (!center.isPassable()) center = center.getRelative(0, 1, 0);
            int radius = Math.max(0, Math.min(2, (int) context.num(args, "radius", 0)));
            List<BlockState> originals = new ArrayList<>();
            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    Block part = center.getRelative(x, 0, z);
                    if (!part.isPassable()) continue;
                    originals.add(part.getState());
                    part.setType(Material.COBWEB, false);
                }
            }
            if (originals.isEmpty()) return false;
            long ticks = Math.max(20, Math.round(context.num(args, "seconds", 5) * 20));
            Bukkit.getScheduler().runTaskLater(context.origin().pluginRef(), () -> {
                for (BlockState original : originals) {
                    if (original.getBlock().getType() == Material.COBWEB) original.update(true, false);
                }
            }, ticks);
            return true;
        }
    }

    public static final class OreSense implements Action {
        @Override
        public boolean run(ScriptContext context, JsonObject args) {
            Player player = context.player();
            int radius = Math.max(1, Math.min(16, (int) context.num(args, "radius", 8)));
            int limit = Math.max(1, Math.min(100, (int) context.num(args, "limit", 40)));
            int duration = Math.max(1, (int) Math.round(context.num(args, "seconds", 6) * 20));
            BlockData glow = Material.GLOWSTONE.createBlockData();
            List<Location> changed = new ArrayList<>();
            Location at = player.getLocation();
            for (int x = -radius; x <= radius && changed.size() < limit; x++) {
                for (int y = -radius; y <= radius && changed.size() < limit; y++) {
                    for (int z = -radius; z <= radius && changed.size() < limit; z++) {
                        Block block = at.getWorld().getBlockAt(at.getBlockX() + x, at.getBlockY() + y, at.getBlockZ() + z);
                        String name = block.getType().name();
                        if (name.endsWith("_ORE") || block.getType() == Material.ANCIENT_DEBRIS) {
                            Location location = block.getLocation();
                            player.sendBlockChange(location, glow);
                            changed.add(location);
                        }
                    }
                }
            }
            if (changed.isEmpty()) return false;
            Bukkit.getScheduler().runTaskLater(context.origin().pluginRef(), () -> {
                if (!player.isOnline()) return;
                for (Location location : changed) {
                    player.sendBlockChange(location, location.getBlock().getBlockData());
                }
            }, duration);
            return true;
        }
    }

    public static final class Decoy implements Action {
        @Override
        public boolean run(ScriptContext context, JsonObject args) {
            Location at = context.player().getLocation();
            int count = Math.max(1, Math.min(4, (int) context.num(args, "count", 1)));
            long ticks = Math.max(20, Math.round(context.num(args, "seconds", 5) * 20));
            for (int i = 0; i < count; i++) {
                Villager decoy = at.getWorld().spawn(at, Villager.class, entity -> {
                    entity.setInvulnerable(true);
                    entity.setSilent(true);
                    entity.setAI(false);
                    entity.setPersistent(false);
                    entity.customName(net.kyori.adventure.text.Component.text("Mirage"));
                    entity.setCustomNameVisible(false);
                });
                decoy.getScheduler().runDelayed(context.origin().pluginRef(), task -> decoy.remove(), null, ticks);
            }
            return true;
        }
    }


    public static final class RoadRoller implements Action {
        private static final int HEIGHT = 9;
        private static final int HOVER_TICKS = 8;
        private static final int FALL_TICKS = 18;
        private static final int DRUM_FACETS = 12;
        private static final double DRUM_RADIUS = 0.66;

        private record Part(ItemDisplay display, Material material, float x, float y, float z,
                            float sx, float sy, float sz, boolean drum, float angle,
                            float drumZ, float radius, float tangent, float thickness) {}

        @Override
        public boolean run(ScriptContext context, JsonObject args) {
            Player player = context.player();
            Location impact = context.aimedPoint(args);
            if (impact == null) return false;

            double radius = Math.max(1, Math.min(16, context.num(args, "radius", 7)));
            double damage = Math.max(0, context.num(args, "damage", 12));
            double power = Math.max(0, context.num(args, "power", 1.5));
            Vector forward = player.getLocation().getDirection().setY(0);
            if (forward.lengthSquared() < 1.0E-5) return false;
            forward.normalize();
            Vector right = new Vector(0, 1, 0).crossProduct(forward).normalize();
            Location modelCenter = impact.clone().add(0, HEIGHT + DRUM_RADIUS, 0);
            List<Part> parts = buildModel(modelCenter, right, forward);

            player.setVelocity(player.getVelocity().setY(Math.max(0.75, player.getVelocity().getY())));
            player.getWorld().playSound(player.getLocation(), Sound.ENTITY_IRON_GOLEM_ATTACK, 1.2f, 0.65f);
            new BukkitRunnable() {
                int tick;
                @Override
                public void run() {
                    if (!player.isOnline() || parts.stream().anyMatch(part -> !part.display().isValid())
                            || tick >= HOVER_TICKS + FALL_TICKS) {
                        removeModel(parts);
                        cancel();
                        return;
                    }
                    tick++;
                    double drop = tick <= HOVER_TICKS ? 0
                            : (tick - HOVER_TICKS) * (HEIGHT / (double) FALL_TICKS);
                    Location center = modelCenter.clone().subtract(0, drop, 0);
                    double spin = Math.max(0, tick - HOVER_TICKS) * 0.20;
                    animateModel(parts, center, right, forward, spin);
                    if (tick == HOVER_TICKS) {
                        player.getWorld().playSound(impact, Sound.BLOCK_ANVIL_LAND, 1.5f, 0.7f);
                        player.getWorld().playSound(impact, Sound.BLOCK_PISTON_EXTEND, 1.1f, 0.55f);
                    }
                    if (tick > HOVER_TICKS && tick % 2 == 0) {
                        player.getWorld().spawnParticle(Particle.CLOUD, center.clone().subtract(0, 0.55, 0),
                                10, 1.25, 0.15, 1.25, 0.025);
                    }
                    if (tick >= HOVER_TICKS + FALL_TICKS) {
                        removeModel(parts);
                        cancel();
                        impactEffect(player, impact);
                        hit(player, impact, radius, damage, power, Json.bool(args, "players", false));
                    }
                }
            }.runTaskTimer(context.origin().pluginRef(), 1L, 1L);
            return true;
        }

        private static List<Part> buildModel(Location center, Vector right, Vector forward) {
            List<Part> parts = new ArrayList<>();
            // Lower chassis and the two-piece engine hood.
            addBox(parts, center, right, forward, Material.BLACK_CONCRETE, 0, 0.36f, 0,
                    2.25f, 0.34f, 2.35f);
            addBox(parts, center, right, forward, Material.YELLOW_TERRACOTTA, 0, 0.93f, -0.38f,
                    1.82f, 0.82f, 1.42f);
            addBox(parts, center, right, forward, Material.YELLOW_CONCRETE, 0, 0.91f, 0.62f,
                    1.72f, 0.68f, 0.88f);
            addBox(parts, center, right, forward, Material.YELLOW_TERRACOTTA, 0, 1.48f, -0.48f,
                    1.28f, 0.16f, 0.95f);
            addBox(parts, center, right, forward, Material.BLACK_CONCRETE, 0, 1.22f, -0.55f,
                    0.72f, 0.42f, 0.52f);
            // Canopy, supports, exhaust, beacon and lamps.
            addBox(parts, center, right, forward, Material.BLACK_CONCRETE, 0, 1.92f, -0.42f,
                    1.55f, 0.12f, 1.12f);
            for (float x : new float[]{-0.66f, 0.66f}) {
                addBox(parts, center, right, forward, Material.BLACK_CONCRETE, x, 1.62f, -0.78f,
                        0.10f, 0.62f, 0.10f);
                addBox(parts, center, right, forward, Material.BLACK_CONCRETE, x, 1.62f, -0.05f,
                        0.10f, 0.62f, 0.10f);
                addBox(parts, center, right, forward, Material.YELLOW_CONCRETE, x * 1.1f, 0.98f, 1.08f,
                        0.22f, 0.18f, 0.10f);
                addBox(parts, center, right, forward, Material.LIGHT_GRAY_CONCRETE, x * 1.1f, 0.98f, 1.15f,
                        0.13f, 0.12f, 0.06f);
            }
            addBox(parts, center, right, forward, Material.BLACK_CONCRETE, 0.70f, 1.36f, -0.30f,
                    0.12f, 0.42f, 0.12f);
            addBox(parts, center, right, forward, Material.LIGHT_GRAY_CONCRETE, 0.70f, 1.61f, -0.30f,
                    0.14f, 0.12f, 0.14f);
            addBox(parts, center, right, forward, Material.YELLOW_STAINED_GLASS, 0, 2.05f, -0.42f,
                    0.18f, 0.16f, 0.18f);
            // Side rails and orange drum forks.
            for (float x : new float[]{-1.08f, 1.08f}) {
                addBox(parts, center, right, forward, Material.YELLOW_CONCRETE, x, 0.38f, 0.90f,
                        0.18f, 0.42f, 0.88f);
                addBox(parts, center, right, forward, Material.YELLOW_TERRACOTTA, x, 0.38f, -0.90f,
                        0.18f, 0.42f, 0.88f);
                addBox(parts, center, right, forward, Material.BLACK_CONCRETE, x, 0.28f, 0,
                        0.12f, 0.18f, 2.0f);
            }
            // Two steel drums made from twelve independently rotatable facets each.
            addDrum(parts, center, right, forward, 1.16f);
            addDrum(parts, center, right, forward, -1.16f);
            return parts;
        }

        private static void addDrum(List<Part> parts, Location center, Vector right, Vector forward, float z) {
            float tangent = (float) (2 * DRUM_RADIUS * Math.tan(Math.PI / DRUM_FACETS) * 1.03);
            for (int i = 0; i < DRUM_FACETS; i++) {
                float angle = (float) (2 * Math.PI * i / DRUM_FACETS);
                addDrumFacet(parts, center, right, forward, z, angle, tangent);
            }
            // Axle caps on both ends make the steel drums read as a single roller.
            for (float x : new float[]{-1.27f, 1.27f}) {
                addBox(parts, center, right, forward, Material.IRON_BLOCK, x, 0, z,
                        0.16f, 0.40f, 0.40f);
            }
        }

        private static void addDrumFacet(List<Part> parts, Location center, Vector right, Vector forward,
                                         float z, float angle, float tangent) {
            Location at = center.clone().add(forward.clone().multiply(z + DRUM_RADIUS * Math.sin(angle)))
                    .add(0, (float) (DRUM_RADIUS * Math.cos(angle)), 0);
            ItemDisplay display = spawnItem(at, Material.IRON_BLOCK, 2.52f, tangent, 0.36f);
            parts.add(new Part(display, Material.IRON_BLOCK, 0, 0, 0, 2.52f, tangent, 0.36f,
                    true, angle, z, (float) DRUM_RADIUS, tangent, 0.36f));
        }

        private static void addBox(List<Part> parts, Location center, Vector right, Vector forward,
                                   Material material, float x, float y, float z,
                                   float sx, float sy, float sz) {
            Location at = center.clone().add(right.clone().multiply(x))
                    .add(0, y, 0).add(forward.clone().multiply(z));
            ItemDisplay display = spawnItem(at, material, sx, sy, sz);
            parts.add(new Part(display, material, x, y, z, sx, sy, sz,
                    false, 0, 0, 0, 0, 0));
        }

        private static ItemDisplay spawnItem(Location at, Material material, float sx, float sy, float sz) {
            return at.getWorld().spawn(at, ItemDisplay.class, display -> {
                display.setItemStack(new org.bukkit.inventory.ItemStack(material));
                display.setItemDisplayTransform(ItemDisplay.ItemDisplayTransform.FIXED);
                display.setTransformation(new Transformation(new Vector3f(), new AxisAngle4f(),
                        new Vector3f(sx, sy, sz), new AxisAngle4f()));
                display.setInterpolationDelay(0);
                display.setInterpolationDuration(1);
                display.setTeleportDuration(1);
                display.setShadowRadius(0);
                display.setViewRange(2.0f);
                display.setPersistent(false);
                display.setInvulnerable(true);
            });
        }

        private static void animateModel(List<Part> parts, Location center, Vector right,
                                         Vector forward, double spin) {
            Quaternionf yaw = new Quaternionf().rotationTo(new Vector3f(0, 0, 1),
                    new Vector3f((float) forward.getX(), 0, (float) forward.getZ()));
            for (Part part : parts) {
                Location at;
                Quaternionf rotation = new Quaternionf(yaw);
                if (part.drum()) {
                    double angle = part.angle() + spin;
                    at = center.clone().add(forward.clone().multiply(part.drumZ() + part.radius() * Math.sin(angle)))
                            .add(0, part.radius() * Math.cos(angle), 0);
                    rotation.rotateX((float) (-Math.PI / 2 + angle));
                } else {
                    at = center.clone().add(right.clone().multiply(part.x()))
                            .add(0, part.y(), 0).add(forward.clone().multiply(part.z()));
                }
                part.display().teleport(at);
                part.display().setTransformation(new Transformation(new Vector3f(), rotation,
                        new Vector3f(part.sx(), part.sy(), part.sz()), new Quaternionf()));
            }
        }

        private static void removeModel(List<Part> parts) {
            for (Part part : parts) part.display().remove();
        }

        private static void impactEffect(Player player, Location at) {
            at.getWorld().spawnParticle(Particle.EXPLOSION, at, 3, 0.65, 0.25, 0.65, 0);
            at.getWorld().spawnParticle(Particle.BLOCK, at, 90, 1.6, 0.35, 1.6,
                    Material.GOLD_BLOCK.createBlockData());
            at.getWorld().spawnParticle(Particle.CLOUD, at, 45, 1.7, 0.25, 1.7, 0.08);
            at.getWorld().playSound(at, Sound.ENTITY_GENERIC_EXPLODE, 1.8f, 0.65f);
            at.getWorld().playSound(at, Sound.BLOCK_ANVIL_LAND, 1.5f, 0.8f);
        }

        private static void hit(Player player, Location at, double radius,
                                double damage, double power, boolean players) {
            for (LivingEntity target : at.getNearbyLivingEntities(radius)) {
                if (target.equals(player) || target.isDead()) continue;
                if (target instanceof Player && !players) continue;
                if (target instanceof Tameable pet && player.equals(pet.getOwner())) continue;
                Damage.deal(target, damage, player);
                Vector away = target.getLocation().toVector().subtract(at.toVector());
                if (away.lengthSquared() < 1.0E-4) away = player.getLocation().getDirection();
                away.setY(0).normalize().multiply(power).setY(0.55);
                target.setVelocity(away);
            }
        }
    }

    public static final class RecallMount implements Action {
        @Override
        public boolean run(ScriptContext context, JsonObject args) {
            Player player = context.player();
            int wanted = Math.max(1, Math.min(4, (int) context.num(args, "count", 1)));
            int recalled = 0;
            for (var world : Bukkit.getWorlds()) {
                for (Entity entity : world.getEntities()) {
                    if (entity.getType() != EntityType.HORSE || !(entity instanceof Tameable tameable)
                            || !player.equals(tameable.getOwner())) {
                        continue;
                    }
                    if (entity.teleport(player.getLocation().add(1 + recalled, 0, 0))) {
                        entity.setVelocity(new Vector());
                        if (entity instanceof org.bukkit.entity.Damageable damageable
                                && entity instanceof org.bukkit.attribute.Attributable attributable) {
                            var max = attributable.getAttribute(org.bukkit.attribute.Attribute.MAX_HEALTH);
                            if (max != null) {
                                damageable.setHealth(Math.min(max.getValue(),
                                        damageable.getHealth() + context.num(args, "heal", 4)));
                            }
                        }
                        recalled++;
                        if (recalled >= wanted) return true;
                    }
                }
            }
            return recalled > 0;
        }
    }
}
