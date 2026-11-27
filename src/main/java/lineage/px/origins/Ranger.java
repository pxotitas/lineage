package lineage.px.origins;

import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wolf;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityExhaustionEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

import static lineage.px.origin.ClassInfo.skill;

public final class Ranger extends OriginClass {
    private static final Set<Biome> WOODS = Set.of(Biome.TAIGA, Biome.SNOWY_TAIGA, Biome.OLD_GROWTH_PINE_TAIGA,
            Biome.OLD_GROWTH_SPRUCE_TAIGA, Biome.FOREST, Biome.BIRCH_FOREST, Biome.OLD_GROWTH_BIRCH_FOREST,
            Biome.DARK_FOREST, Biome.FLOWER_FOREST, Biome.GROVE, Biome.WINDSWEPT_FOREST);
    private static final Set<Material> HEAVY = Set.of(Material.IRON_CHESTPLATE, Material.DIAMOND_CHESTPLATE,
            Material.NETHERITE_CHESTPLATE);

    public Ranger() {
        super(ClassInfo.of("ranger", "Ranger", Material.CROSSBOW)
                .describe("A hunter of the taiga who never walks alone.")
                .homeland(Homeland.surface("Taiga", Biome.TAIGA, Biome.OLD_GROWTH_SPRUCE_TAIGA, Biome.OLD_GROWTH_PINE_TAIGA))
                .affinity("ricochet", "seeker", "frostbite")
                .passive("Speed I in forests. Starts with a tamed wolf.")
                .weakness("Slowness I while wearing an iron, diamond or netherite chestplate.")
                .ability("Volley", 12, "Fire a fan of arrows in front of you.")
                .branch("Archery",
                        skill("steady_aim", "Steady Aim", 3, "+10% arrow damage per rank."),
                        skill("barrage", "Barrage", 1, "Volley fires 3 more arrows."))
                .branch("Pack",
                        skill("pack_bond", "Pack Bond", 3, "Your wolves near you get Regeneration, and Strength at rank 3."),
                        skill("call_of_the_pack", "Call of the Pack", 1, "Volley sends your wolves after the nearest hostile mob."))
                .branch("Survival",
                        skill("forager", "Forager", 3, "You get hungry 15% slower per rank."),
                        skill("night_eyes", "Night Eyes", 1, "Night Vision at night.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.CROSSBOW, "Ranger's Crossbow", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        Kits.set(kit, Enchantment.QUICK_CHARGE, Kits.scale(profile.level(), 1, 3));
        Kits.set(kit, Kits.arcana("ricochet"), profile.level() >= 20 ? 3 : profile.level() >= 10 ? 2 : 1);
        return kit;
    }

    @Override
    public void welcome(Player player) {
        player.getWorld().spawn(player.getLocation(), Wolf.class, wolf -> {
            wolf.setOwner(player);
            wolf.setTamed(true);
        });
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        int arrows = 5 + (profile.rank("barrage") > 0 ? 3 : 0);
        Location eye = player.getEyeLocation();
        Vector forward = eye.getDirection().normalize();
        for (int i = 0; i < arrows; i++) {
            double offset = Math.toRadians((i - (arrows - 1) / 2.0) * 7);
            Vector direction = forward.clone().rotateAroundY(offset);
            Arrow arrow = player.launchProjectile(Arrow.class, direction.multiply(2.6));
            arrow.setPickupStatus(AbstractArrow.PickupStatus.DISALLOWED);
            arrow.setDamage(4);
        }
        Fx.sound(eye, Sound.ITEM_CROSSBOW_SHOOT, 1.2f, 0.8f);
        Fx.burst(eye.clone().add(forward), Particle.CRIT, 15, 0.4, 0.2);
        if (profile.rank("call_of_the_pack") > 0) {
            player.getLocation().getNearbyLivingEntities(16).stream()
                    .filter(entity -> entity instanceof Monster)
                    .min(Comparator.comparingDouble(entity -> entity.getLocation().distanceSquared(player.getLocation())))
                    .ifPresent(target -> wolves(player).forEach(wolf -> wolf.setTarget(target)));
        }
        return true;
    }

    private List<Wolf> wolves(Player player) {
        return player.getLocation().getNearbyEntitiesByType(Wolf.class, 16).stream()
                .filter(wolf -> player.equals(wolf.getOwner()))
                .toList();
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (inBiome(player, WOODS)) {
            effect(player, PotionEffectType.SPEED, 0);
        }
        ItemStack chest = player.getInventory().getChestplate();
        if (chest != null && HEAVY.contains(chest.getType())) {
            effect(player, PotionEffectType.SLOWNESS, 0);
        }
        if (profile.rank("night_eyes") > 0 && !player.getWorld().isDayTime()) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 300, 0, true, false, true));
        }
        int bond = profile.rank("pack_bond");
        if (bond > 0) {
            for (Wolf wolf : wolves(player)) {
                wolf.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 60, 0, true, false));
                if (bond >= 3) {
                    wolf.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 60, 0, true, false));
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onArrow(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof AbstractArrow arrow) || !(arrow.getShooter() instanceof Player player)
                || !is(player) || !(event.getEntity() instanceof LivingEntity)) {
            return;
        }
        event.setDamage(event.getDamage() * (1 + 0.1 * rank(player, "steady_aim")));
        xp(player, 2);
    }

    @EventHandler(ignoreCancelled = true)
    public void onExhaust(EntityExhaustionEvent event) {
        if (event.getEntity() instanceof Player player && is(player)) {
            event.setExhaustion(event.getExhaustion() * (1 - 0.15f * rank(player, "forager")));
        }
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer) && event.getEntity() instanceof Monster) {
            xp(killer, 6);
        }
    }
}
