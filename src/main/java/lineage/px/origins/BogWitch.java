package lineage.px.origins;

import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.Attributes;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Color;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Biome;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.RayTraceResult;

import java.util.HashSet;
import java.util.Set;

import static lineage.px.origin.ClassInfo.skill;

public final class BogWitch extends OriginClass {
    private static final Set<Biome> SWAMPS = Set.of(Biome.SWAMP, Biome.MANGROVE_SWAMP);
    private static final Set<EntityType> FRIENDS = Set.of(EntityType.SLIME, EntityType.WITCH);
    private static final Color HEX = Color.fromRGB(80, 160, 60);

    public BogWitch() {
        super(ClassInfo.of("bog_witch", "Bog Witch", Material.CAULDRON)
                .describe("A brewer from the mangroves who knows every root and rot.")
                .homeland(Homeland.surface("Mangrove Swamp", Biome.MANGROVE_SWAMP))
                .affinity("amber", "soulbound", "magnetism")
                .passive("Potions you drink last 50% longer. Slimes and witches leave you alone.")
                .weakness("2 fewer hearts.")
                .ability("Hex", 15, "Curse the spot you're looking at with a cloud of poison and weakness.")
                .branch("Alchemy",
                        skill("steeped", "Steeped", 3, "Potions you drink last another 15% per rank."),
                        skill("restorative", "Restorative", 1, "Drinking a potion heals 2 hearts."))
                .branch("Curse",
                        skill("spreading_rot", "Spreading Rot", 3, "Hex radius +1 per rank."),
                        skill("wither_hex", "Withering Hex", 1, "Hex also applies Wither."))
                .branch("Wisp",
                        skill("witch_sight", "Witch Sight", 1, "Night Vision at night."),
                        skill("bog_walk", "Bog Walk", 1, "Speed II in swamps.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.STICK, "Hex Wand", id());
    }

    @Override
    protected void attributes(Player player, Profile profile) {
        Attributes.add(player, Attribute.MAX_HEALTH, "bog_witch_health", -4);
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        RayTraceResult hit = player.rayTraceBlocks(20, FluidCollisionMode.NEVER);
        LivingEntity aimed = aimed(player, 20);
        Location center = aimed != null ? aimed.getLocation()
                : hit != null ? hit.getHitPosition().toLocation(player.getWorld()) : null;
        if (center == null) {
            return false;
        }
        double radius = 3 + profile.rank("spreading_rot");
        boolean wither = profile.rank("wither_hex") > 0;
        Fx.sound(center, Sound.ENTITY_WITCH_CELEBRATE, 1f, 0.8f);
        Fx.sound(center, Sound.BLOCK_BREWING_STAND_BREW, 1f, 0.6f);
        new BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (ticks++ >= 80) {
                    cancel();
                    return;
                }
                Fx.dustRing(center.clone().add(0, 0.2, 0), radius, HEX, 1.4f, 20);
                Fx.burst(center.clone().add(0, 0.6, 0), Particle.WITCH, 6, radius / 2, 0);
                if (ticks % 10 != 0) {
                    return;
                }
                for (LivingEntity target : center.getNearbyLivingEntities(radius)) {
                    if (target == player || FRIENDS.contains(target.getType())) {
                        continue;
                    }
                    target.addPotionEffect(new PotionEffect(PotionEffectType.POISON, 40, 0));
                    target.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 40, 0));
                    target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 40, 0));
                    if (wither) {
                        target.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 40, 0));
                    }
                }
            }
        }.runTaskTimer(plugin, 1L, 1L);
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (profile.rank("witch_sight") > 0 && !player.getWorld().isDayTime()) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 300, 0, true, false, true));
        }
        if (profile.rank("bog_walk") > 0 && inBiome(player, SWAMPS)) {
            effect(player, PotionEffectType.SPEED, 1);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onDrink(PlayerItemConsumeEvent event) {
        Player player = event.getPlayer();
        if (!is(player) || !(event.getItem().getItemMeta() instanceof PotionMeta meta)) {
            return;
        }
        Set<PotionEffectType> types = new HashSet<>();
        if (meta.getBasePotionType() != null) {
            meta.getBasePotionType().getPotionEffects().forEach(effect -> types.add(effect.getType()));
        }
        meta.getCustomEffects().forEach(effect -> types.add(effect.getType()));
        double scale = 1.5 + 0.15 * rank(player, "steeped");
        plugin.getServer().getScheduler().runTask(plugin, () -> {
            for (PotionEffectType type : types) {
                PotionEffect active = player.getPotionEffect(type);
                if (active != null && !active.isInfinite() && active.getDuration() > 20) {
                    player.addPotionEffect(active.withDuration((int) (active.getDuration() * scale)));
                }
            }
            if (rank(player, "restorative") > 0) {
                player.heal(4);
            }
        });
        Fx.burst(player.getLocation().add(0, 1.6, 0), Particle.WITCH, 8, 0.3, 0);
        xp(player, 3);
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (FRIENDS.contains(event.getEntityType()) && event.getTarget() instanceof Player player && is(player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer) && event.getEntity() instanceof Monster) {
            xp(killer, event.getEntity().hasPotionEffect(PotionEffectType.POISON) ? 8 : 3);
        }
    }
}
