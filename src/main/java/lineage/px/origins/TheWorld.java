package lineage.px.origins;

import arcana.px.util.Cooldowns;
import arcana.px.util.Fx;
import arcana.px.util.Text;
import lineage.px.data.Profile;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import io.papermc.paper.event.player.PlayerArmSwingEvent;
import lineage.px.timestop.TimeStop;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.title.Title;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import static lineage.px.origin.ClassInfo.skill;

public final class TheWorld extends OriginClass {
    private static final int MIN_RADIUS = 20;
    private static final int MAX_RADIUS = 200;
    private static final int MIN_TICKS = 60;
    private static final int MAX_TICKS = 180;
    private static final NamespacedKey KNIFE = new NamespacedKey("lineage", "world_knife");

    private final Cooldowns knives = new Cooldowns();
    private TimeStop timeStop;

    public TheWorld() {
        super(ClassInfo.of("world", "The World", Material.CLOCK)
                .describe("A vampire lord who learned to seize the seconds themselves.")
                .homeland(Homeland.surface("Dark Forest", Biome.DARK_FOREST))
                .affinity("recall", "momentum", "phase_step")
                .passive("Regeneration I at night. Melee hits heal you for 10% of the damage.")
                .weakness("Weakness I in direct sunlight.")
                .ability("Za Warudo", 120, "Stop time. Everything within 20 blocks freezes for 3s, growing to 200 blocks "
                        + "and 9s at max level. Damage you deal lands when time flows again.")
                .branch("Time",
                        skill("chronos", "Chronos", 3, "Za Warudo cooldown -10s per rank."),
                        skill("counterpart", "Counterpart", 1, "You can move for 2s inside another World's stopped time."))
                .branch("Blades",
                        skill("knife_barrage", "Knife Barrage", 3, "Swinging your blade in stopped time throws 1 knife per rank."),
                        skill("road_roller", "Road Roller", 1, "Damage dealt in stopped time lands 25% harder."))
                .branch("Vampire",
                        skill("blood_drain", "Blood Drain", 3, "Melee hits heal another 5% of the damage per rank."),
                        skill("night_lord", "Night Lord", 1, "Strength I at night.")));
    }

    @Override
    public void enable(Plugin plugin) {
        super.enable(plugin);
        timeStop = new TimeStop(plugin);
        plugin.getServer().getPluginManager().registerEvents(timeStop, plugin);
    }

    @Override
    public void disable() {
        timeStop.stopAll();
    }

    @Override
    public void release(Player player) {
        timeStop.end(player);
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.IRON_SWORD, "Vampire's Knife", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        ItemStack tuned = profile.level() >= 20 && kit.getType() == Material.IRON_SWORD ? kit.withType(Material.DIAMOND_SWORD) : kit;
        Kits.set(tuned, Enchantment.SHARPNESS, Kits.scale(profile.level(), 1, 5));
        return tuned;
    }

    @Override
    protected long cooldownMillis(Profile profile) {
        return (baseCooldown() - 10L * profile.rank("chronos")) * 1000L;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        int level = profile.level();
        double radius = MIN_RADIUS + (MAX_RADIUS - MIN_RADIUS) * (level - 1) / 29.0;
        int ticks = MIN_TICKS + (MAX_TICKS - MIN_TICKS) * (level - 1) / 29;
        double multiplier = profile.rank("road_roller") > 0 ? 1.25 : 1.0;
        Location center = player.getLocation();
        TimeStop.Zone zone = timeStop.start(player, radius, ticks, this::grace, multiplier, () -> resume(center, radius));
        if (zone == null) {
            return false;
        }
        Fx.sound(center, Sound.BLOCK_BELL_USE, 2f, 0.5f);
        Fx.sound(center, Sound.BLOCK_BEACON_DEACTIVATE, 2f, 0.6f);
        player.showTitle(Title.title(Component.text("THE WORLD", NamedTextColor.GOLD, TextDecoration.BOLD),
                Text.info("Time has stopped")));
        for (Player frozen : zone.frozenPlayers()) {
            frozen.showTitle(Title.title(Component.text("⏸", NamedTextColor.GRAY), Text.gray("Time has stopped")));
        }
        wave(center, radius);
        new BukkitRunnable() {
            @Override
            public void run() {
                TimeStop.Zone active = timeStop.zone(player);
                if (active == null || !player.isOnline()) {
                    cancel();
                    return;
                }
                player.sendActionBar(Text.plain("⏸ Time stopped · " + String.format("%.1f", active.remaining() / 20.0) + "s",
                        NamedTextColor.GOLD));
            }
        }.runTaskTimer(plugin, 2L, 2L);
        return true;
    }

