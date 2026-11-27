package lineage.px.origins;

import arcana.px.util.Damage;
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
import org.bukkit.World;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Drowned;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Trident;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.world.LootGenerateEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import static lineage.px.origin.ClassInfo.skill;

public final class Mariner extends OriginClass {
    private static final Set<Biome> DRY = Set.of(Biome.DESERT, Biome.BADLANDS, Biome.ERODED_BADLANDS,
            Biome.WOODED_BADLANDS, Biome.SAVANNA, Biome.SAVANNA_PLATEAU);

    public Mariner() {
        super(ClassInfo.of("mariner", "Mariner", Material.TRIDENT)
                .describe("Raised by the tides, at home on any shore.")
                .homeland(Homeland.surface("Beach", Biome.BEACH))
                .affinity("tidecaller", "grapple", "mirror")
                .passive("Water Breathing and Dolphin's Grace while in water.")
                .weakness("Weakness I in dry biomes and in the Nether.")
                .ability("Riptide Surge", 10, "Launch yourself forward like a riptide, even on dry land.")
                .branch("Tide",
                        skill("current", "Current", 3, "Riptide Surge launches you further per rank."),
                        skill("breaker", "Breaker", 1, "Mobs you pass through during a surge take 6 damage."))
                .branch("Storm",
                        skill("squall", "Squall", 3, "+10% trident damage per rank while it rains."),
                        skill("thunderhead", "Thunderhead", 1, "Your surge ends with a lightning strike."))
                .branch("Piracy",
                        skill("plunder", "Plunder", 3, "10% chance per rank to find an extra item in loot chests."),
                        skill("salvage", "Salvage", 1, "Drowned you kill can drop emeralds.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.TRIDENT, "Tidecaller's Trident", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        Kits.set(kit, Enchantment.LOYALTY, 3);
        Kits.set(kit, Enchantment.IMPALING, Kits.scale(profile.level(), 1, 5));
        Kits.set(kit, Kits.arcana("tidecaller"), profile.level() >= 15 ? 2 : 1);
        return kit;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        Vector direction = player.getLocation().getDirection().normalize();
        player.setVelocity(direction.multiply(1.6 + 0.35 * profile.rank("current")).add(new Vector(0, 0.35, 0)));
        player.setRiptiding(true);
        Fx.sound(player.getLocation(), Sound.ITEM_TRIDENT_RIPTIDE_3, 1f, 1f);
        boolean breaker = profile.rank("breaker") > 0;
        boolean thunder = profile.rank("thunderhead") > 0;
        new BukkitRunnable() {
            final Set<UUID> hit = new HashSet<>();
            int ticks = 0;

            @Override
            public void run() {
                if (!player.isOnline() || ticks++ > 20) {
                    finish();
                    return;
                }
                Location at = player.getLocation().add(0, 1, 0);
                Fx.burst(at, Particle.SPLASH, 10, 0.4, 0.1);
                Fx.burst(at, Particle.BUBBLE_POP, 4, 0.3, 0.05);
                if (breaker) {
                    for (LivingEntity target : at.getNearbyLivingEntities(1.6)) {
                        if (target != player && hit.add(target.getUniqueId())) {
                            Damage.deal(target, 6, player);
                        }
                    }
                }
                if (ticks > 4 && player.getLocation().subtract(0, 0.2, 0).getBlock().isSolid()) {
                    finish();
                }
            }

            private void finish() {
                cancel();
                player.setRiptiding(false);
                player.setFallDistance(0);
                if (thunder && player.isOnline()) {
                    player.getWorld().strikeLightningEffect(player.getLocation());
                    for (LivingEntity target : player.getLocation().getNearbyLivingEntities(4)) {
                        if (target != player) {
                            Damage.deal(target, 4, player);
                        }
                    }
                }
            }
        }.runTaskTimer(plugin, 1L, 1L);
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (player.isInWater()) {
            effect(player, PotionEffectType.WATER_BREATHING, 0);
            effect(player, PotionEffectType.DOLPHINS_GRACE, 0);
        }
        if (inBiome(player, DRY) || player.getWorld().getEnvironment() == World.Environment.NETHER) {
            effect(player, PotionEffectType.WEAKNESS, 0);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onTrident(EntityDamageByEntityEvent event) {
        Player player = event.getDamager() instanceof Trident trident && trident.getShooter() instanceof Player shooter ? shooter
                : event.getDamager() instanceof Player melee && holdingKit(melee) ? melee : null;
        if (player == null || !is(player) || !(event.getEntity() instanceof LivingEntity)) {
            return;
        }
        int squall = rank(player, "squall");
        if (squall > 0 && player.getWorld().hasStorm()) {
            event.setDamage(event.getDamage() * (1 + 0.1 * squall));
        }
        xp(player, 2);
    }

    @EventHandler(ignoreCancelled = true)
    public void onLoot(LootGenerateEvent event) {
        if (!(event.getEntity() instanceof Player player) || !is(player)) {
            return;
        }
        int plunder = rank(player, "plunder");
        List<ItemStack> loot = event.getLoot();
        if (plunder > 0 && !loot.isEmpty() && ThreadLocalRandom.current().nextDouble() < 0.1 * plunder) {
            loot.add(loot.get(ThreadLocalRandom.current().nextInt(loot.size())).clone());
        }
        xp(player, 5);
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer == null || !is(killer)) {
            return;
        }
        if (event.getEntity() instanceof Drowned) {
            xp(killer, 8);
            if (rank(killer, "salvage") > 0 && ThreadLocalRandom.current().nextInt(3) == 0) {
                event.getDrops().add(new ItemStack(Material.EMERALD, 1 + ThreadLocalRandom.current().nextInt(2)));
            }
        } else if (killer.isInWater()) {
            xp(killer, 4);
        }
    }
}
