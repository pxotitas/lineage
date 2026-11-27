package lineage.px.origins;

import arcana.px.util.Cooldowns;
import arcana.px.util.Fx;
import arcana.px.util.Text;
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
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityExhaustionEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Set;

import static lineage.px.origin.ClassInfo.skill;

public final class Sporeling extends OriginClass {
    private static final Set<Material> FUNGAL = Set.of(Material.MYCELIUM, Material.MUSHROOM_STEM,
            Material.RED_MUSHROOM_BLOCK, Material.BROWN_MUSHROOM_BLOCK);
    private final Cooldowns meals = new Cooldowns();

    public Sporeling() {
        super(ClassInfo.of("sporeling", "Sporeling", Material.RED_MUSHROOM)
                .describe("Grown, not born, on the quiet mushroom isles.")
                .homeland(Homeland.surface("Mushroom Fields", Biome.MUSHROOM_FIELDS))
                .affinity("soul_siphon", "magnetism", "last_breath")
                .passive("Regeneration on mycelium. Hostile mobs can't spawn within 16 blocks of you. Right-click your satchel for a meal.")
                .weakness("You get hungry 30% faster.")
                .ability("Spore Cloud", 18, "Burst into a cloud of spores that poisons and confuses mobs.")
                .branch("Spores",
                        skill("spore_reach", "Spore Reach", 3, "Spore Cloud radius +1 per rank."),
                        skill("choking", "Choking Spores", 1, "Spore Cloud also slows mobs."))
                .branch("Symbiosis",
                        skill("nourish", "Nourish", 3, "Satchel meal cooldown -10s per rank."),
                        skill("digest", "Digest", 1, "Eating any food heals 2 hearts."))
                .branch("Cap",
                        skill("thick_cap", "Thick Cap", 3, "Spore Cloud gives you 1 heart of absorption per rank."),
                        skill("mycelial", "Mycelial Net", 1, "Your mob-free zone grows to 32 blocks.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.RED_MUSHROOM, "Spore Satchel", id());
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        double radius = 4 + profile.rank("spore_reach");
        boolean choke = profile.rank("choking") > 0;
        int cap = profile.rank("thick_cap");
        if (cap > 0) {
            player.setAbsorptionAmount(Math.max(player.getAbsorptionAmount(), 2.0 * cap));
        }
        Fx.sound(player.getLocation(), Sound.BLOCK_FUNGUS_BREAK, 1.5f, 0.5f);
        Fx.sound(player.getLocation(), Sound.ENTITY_PUFFER_FISH_BLOW_UP, 1f, 0.7f);
        new BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (ticks++ >= 60 || !player.isOnline()) {
                    cancel();
                    return;
                }
                Location center = player.getLocation().add(0, 1, 0);
                Fx.burst(center, Particle.CRIMSON_SPORE, 20, radius / 2, 0);
                Fx.burst(center, Particle.MYCELIUM, 10, radius / 2, 0);
                if (ticks % 10 != 0) {
                    return;
                }
                for (LivingEntity target : center.getNearbyLivingEntities(radius)) {
                    if (target instanceof Player) {
                        continue;
                    }
                    target.addPotionEffect(new PotionEffect(PotionEffectType.POISON, 40, 0));
                    target.addPotionEffect(new PotionEffect(PotionEffectType.NAUSEA, 100, 0));
                    if (choke) {
                        target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 40, 1));
                    }
                }
            }
        }.runTaskTimer(plugin, 1L, 1L);
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (FUNGAL.contains(player.getLocation().subtract(0, 0.2, 0).getBlock().getType())) {
            effect(player, PotionEffectType.REGENERATION, 0);
        }
    }

    @EventHandler
    public void onMeal(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        if (event.getHand() != EquipmentSlot.HAND || !is(player) || !holdingKit(player)
                || event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        event.setCancelled(true);
        if (!meals.ready(player.getUniqueId())) {
            player.sendActionBar(Text.info("Satchel: " + (meals.remaining(player.getUniqueId()) / 1000 + 1) + "s"));
            return;
        }
        if (player.getFoodLevel() >= 20) {
            return;
        }
        meals.start(player.getUniqueId(), (60 - 10L * rank(player, "nourish")) * 1000L);
        player.setFoodLevel(Math.min(20, player.getFoodLevel() + 6));
        player.setSaturation(Math.min(player.getFoodLevel(), player.getSaturation() + 7.2f));
        Fx.sound(player.getLocation(), Sound.ENTITY_GENERIC_EAT, 1f, 1f);
        Fx.burst(player.getLocation().add(0, 1.5, 0), Particle.CRIMSON_SPORE, 10, 0.3, 0);
        xp(player, 2);
    }

    @EventHandler(ignoreCancelled = true)
    public void onEat(PlayerItemConsumeEvent event) {
        if (is(event.getPlayer()) && event.getItem().getType().isEdible() && rank(event.getPlayer(), "digest") > 0) {
            event.getPlayer().heal(4);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onExhaust(EntityExhaustionEvent event) {
        if (event.getEntity() instanceof Player player && is(player)) {
            event.setExhaustion(event.getExhaustion() * 1.3f);
        }
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer) && event.getEntity() instanceof Monster) {
            xp(killer, event.getEntity().hasPotionEffect(PotionEffectType.POISON) ? 8 : 5);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onSpawn(CreatureSpawnEvent event) {
        if (event.getSpawnReason() != CreatureSpawnEvent.SpawnReason.NATURAL || !(event.getEntity() instanceof Monster)) {
            return;
        }
        for (Player player : event.getLocation().getNearbyPlayers(32)) {
            if (!is(player)) {
                continue;
            }
            double reach = rank(player, "mycelial") > 0 ? 32 : 16;
            if (player.getLocation().distanceSquared(event.getLocation()) <= reach * reach) {
                event.setCancelled(true);
                return;
            }
        }
    }
}
