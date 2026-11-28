package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.FluidCollisionMode;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.Tag;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractVillager;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.IronGolem;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Transformation;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import static lineage.px.origin.ClassInfo.skill;

public final class Iceologer extends OriginClass {
    private static final double HEIGHT = 4.5;
    private static final int HOVER_TICKS = 16;

    private final Set<UUID> provoked = new HashSet<>();

    public Iceologer() {
        super(ClassInfo.of("iceologer", "Iceologer", Material.PACKED_ICE)
                .describe("An illager mage from the snowy taiga who drops glaciers on anyone in the way.")
                .homeland(Homeland.surface("Snowy Taiga", Biome.SNOWY_TAIGA))
                .affinity("frostbite", "seeker", "stormbrand")
                .passive("Illagers, ravagers and vexes won't attack you. Powder snow can't freeze you.")
                .weakness("Villagers won't trade with you and iron golems attack you on sight.")
                .ability("Ice Chunk", 10, "Summon a block of ice over the mob you're looking at. It follows them, then crashes down.")
                .branch("Avalanche",
                        skill("heavy_ice", "Heavy Ice", 3, "Ice Chunk deals 2 more damage per rank."),
                        skill("hailstorm", "Hailstorm", 1, "Two more chunks fall around the target."))
                .branch("Permafrost",
                        skill("biting_cold", "Biting Cold", 3, "Crushed mobs stay slowed 1s longer per rank."),
                        skill("frozen_solid", "Frozen Solid", 1, "Crushed mobs are frozen in place for 1.5s."))
                .branch("Illager",
                        skill("chill_aura", "Chill Aura", 3, "Hostile mobs within 2 blocks, +1 per rank, get Slowness I."),
                        skill("winter_ward", "Winter Ward", 1, "Casting Ice Chunk gives you Resistance I for 5s.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.CROSSBOW, "Frost Crossbow", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        Kits.set(kit, Enchantment.QUICK_CHARGE, Kits.scale(profile.level(), 1, 3));
        Kits.set(kit, Enchantment.MULTISHOT, profile.level() >= 20 ? 1 : 0);
        return kit;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        LivingEntity target = aimed(player, 24);
        Location spot;
        if (target != null) {
            spot = target.getLocation();
        } else {
            RayTraceResult hit = player.rayTraceBlocks(24, FluidCollisionMode.NEVER);
            if (hit == null) {
                return false;
            }
            spot = hit.getHitPosition().toLocation(player.getWorld());
        }
        drop(player, spot, target, profile);
        if (profile.rank("hailstorm") > 0) {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            for (int i = 1; i <= 2; i++) {
                Location around = spot.clone().add(random.nextDouble(-2.5, 2.5), 0, random.nextDouble(-2.5, 2.5));
                plugin.getServer().getScheduler().runTaskLater(plugin, () -> drop(player, around, null, profile), 6L * i);
            }
        }
        if (profile.rank("winter_ward") > 0) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 100, 0));
        }
        Fx.sound(player.getLocation(), Sound.ENTITY_ILLUSIONER_CAST_SPELL, 1f, 0.8f);
        return true;
    }