    private int grace(Player player) {
        return is(player) && rank(player, "counterpart") > 0 ? 40 : 0;
    }

    private void wave(Location center, double radius) {
        double reach = Math.min(radius, 40);
        new BukkitRunnable() {
            int step = 0;

            @Override
            public void run() {
                if (step++ >= 12) {
                    cancel();
                    return;
                }
                double ring = reach * step / 12;
                Fx.ring(center.clone().add(0, 1, 0), ring, Particle.END_ROD, (int) (ring * 6) + 8);
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void resume(Location center, double radius) {
        Fx.sound(center, Sound.BLOCK_BEACON_ACTIVATE, 2f, 1.2f);
        Fx.sound(center, Sound.BLOCK_BELL_RESONATE, 1.5f, 1f);
        for (Player player : center.getWorld().getPlayers()) {
            if (player.getLocation().distanceSquared(center) <= radius * radius) {
                player.showTitle(Title.title(Component.empty(), Text.gray("Time flows again")));
            }
        }
    }

    @Override
    public void tick(Player player, Profile profile) {
        boolean night = !player.getWorld().isDayTime();
        if (night) {
            effect(player, PotionEffectType.REGENERATION, 0);
            if (profile.rank("night_lord") > 0) {
                effect(player, PotionEffectType.STRENGTH, 0);
            }
        }
        if (inSunlight(player)) {
            effect(player, PotionEffectType.WEAKNESS, 0);
        }
    }

    @EventHandler
    public void onSwing(PlayerArmSwingEvent event) {
        Player player = event.getPlayer();
        if (event.getHand() != EquipmentSlot.HAND || timeStop.zone(player) == null || !is(player)
                || !holdingKit(player)) {
            return;
        }
        int count = rank(player, "knife_barrage");
        if (count <= 0 || !knives.tryStart(player.getUniqueId(), 200)) {
            return;
        }
        for (int i = 0; i < count; i++) {
            Vector direction = player.getEyeLocation().getDirection()
                    .rotateAroundY(Math.toRadians((i - (count - 1) / 2.0) * 6));
            Arrow knife = player.launchProjectile(Arrow.class, direction.multiply(2.4));
            knife.setPickupStatus(AbstractArrow.PickupStatus.DISALLOWED);
            knife.setDamage(3);
            knife.getPersistentDataContainer().set(KNIFE, PersistentDataType.BOOLEAN, true);
        }
        Fx.sound(player.getLocation(), Sound.ENTITY_ARROW_SHOOT, 1f, 1.6f);
    }

    @EventHandler
    public void onKnifeLand(ProjectileHitEvent event) {
        if (event.getHitBlock() != null && event.getEntity().getPersistentDataContainer().has(KNIFE)) {
            var knife = event.getEntity();
            plugin.getServer().getScheduler().runTaskLater(plugin, knife::remove, 20L);
        }
    }

    // A knife that hits a frozen mob is held like any other hit, so it's removed instead of bouncing back
    // at its thrower when time resumes.
    @EventHandler(priority = EventPriority.LOWEST)
    public void onKnifeHit(EntityDamageByEntityEvent event) {
        if (!event.getDamager().getPersistentDataContainer().has(KNIFE)) {
            return;
        }
        if (event.getDamager() instanceof Arrow knife && event.getEntity().equals(knife.getShooter())) {
            event.setCancelled(true);
        }
        plugin.getServer().getScheduler().runTask(plugin, event.getDamager()::remove);
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player) || !is(player)) {
            return;
        }
        double heal = event.getFinalDamage() * (0.10 + 0.05 * rank(player, "blood_drain"));
        player.heal(heal);
        if (holdingKit(player)) {
            xp(player, 1);
        }
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer)) {
            xp(killer, event.getEntity() instanceof Monster ? 6 : 2);
        }
    }
}
