package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.Attributes;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Biome;
import org.bukkit.block.data.BlockData;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static lineage.px.origin.ClassInfo.skill;

public final class Frostborn extends OriginClass {
    private final Set<UUID> frozen = new HashSet<>();

    public Frostborn() {
        super(ClassInfo.of("frostborn", "Frostborn", Material.BLUE_ICE)
                .describe("Born on the frozen peaks, cold runs in your veins.")
                .homeland(Homeland.surface("Frozen Peaks", Biome.FROZEN_PEAKS, Biome.JAGGED_PEAKS, Biome.SNOWY_SLOPES))
                .affinity("frostbite", "anchor", "stormbrand")
                .passive("Immune to freezing. Cold biomes give you Resistance I.")
                .weakness("Fire and lava deal 50% more damage.")
                .ability("Glacial Prison", 15, "Lift the mob you're looking at and lock it inside ice, then shatter it.")
                .branch("Frost",
                        skill("deep_freeze", "Deep Freeze", 3, "Glacial Prison lasts 0.5s longer per rank."),
                        skill("shatter", "Shatter", 1, "The shatter deals 3 more damage and slows mobs around it."))
                .branch("Avalanche",
                        skill("chill_edge", "Chill Edge", 3, "Axe hits slow the target for 1s per rank."),
                        skill("brittle", "Brittle", 1, "Frozen or slowed mobs take +40% damage from your axe."))
                .branch("Winter",
                        skill("cold_blood", "Cold Blood", 1, "Regeneration in cold biomes."),
                        skill("winter_hide", "Winter's Hide", 1, "+4 armor in cold biomes.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.IRON_AXE, "Glacier Axe", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        ItemStack tuned = profile.level() >= 20 && kit.getType() == Material.IRON_AXE ? kit.withType(Material.DIAMOND_AXE) : kit;
        Kits.set(tuned, Enchantment.SHARPNESS, Kits.scale(profile.level(), 1, 5));
        return tuned;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        LivingEntity target = aimed(player, 20);
        if (target == null || frozen.contains(target.getUniqueId())) {
            return false;
        }
        int ticks = 60 + 10 * profile.rank("deep_freeze");
        boolean shatter = profile.rank("shatter") > 0;
        frozen.add(target.getUniqueId());
        Location hold = target.getLocation().add(0, 2, 0);
        List<BlockDisplay> shell = encase(hold, target);
        target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, ticks, 9, false, false));
        target.setFreezeTicks(target.getMaxFreezeTicks() + ticks);
        Fx.line(player.getEyeLocation(), hold.clone().add(0, target.getHeight() / 2, 0), Particle.SNOWFLAKE, 0.4);
        Fx.sound(hold, Sound.BLOCK_GLASS_PLACE, 1.2f, 0.6f);
        Fx.sound(hold, Sound.ENTITY_PLAYER_HURT_FREEZE, 1f, 0.8f);
        new BukkitRunnable() {
            int left = ticks;

            @Override
            public void run() {
                if (left-- <= 0 || !target.isValid() || target.isDead()) {
                    finish();
                    return;
                }
                target.teleport(hold.clone().setDirection(target.getLocation().getDirection()));
                target.setVelocity(new Vector());
                target.setFallDistance(0);
                if (left % 6 == 0) {
                    Fx.burst(hold.clone().add(0, target.getHeight() / 2, 0), Particle.SNOWFLAKE, 4, 0.6, 0.01);
                }
            }

            private void finish() {
                cancel();
                frozen.remove(target.getUniqueId());
                Location center = hold.clone().add(0, target.getHeight() / 2, 0);
                BlockData ice = Material.ICE.createBlockData();
                Fx.block(center, ice, 60, 0.6);
                Fx.sound(center, Sound.BLOCK_GLASS_BREAK, 1.4f, 0.7f);
                shell.forEach(BlockDisplay::remove);
                if (target.isValid() && !target.isDead()) {
                    Damage.deal(target, 4 + (shatter ? 3 : 0), player);
                }
                if (shatter) {
                    for (LivingEntity nearby : center.getNearbyLivingEntities(4)) {
                        if (nearby != player) {
                            nearby.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 60, 1));
                        }
                    }
                }
            }
        }.runTaskTimer(plugin, 1L, 1L);
        return true;
    }

    private List<BlockDisplay> encase(Location hold, LivingEntity target) {
        float width = (float) target.getWidth() + 0.5f;
        float height = (float) target.getHeight() + 0.4f;
        List<BlockDisplay> parts = new ArrayList<>();
        Material[] layers = {Material.PACKED_ICE, Material.ICE};
        for (int i = 0; i < layers.length; i++) {
            float grow = i * 0.15f;
            Material layer = layers[i];
            parts.add(hold.getWorld().spawn(hold.clone().add(0, -0.2, 0), BlockDisplay.class, display -> {
                display.setBlock(layer.createBlockData());
                display.setTransformation(new Transformation(new Vector3f(-(width + grow) / 2, -grow / 2, -(width + grow) / 2),
                        new AxisAngle4f(), new Vector3f(width + grow, height + grow, width + grow), new AxisAngle4f()));
                display.setPersistent(false);
            }));
        }
        return parts;
    }

    @Override
    public void tick(Player player, Profile profile) {
        boolean cold = player.getLocation().getBlock().getTemperature() < 0.15;
        Attributes.add(player, Attribute.ARMOR, "frostborn_hide", cold && profile.rank("winter_hide") > 0 ? 4 : 0);
        if (!cold) {
            return;
        }
        effect(player, PotionEffectType.RESISTANCE, 0);
        if (profile.rank("cold_blood") > 0) {
            effect(player, PotionEffectType.REGENERATION, 0);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player) || !is(player)) {
            return;
        }
        if (event.getCause() == EntityDamageEvent.DamageCause.FREEZE) {
            event.setCancelled(true);
        } else if (heat(event)) {
            event.setDamage(event.getDamage() * 1.5);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player) || !is(player) || !holdingKit(player)
                || !(event.getEntity() instanceof LivingEntity target)) {
            return;
        }
        Profile profile = Profile.of(player);
        if (profile.rank("brittle") > 0 && (target.getFreezeTicks() > 0 || target.hasPotionEffect(PotionEffectType.SLOWNESS))) {
            event.setDamage(event.getDamage() * 1.4);
        }
        int chill = profile.rank("chill_edge");
        if (chill > 0) {
            target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 20 * chill, 0));
        }
        xp(player, 1);
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer) && holdingKit(killer)) {
            xp(killer, event.getEntity() instanceof Monster ? 8 : 2);
        }
    }
}
