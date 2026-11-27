package lineage.px.origins;

import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static lineage.px.origin.ClassInfo.skill;

public final class PaleWatcher extends OriginClass {
    private final Map<UUID, UUID> marks = new HashMap<>();
    private final Map<UUID, Long> markEnds = new HashMap<>();

    public PaleWatcher() {
        super(ClassInfo.of("pale_watcher", "Pale Watcher", Material.PALE_OAK_SAPLING)
                .describe("A watcher of the pale garden. You see best when the world is dark.")
                .homeland(Homeland.surface("Pale Garden", Biome.PALE_GARDEN))
                .affinity("backstab", "abyssal_sight", "amber")
                .passive("Strength I at night. Creakings leave you alone. Your blade grows from wood to netherite.")
                .weakness("Weakness I outdoors during the day.")
                .ability("Watchful Eye", 12, "Mark the mob you're looking at. It glows and takes more damage from you.")
                .branch("Vigil",
                        skill("night_hunter", "Night Hunter", 3, "+5% damage per rank at night."),
                        skill("pale_sight", "Pale Sight", 1, "Night Vision at night."))
                .branch("Roots",
                        skill("grasping", "Grasping Roots", 3, "Hitting your mark slows it for 1s per rank."),
                        skill("bind", "Bind", 1, "Marking a mob also roots it for 2s."))
                .branch("Eye",
                        skill("long_gaze", "Long Gaze", 3, "The mark lasts 3s longer per rank."),
                        skill("piercing_gaze", "Piercing Gaze", 1, "Your mark takes another +25% damage.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.WOODEN_SWORD, "Pale Blade", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        int level = profile.level();
        Material type = level >= 28 ? Material.NETHERITE_SWORD : level >= 20 ? Material.DIAMOND_SWORD
                : level >= 12 ? Material.IRON_SWORD : level >= 5 ? Material.STONE_SWORD : Material.WOODEN_SWORD;
        ItemStack tuned = kit.getType() == type ? kit : kit.withType(type);
        Kits.set(tuned, Enchantment.SHARPNESS, Kits.scale(level, 1, 5));
        return tuned;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        LivingEntity target = aimed(player, 30);
        if (target == null) {
            return false;
        }
        int seconds = 10 + 3 * profile.rank("long_gaze");
        marks.put(player.getUniqueId(), target.getUniqueId());
        markEnds.put(player.getUniqueId(), System.currentTimeMillis() + seconds * 1000L);
        target.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, seconds * 20, 0, false, false));
        if (profile.rank("bind") > 0) {
            target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 40, 9));
            Fx.block(target.getLocation(), Material.PALE_OAK_LOG.createBlockData(), 20, 0.4);
        }
        Fx.line(player.getEyeLocation(), target.getEyeLocation(), Particle.PALE_OAK_LEAVES, 0.5);
        Fx.dust(target.getEyeLocation().add(0, 0.6, 0), Color.fromRGB(255, 140, 40), 1.6f, 12, 0.2);
        Fx.sound(target.getLocation(), Sound.ENTITY_CREAKING_ACTIVATE, 1f, 1.2f);
        return true;
    }

    private boolean marked(Player player, LivingEntity target) {
        Long end = markEnds.get(player.getUniqueId());
        return end != null && end > System.currentTimeMillis()
                && target.getUniqueId().equals(marks.get(player.getUniqueId()));
    }

    private static boolean night(Player player) {
        return !player.getWorld().isDayTime();
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (night(player)) {
            effect(player, PotionEffectType.STRENGTH, 0);
            if (profile.rank("pale_sight") > 0) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 300, 0, true, false, true));
            }
        } else if (player.getLocation().getBlock().getLightFromSky() >= 12) {
            effect(player, PotionEffectType.WEAKNESS, 0);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player) || !is(player) || !(event.getEntity() instanceof LivingEntity target)) {
            return;
        }
        double bonus = night(player) ? 0.05 * rank(player, "night_hunter") : 0;
        if (marked(player, target)) {
            bonus += 0.25 + (rank(player, "piercing_gaze") > 0 ? 0.25 : 0);
            int grasp = rank(player, "grasping");
            if (grasp > 0) {
                target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 20 * grasp, 1));
            }
            Fx.burst(target.getLocation().add(0, 1, 0), Particle.PALE_OAK_LEAVES, 6, 0.3, 0);
        }
        event.setDamage(event.getDamage() * (1 + bonus));
        if (holdingKit(player)) {
            xp(player, 1);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (event.getEntityType() == EntityType.CREAKING && event.getTarget() instanceof Player player && is(player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer) && event.getEntity() instanceof Monster) {
            xp(killer, night(killer) ? 8 : 4);
        }
    }
}
