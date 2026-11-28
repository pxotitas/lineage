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
import org.bukkit.Tag;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Biome;
import org.bukkit.block.Block;
import org.bukkit.block.data.Ageable;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.concurrent.ThreadLocalRandom;

import static lineage.px.origin.ClassInfo.skill;

public final class Druid extends OriginClass {
    public Druid() {
        super(ClassInfo.of("druid", "Druid", Material.FLOWERING_AZALEA)
                .describe("Keeper of the flower forests. Things grow where you walk.")
                .homeland(Homeland.surface("Flower Forest", Biome.FLOWER_FOREST))
                .affinity("harvest", "magnetism", "featherstep")
                .passive("Crops near you grow faster. Bees never attack you.")
                .weakness("Weakness I in the Nether.")
                .ability("Bloom", 25, "Heal yourself and nearby players with a burst of flowers.")
                .branch("Growth",
                        skill("verdant", "Verdant", 3, "Growth aura radius +1 per rank."),
                        skill("overgrowth", "Overgrowth", 1, "The growth aura works twice as often."))
                .branch("Healing",
                        skill("mending_bloom", "Mending Bloom", 3, "Bloom heals 1 more heart per rank."),
                        skill("cleanse", "Cleanse", 1, "Bloom removes harmful effects."))
                .branch("Thorns",
                        skill("bramble", "Bramble", 3, "Mobs that hit you take 1 damage per rank."),
                        skill("entangle", "Entangle", 1, "Bloom roots hostile mobs around you for 3s.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.STONE_HOE, "Druid's Staff", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        ItemStack tuned = profile.level() >= 15 && kit.getType() == Material.STONE_HOE ? kit.withType(Material.DIAMOND_HOE) : kit;
        Kits.set(tuned, Kits.arcana("harvest"), profile.level() >= 15 ? 2 : 1);
        return tuned;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        double heal = 4 + 2 * profile.rank("mending_bloom");
        boolean cleanse = profile.rank("cleanse") > 0;
        Location center = player.getLocation();
        for (Player ally : center.getNearbyPlayers(6)) {
            ally.heal(heal);
            ally.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 0));
            if (cleanse) {
                for (PotionEffectType bad : new PotionEffectType[]{PotionEffectType.POISON, PotionEffectType.WITHER,
                        PotionEffectType.WEAKNESS, PotionEffectType.SLOWNESS, PotionEffectType.BLINDNESS,
                        PotionEffectType.HUNGER, PotionEffectType.NAUSEA, PotionEffectType.MINING_FATIGUE}) {
                    ally.removePotionEffect(bad);
                }
            }
        }
        if (profile.rank("entangle") > 0) {
            for (LivingEntity mob : center.getNearbyLivingEntities(6)) {
                if (mob instanceof Monster) {
                    mob.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 60, 6));
                    Fx.block(mob.getLocation(), Material.MANGROVE_ROOTS.createBlockData(), 15, 0.4);
                }
            }
        }
        for (int ring = 1; ring <= 3; ring++) {
            Fx.dustRing(center.clone().add(0, 0.2, 0), ring * 1.8, Color.fromRGB(240, 120, 200), 1.2f, ring * 14);
        }
        Fx.burst(center.clone().add(0, 1, 0), Particle.SPORE_BLOSSOM_AIR, 40, 2, 0);
        Fx.burst(center.clone().add(0, 1, 0), Particle.HAPPY_VILLAGER, 20, 2, 0);
        Fx.sound(center, Sound.BLOCK_AZALEA_LEAVES_PLACE, 1.5f, 1.2f);
        Fx.sound(center, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 1f, 1.5f);
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (player.getWorld().getEnvironment() == World.Environment.NETHER) {
            effect(player, PotionEffectType.WEAKNESS, 0);
        }
        int every = profile.rank("overgrowth") > 0 ? 5 : 10;
        if (player.getTicksLived() / 20 % every != 0) {
            return;
        }
        int radius = 3 + profile.rank("verdant");
        Block base = player.getLocation().getBlock();
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                for (int y = -1; y <= 1; y++) {
                    Block block = base.getRelative(x, y, z);
                    if (growable(block.getType()) && block.getBlockData() instanceof Ageable crop
                            && crop.getAge() < crop.getMaximumAge() && random.nextInt(3) == 0) {
                        crop.setAge(crop.getAge() + 1);
                        block.setBlockData(crop);
                        Fx.burst(block.getLocation().add(0.5, 0.5, 0.5), Particle.HAPPY_VILLAGER, 1, 0.2, 0);
                    }
                }
            }
        }
    }

    private static boolean growable(Material type) {
        return Tag.CROPS.isTagged(type) || type == Material.SWEET_BERRY_BUSH || type == Material.NETHER_WART
                || type == Material.COCOA;
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (event.getEntityType() == EntityType.BEE && event.getTarget() instanceof Player player && is(player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onHurt(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player player) || !is(player) || !(event.getDamager() instanceof LivingEntity attacker)
                || Damage.internal()) {
            return;
        }
        int bramble = rank(player, "bramble");
        if (bramble > 0) {
            Damage.deal(attacker, bramble, player);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onHarvest(BlockBreakEvent event) {
        if (is(event.getPlayer()) && event.getBlock().getBlockData() instanceof Ageable crop
                && crop.getAge() == crop.getMaximumAge()) {
            xp(event.getPlayer(), 2);
        }
    }
}