    private void drop(Player player, Location spot, LivingEntity follow, Profile profile) {
        BlockDisplay chunk = spot.getWorld().spawn(spot.clone().add(0, HEIGHT, 0), BlockDisplay.class, display -> {
            display.setBlock(Material.PACKED_ICE.createBlockData());
            display.setTransformation(new Transformation(new Vector3f(-1.25f, 0, -1.25f), new AxisAngle4f(),
                    new Vector3f(2.5f, 1.6f, 2.5f), new AxisAngle4f()));
            display.setTeleportDuration(2);
            display.setPersistent(false);
        });
        Fx.sound(chunk.getLocation(), Sound.BLOCK_GLASS_PLACE, 1f, 0.5f);
        new BukkitRunnable() {
            final Location ground = spot.clone();
            int tick = 0;

            @Override
            public void run() {
                tick++;
                if (!chunk.isValid() || tick > 60) {
                    cancel();
                    chunk.remove();
                    return;
                }
                if (tick <= HOVER_TICKS) {
                    if (follow != null && follow.isValid() && !follow.isDead()) {
                        ground.setX(follow.getLocation().getX());
                        ground.setY(follow.getLocation().getY());
                        ground.setZ(follow.getLocation().getZ());
                        chunk.teleport(ground.clone().add(0, HEIGHT, 0));
                    }
                    if (tick % 4 == 0) {
                        Fx.burst(chunk.getLocation(), Particle.SNOWFLAKE, 6, 1, 0);
                    }
                    return;
                }
                Location now = chunk.getLocation();
                double next = now.getY() - 0.75;
                if (next <= ground.getY()) {
                    cancel();
                    chunk.remove();
                    impact(player, ground, profile);
                    return;
                }
                now.setY(next);
                chunk.teleport(now);
            }
        }.runTaskTimer(plugin, 1L, 1L);
    }

    private void impact(Player player, Location at, Profile profile) {
        Fx.block(at.clone().add(0, 0.5, 0), Material.PACKED_ICE.createBlockData(), 60, 1.2);
        Fx.sound(at, Sound.BLOCK_GLASS_BREAK, 1.5f, 0.6f);
        Fx.sound(at, Sound.ENTITY_PLAYER_HURT_FREEZE, 1f, 0.8f);
        double damage = 6 + 2 * profile.rank("heavy_ice");
        int slow = 40 + 20 * profile.rank("biting_cold");
        boolean solid = profile.rank("frozen_solid") > 0;
        for (LivingEntity target : at.getNearbyLivingEntities(2.5)) {
            if (target == player) {
                continue;
            }
            Damage.deal(target, damage, player.isOnline() ? player : null);
            target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, slow, 1));
            target.setFreezeTicks(Math.min(target.getMaxFreezeTicks() + slow, target.getFreezeTicks() + slow + 40));
            if (solid) {
                target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 30, 9, false, false));
            }
            if (player.isOnline()) {
                xp(player, 2);
            }
        }
    }

    @Override
    public void tick(Player player, Profile profile) {
        int aura = profile.rank("chill_aura");
        if (aura > 0) {
            for (LivingEntity nearby : player.getLocation().getNearbyLivingEntities(2 + aura)) {
                if (nearby instanceof Monster) {
                    nearby.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 30, 0));
                }
            }
        }
        if (player.getGameMode() != GameMode.SURVIVAL && player.getGameMode() != GameMode.ADVENTURE) {
            return;
        }
        for (Entity nearby : player.getNearbyEntities(16, 8, 16)) {
            if (nearby instanceof IronGolem golem && golem.getTarget() == null) {
                golem.setTarget(player);
            }
        }
    }

    private static boolean illagerKin(Entity entity) {
        return Tag.ENTITY_TYPES_RAIDERS.isTagged(entity.getType()) || entity.getType() == EntityType.VEX;
    }

    private static Entity source(Entity damager) {
        return damager instanceof Projectile projectile && projectile.getShooter() instanceof Entity shooter ? shooter : damager;
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (illagerKin(event.getEntity()) && event.getTarget() instanceof Player player && is(player)
                && !provoked.contains(event.getEntity().getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (source(event.getDamager()) instanceof Player player && is(player) && illagerKin(event.getEntity())) {
            provoked.add(event.getEntity().getUniqueId());
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onFreeze(EntityDamageEvent event) {
        if (event.getCause() == EntityDamageEvent.DamageCause.FREEZE && event.getEntity() instanceof Player player && is(player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTrade(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof AbstractVillager villager) || !is(event.getPlayer())) {
            return;
        }
        event.setCancelled(true);
        if (villager instanceof Villager shaking) {
            shaking.shakeHead();
        }
        Fx.sound(villager.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        provoked.remove(event.getEntity().getUniqueId());
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer)) {
            xp(killer, event.getEntity() instanceof Monster ? 6 : 2);
        }
    }
}
