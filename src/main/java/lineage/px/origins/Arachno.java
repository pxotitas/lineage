package lineage.px.origins;

import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Color;
import org.bukkit.FluidCollisionMode;
import org.bukkit.GameMode;
import org.bukkit.Input;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Biome;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Spider;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static lineage.px.origin.ClassInfo.skill;

public final class Arachno extends OriginClass {
    private static final BlockFace[] SIDES = {BlockFace.NORTH, BlockFace.EAST, BlockFace.SOUTH, BlockFace.WEST};
    private static final Color SILK = Color.fromRGB(235, 235, 240);

    private final Set<UUID> snared = new HashSet<>();
    private final Set<UUID> provoked = new HashSet<>();
    private final Map<UUID, Long> zipping = new HashMap<>();

    public Arachno() {
        super(ClassInfo.of("arachno", "Arachno", Material.COBWEB)
                .describe("Raised among the swamp spiders, you climb, bite and spin like one of them.")
                .homeland(Homeland.surface("Swamp", Biome.SWAMP))
                .affinity("grapple", "featherstep", "backstab")
                .passive("Walk into a wall to climb it, sneak to cling. Spiders are friendly and poison can't touch you.")
                .weakness("Bane of Arthropods hurts you like it hurts spiders.")
                .ability("Web Shot", 12, "Snare the mob you're looking at in webs for 3s, or zip to the block you're looking at.")
                .branch("Venom",
                        skill("venom_fangs", "Venom Fangs", 3, "Fang hits poison for 1s per rank."),
                        skill("necrotic_bite", "Necrotic Bite", 1, "Poisoned targets take 30% more damage from your fang."))
                .branch("Silk",
                        skill("strong_silk", "Strong Silk", 3, "Snares last 1s longer per rank."),
                        skill("reel", "Reel", 1, "Snaring a mob also pulls it to you."))
                .branch("Crawler",
                        skill("wall_runner", "Wall Runner", 3, "Climb 20% faster per rank."),
                        skill("eight_eyes", "Eight Eyes", 1, "Night Vision.")));
    }

    @Override
    public void enable(Plugin plugin) {
        super.enable(plugin);
        plugin.getServer().getScheduler().runTaskTimer(plugin, this::climb, 2L, 2L);
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.IRON_SWORD, "Spider Fang", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        ItemStack tuned = profile.level() >= 20 && kit.getType() == Material.IRON_SWORD ? kit.withType(Material.DIAMOND_SWORD) : kit;
        Kits.set(tuned, Enchantment.SHARPNESS, Kits.scale(profile.level(), 1, 4));
        return tuned;
    }

