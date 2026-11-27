package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;


import static lineage.px.origin.ClassInfo.skill;

public final class Nomad extends OriginClass {
    private static final Color SAND = Color.fromRGB(219, 196, 140);

    public Nomad() {
        super(ClassInfo.of("nomad", "Nomad", Material.SAND)
                .describe("A wanderer of the dunes who never runs out of road.")
                .homeland(Homeland.surface("Desert", Biome.DESERT))
                .affinity("ricochet", "seeker", "featherstep")
                .passive("Heat and fire deal half damage. Husks leave you alone.")
                .weakness("Slowness I in cold biomes.")
                .ability("Sandstorm", 20, "Raise a sandstorm around you that blinds and slows mobs for 4s.")
                .branch("Sand",
                        skill("dune_reach", "Dune Reach", 3, "Sandstorm radius +1 per rank."),
                        skill("scouring", "Scouring Wind", 1, "Sandstorm deals 1 damage every second."))
                .branch("Sun",
                        skill("sunstride", "Sunstride", 1, "Speed I while standing in daylight."),
                        skill("sun_blessed", "Sun Blessed", 1, "Slow regeneration while in daylight."))
                .branch("Mirage",
                        skill("vanish", "Vanish", 3, "Sandstorm makes you invisible for 2s + 1s per rank."),
                        skill("ambush", "Ambush", 1, "Arrows shot while invisible deal +30% damage.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.BOW, "Dune Bow", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        Kits.set(kit, Enchantment.POWER, Kits.scale(profile.level(), 1, 5));
        Kits.set(kit, Enchantment.INFINITY, profile.level() >= 10 ? 1 : 0);
        return kit;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        double radius = 5 + profile.rank("dune_reach");
        boolean scour = profile.rank("scouring") > 0;
        int vanish = profile.rank("vanish");
        if (vanish > 0) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, (2 + vanish) * 20, 0, false, false, true));
        }
        Fx.sound(player.getLocation(), Sound.ITEM_BRUSH_BRUSHING_SAND, 1.5f, 0.5f);
        new BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (ticks++ >= 80 || !player.isOnline()) {
                    cancel();
                    return;
                }
                Location center = player.getLocation().add(0, 1, 0);
                for (int i = 0; i < 6; i++) {
                    double angle = ticks * 0.35 + i;
                    double r = radius * ((ticks + i * 7) % 20) / 20.0;
                    Fx.dust(center.clone().add(Math.cos(angle) * r, (i % 3) * 0.6 - 0.6, Math.sin(angle) * r), SAND, 1.6f, 2, 0.2);
                }
                if (ticks % 10 != 0) {
                    return;
                }
                for (LivingEntity target : center.getNearbyLivingEntities(radius)) {
                    if (target == player || target instanceof Player) {
                        continue;
                    }
                    target.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 30, 0));
                    target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 30, 1));
                    if (scour && ticks % 20 == 0) {
                        Damage.deal(target, 1, player);
                    }
                }
            }
        }.runTaskTimer(plugin, 1L, 1L);
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (player.getLocation().getBlock().getTemperature() < 0.15) {
            effect(player, PotionEffectType.SLOWNESS, 0);
        }
        if (inSunlight(player)) {
            if (profile.rank("sunstride") > 0) {
                effect(player, PotionEffectType.SPEED, 0);
            }
            if (profile.rank("sun_blessed") > 0 && player.getTicksLived() % 80 < 20) {
                player.heal(1);
            }
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onHeat(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player player && heat(event) && is(player)) {
            event.setDamage(event.getDamage() * 0.5);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (event.getEntityType() == EntityType.HUSK && event.getTarget() instanceof Player player && is(player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onArrow(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof AbstractArrow arrow) || !(arrow.getShooter() instanceof Player player)
                || !is(player) || !(event.getEntity() instanceof LivingEntity)) {
            return;
        }
        if (rank(player, "ambush") > 0 && player.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
            event.setDamage(event.getDamage() * 1.3);
        }
        xp(player, 2);
    }
}
