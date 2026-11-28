package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.Attributes;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockReceiveGameEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class SculkWarden extends OriginClass {

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        ItemStack tuned = profile.level() >= 20 && kit.getType() == Material.IRON_SWORD ? kit.withType(Material.DIAMOND_SWORD) : kit;
        Kits.set(tuned, Enchantment.SHARPNESS, Kits.scale(profile.level(), 1, 4));
        Kits.set(tuned, Kits.arcana("echo_strike"), profile.level() >= 20 ? 3 : profile.level() >= 10 ? 2 : 1);
        return tuned;
    }

    @Override
    protected void attributes(Player player, Profile profile) {
        Attributes.add(player, Attribute.SNEAKING_SPEED, "warden_muffled", 0.1 * profile.rank("muffled"));
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        double damage = 8 + 2 * profile.rank("resonance");
        boolean dread = profile.rank("dread") > 0;
        List<LivingEntity> struck = shriek(player, damage, dread);
        if (profile.rank("reverberation") > 0) {
            plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                for (LivingEntity target : struck) {
                    if (target.isValid() && !target.isDead()) {
                        Fx.burst(target.getLocation().add(0, 1, 0), Particle.SONIC_BOOM, 1, 0, 0);
                        Damage.deal(target, damage / 2, player);
                    }
                }
            }, 20L);
        }
        return true;
    }

    private List<LivingEntity> shriek(Player player, double damage, boolean dread) {
        Location eye = player.getEyeLocation();
        Vector direction = eye.getDirection().normalize();
        Set<UUID> seen = new HashSet<>();
        List<LivingEntity> struck = new ArrayList<>();
        Fx.sound(eye, Sound.ENTITY_WARDEN_SONIC_BOOM, 1.5f, 1f);
        for (double step = 1; step <= 15; step += 0.5) {
            Location point = eye.clone().add(direction.clone().multiply(step));
            if (point.getBlock().isSolid()) {
                break;
            }
            if (step % 1.5 == 0) {
                Fx.burst(point, Particle.SONIC_BOOM, 1, 0, 0);
            }
            for (LivingEntity target : point.getNearbyLivingEntities(1)) {
                if (target != player && seen.add(target.getUniqueId())) {
                    Damage.deal(target, damage, player);
                    struck.add(target);
                    if (dread) {
                        target.addPotionEffect(new PotionEffect(PotionEffectType.DARKNESS, 100, 0));
                        target.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 100, 0));
                    }
                }
            }
        }
        return struck;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (inSunlight(player)) {
            effect(player, PotionEffectType.SLOWNESS, 0);
        }
        if (profile.rank("shadow") > 0 && player.isSneaking() && player.getLocation().getBlock().getLightLevel() < 5) {
            effect(player, PotionEffectType.INVISIBILITY, 0);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onVibration(BlockReceiveGameEvent event) {
        if (event.getEntity() instanceof Player player && is(player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onEffect(EntityPotionEffectEvent event) {
        if (event.getEntity() instanceof Player player && event.getNewEffect() != null
                && event.getNewEffect().getType() == PotionEffectType.DARKNESS && is(player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer) && event.getEntity() instanceof Monster) {
            xp(killer, underground(killer) ? 7 : 3);
        }
    }
}
