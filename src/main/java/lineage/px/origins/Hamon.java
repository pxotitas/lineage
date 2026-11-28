package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import lineage.px.origin.Powers;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.Tag;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class Hamon extends OriginClass {
    private static final Color SUN = Color.fromRGB(255, 210, 60);
    private final Map<UUID, Double> energy = new HashMap<>();
    private final Map<UUID, BossBar> bars = new HashMap<>();

    public Hamon() {
        ability("hamon_breathing", this::breathe);
        ability("zoom_punch", this::zoom);
    }

    private double energy(Player player) {
        return energy.getOrDefault(player.getUniqueId(), 0.0);
    }

    private double max(Player player) {
        return param(player, "max_energy", 100);
    }

    private void energy(Player player, double value) {
        double clamped = Math.max(0, Math.min(max(player), value));
        energy.put(player.getUniqueId(), clamped);
        BossBar bar = bars.computeIfAbsent(player.getUniqueId(), id -> {
            BossBar created = BossBar.bossBar(Component.text("Hamon", NamedTextColor.GOLD), 0, BossBar.Color.YELLOW, BossBar.Overlay.NOTCHED_10);
            player.showBossBar(created);
            return created;
        });
        bar.progress((float) (clamped / max(player)));
    }

    // Spends up to "cost" energy and returns how much of it was there, 0..1.
    private double spend(Player player, double cost) {
        double have = energy(player);
        double used = Math.min(have, cost);
        energy(player, have - used);
        return cost <= 0 ? 1 : used / cost;
    }

    // Sunlight Yellow Overdrive: a punch of sunlight, twice as strong against the undead.
    @Override
    protected boolean cast(Player player, Profile profile) {
        LivingEntity target = Powers.first(player, 4.5, 0.6);
        if (target == null) {
            return false;
        }
        double charge = spend(player, param(player, "overdrive.cost", 30));
        double damage = param(player, "overdrive.damage", 6) * (0.6 + 0.8 * charge);
        boolean undead = Tag.ENTITY_TYPES_UNDEAD.isTagged(target.getType());
        if (undead) {
            damage *= param(player, "overdrive.undead", 2);
            target.setFireTicks(80);
        }
        Damage.deal(target, damage, player);
        Location at = target.getLocation().add(0, target.getHeight() / 2, 0);
        Fx.dust(at, SUN, 1.8f, 30, 0.4);
        Fx.burst(at, Particle.ELECTRIC_SPARK, 25, 0.4, 0.2);
        Fx.sound(at, Sound.ENTITY_BLAZE_HURT, 1f, 1.6f);
        Fx.sound(at, Sound.ENTITY_PLAYER_ATTACK_KNOCKBACK, 1f, 0.8f);
        return true;
    }

    // Hamon Breathing: stand still to breathe; every half second fills the bar and heals.
    private boolean breathe(Player player, Profile profile) {
        Location start = player.getLocation();
        int pulses = (int) Math.round(param(player, "hamon_breathing.duration", 4) * 2);
        double gain = param(player, "hamon_breathing.gain", 10);
        double heal = param(player, "hamon_breathing.heal", 1);
        Fx.sound(start, Sound.ENTITY_PLAYER_BREATH, 1f, 1f);
        new BukkitRunnable() {
            int left = pulses;

            @Override
            public void run() {
                if (left-- <= 0 || !player.isOnline() || player.isDead()
                        || player.getLocation().distanceSquared(start) > 0.5 || player.isInWater()) {
                    cancel();
                    return;
                }
                energy(player, energy(player) + gain);
                Powers.heal(player, heal);
                Fx.dustRing(player.getLocation().add(0, 1, 0), 0.8, SUN, 1f, 12);
                Fx.sound(player.getLocation(), Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0.6f, 1.8f);
            }
        }.runTaskTimer(plugin, 0L, 10L);
        return true;
    }

    // Zoom Punch: dislocate the arm to hit something 6 blocks away.
    private boolean zoom(Player player, Profile profile) {
        LivingEntity target = Powers.first(player, param(player, "zoom_punch.range", 6), 0.7);
        if (target == null) {
            return false;
        }
        double charge = spend(player, param(player, "zoom_punch.cost", 15));
        Fx.line(player.getEyeLocation(), target.getEyeLocation(), Particle.ELECTRIC_SPARK, 0.3);
        Damage.deal(target, param(player, "zoom_punch.damage", 5) * (0.7 + 0.6 * charge), player);
        target.setVelocity(player.getLocation().getDirection().multiply(0.9).setY(0.3));
        Fx.sound(target.getLocation(), Sound.ENTITY_PLAYER_ATTACK_STRONG, 1f, 1.2f);
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        energy(player, energy(player) + param(player, "energy_regen", inSunlight(player) ? 3 : 1));
        if (player.isInWater()) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 40, 0, true, false));
        }
    }

    private void hide(Player player) {
        BossBar bar = bars.remove(player.getUniqueId());
        if (bar != null) {
            player.hideBossBar(bar);
        }
        energy.remove(player.getUniqueId());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        hide(event.getPlayer());
    }

    @Override
    public void release(Player player) {
        hide(player);
    }

    @Override
    public void disable() {
        for (UUID id : Map.copyOf(bars).keySet()) {
            Player player = plugin.getServer().getPlayer(id);
            if (player != null) {
                hide(player);
            }
        }
    }
}