    private void climb() {
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            if (player.isFlying() || player.isGliding() || player.isInsideVehicle()
                    || player.getGameMode() == GameMode.SPECTATOR || !is(player)) {
                continue;
            }
            Input input = player.getCurrentInput();
            Block feet = player.getLocation().getBlock();
            BlockFace facing = player.getFacing();
            boolean ahead = solid(feet.getRelative(facing)) || solid(feet.getRelative(BlockFace.UP).getRelative(facing));
            if (input.isForward() && ahead) {
                Vector velocity = player.getVelocity();
                velocity.setY(0.2 * (1 + 0.2 * rank(player, "wall_runner")));
                player.setVelocity(velocity);
                player.setFallDistance(0);
                if (player.getTicksLived() % 8 == 0) {
                    Fx.sound(player.getLocation(), Sound.ENTITY_SPIDER_STEP, 0.4f, 1.2f);
                }
            } else if (input.isSneak() && !solid(feet.getRelative(BlockFace.DOWN)) && touchingWall(feet)) {
                Vector velocity = player.getVelocity();
                velocity.setY(0);
                player.setVelocity(velocity);
                player.setFallDistance(0);
            }
        }
    }

    private static boolean solid(Block block) {
        return block.getType().isSolid();
    }

    private static boolean touchingWall(Block feet) {
        for (BlockFace side : SIDES) {
            if (solid(feet.getRelative(side)) || solid(feet.getRelative(BlockFace.UP).getRelative(side))) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        LivingEntity target = aimed(player, 24);
        if (target != null) {
            silk(player.getEyeLocation(), target.getLocation().add(0, target.getHeight() / 2, 0));
            snare(player, target, profile);
            return true;
        }
        RayTraceResult hit = player.rayTraceBlocks(32, FluidCollisionMode.NEVER);
        if (hit == null) {
            return false;
        }
        Location to = hit.getHitPosition().toLocation(player.getWorld());
        silk(player.getEyeLocation(), to);
        Vector direction = to.toVector().subtract(player.getEyeLocation().toVector());
        double distance = direction.length();
        Vector velocity = direction.normalize().multiply(Math.min(2.4, 0.6 + distance * 0.08));
        velocity.setY(velocity.getY() + 0.3);
        player.setVelocity(velocity);
        zipping.put(player.getUniqueId(), System.currentTimeMillis() + 3000);
        Fx.sound(player.getLocation(), Sound.BLOCK_WOOL_PLACE, 1f, 1.4f);
        return true;
    }

    private static void silk(Location from, Location to) {
        Vector step = to.toVector().subtract(from.toVector());
        int points = (int) (step.length() * 3);
        step.multiply(1.0 / Math.max(1, points));
        Location point = from.clone();
        for (int i = 0; i < points; i++) {
            Fx.dust(point, SILK, 0.7f, 1, 0);
            point.add(step);
        }
    }

    private void snare(Player player, LivingEntity target, Profile profile) {
        int ticks = 60 + 20 * profile.rank("strong_silk");
        boolean reel = profile.rank("reel") > 0;
        target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, ticks, 9, false, false));
        Fx.sound(target.getLocation(), Sound.ENTITY_SPIDER_AMBIENT, 1f, 1.3f);
        if (reel) {
            Vector pull = player.getLocation().toVector().subtract(target.getLocation().toVector());
            target.setVelocity(pull.normalize().multiply(1.2).setY(0.35));
        }
        if (!snared.add(target.getUniqueId())) {
            return;
        }
        float width = (float) target.getWidth() + 0.4f;
        float height = (float) target.getHeight() + 0.2f;
        BlockDisplay web = target.getWorld().spawn(target.getLocation(), BlockDisplay.class, display -> {
            display.setBlock(Material.COBWEB.createBlockData());
            display.setTransformation(new Transformation(new Vector3f(-width / 2, 0, -width / 2), new AxisAngle4f(),
                    new Vector3f(width, height, width), new AxisAngle4f()));
            display.setTeleportDuration(1);
            display.setPersistent(false);
        });
        new BukkitRunnable() {
            int left = ticks;

            @Override
            public void run() {
                if (left-- <= 0 || !target.isValid() || target.isDead()) {
                    cancel();
                    web.remove();
                    snared.remove(target.getUniqueId());
                    return;
                }
                if (!(reel && ticks - left < 10)) {
                    Vector velocity = target.getVelocity();
                    if (velocity.getY() > 0) {
                        target.setVelocity(velocity.setY(0));
                    }
                }
                web.teleport(target.getLocation());
            }
        }.runTaskTimer(plugin, 1L, 1L);
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (profile.rank("eight_eyes") > 0) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 300, 0, true, false, true));
        }
    }

    private static Entity source(Entity damager) {
        return damager instanceof Projectile projectile && projectile.getShooter() instanceof Entity shooter ? shooter : damager;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player player && is(player) && event.getEntity() instanceof LivingEntity target) {
            if (target instanceof Spider) {
                provoked.add(target.getUniqueId());
            }
            if (holdingKit(player)) {
                if (rank(player, "necrotic_bite") > 0 && target.hasPotionEffect(PotionEffectType.POISON)) {
                    event.setDamage(event.getDamage() * 1.3);
                }
                int venom = rank(player, "venom_fangs");
                if (venom > 0) {
                    target.addPotionEffect(new PotionEffect(PotionEffectType.POISON, 20 * venom, 0));
                }
                xp(player, snared.contains(target.getUniqueId()) ? 2 : 1);
            }
        }
        if (event.getEntity() instanceof Player player && is(player) && source(event.getDamager()) instanceof LivingEntity attacker
                && attacker.getEquipment() != null) {
            int bane = attacker.getEquipment().getItemInMainHand().getEnchantmentLevel(Enchantment.BANE_OF_ARTHROPODS);
            if (bane > 0 && event.getDamager() == attacker) {
                event.setDamage(event.getDamage() + 2.5 * bane);
                player.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 20 + 10 * bane, 3));
            }
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onFall(EntityDamageEvent event) {
        if (event.getCause() == EntityDamageEvent.DamageCause.FALL && event.getEntity() instanceof Player player
                && zipping.getOrDefault(player.getUniqueId(), 0L) > System.currentTimeMillis()) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onEffect(EntityPotionEffectEvent event) {
        if (event.getEntity() instanceof Player player && event.getNewEffect() != null
                && event.getNewEffect().getType() == PotionEffectType.POISON && is(player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (event.getEntity() instanceof Spider && event.getTarget() instanceof Player player && is(player)
                && !provoked.contains(event.getEntity().getUniqueId())) {
            event.setCancelled(true);
        }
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
