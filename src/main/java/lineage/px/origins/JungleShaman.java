package lineage.px.origins;

import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.Tag;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Display;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Parrot;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

import java.util.Set;

import static lineage.px.origin.ClassInfo.skill;

public final class JungleShaman extends OriginClass {
    private static final Set<Biome> JUNGLES = Set.of(Biome.JUNGLE, Biome.BAMBOO_JUNGLE, Biome.SPARSE_JUNGLE);
    private final NamespacedKey dart = new NamespacedKey("lineage", "dart");

    public JungleShaman() {
        super(ClassInfo.of("jungle_shaman", "Jungle Shaman", Material.JUNGLE_SAPLING)
                .describe("A spirit-speaker of the deep jungle, quick in the canopy.")
                .homeland(Homeland.surface("Jungle", Biome.JUNGLE, Biome.BAMBOO_JUNGLE))
                .affinity("seeker", "amber", "harvest")
                .passive("Your blowpipe darts poison. Jump Boost in jungles, no fall damage on leaves. Starts with a parrot.")
                .weakness("Explosions deal 50% more damage.")
                .ability("Spirit Totem", 25, "Raise a totem that heals players and poisons mobs around it.")
                .branch("Venom",
                        skill("toxin", "Toxin", 3, "Dart poison lasts 2s longer per rank."),
                        skill("rot", "Rot", 1, "Poisoned mobs take +20% damage from you."))
                .branch("Canopy",
                        skill("leap", "Leap", 3, "Stronger Jump Boost in jungles per rank."),
                        skill("glide", "Glide", 1, "Sneak in mid-air to fall slowly."))
                .branch("Totem",
                        skill("ancestors", "Ancestors", 3, "Spirit Totem lasts 2s longer per rank."),
                        skill("spirit_bloom", "Spirit Bloom", 1, "Spirit Totem also gives Regeneration II.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.CROSSBOW, "Blowpipe", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        Kits.set(kit, Enchantment.QUICK_CHARGE, Kits.scale(profile.level(), 1, 3));
        Kits.set(kit, Enchantment.MULTISHOT, profile.level() >= 15 ? 1 : 0);
        return kit;
    }

    @Override
    public void welcome(Player player) {
        player.getWorld().spawn(player.getLocation(), Parrot.class, parrot -> {
            parrot.setOwner(player);
            parrot.setTamed(true);
        });
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        Location base = player.getLocation().add(player.getLocation().getDirection().setY(0).normalize().multiply(1.5));
        int duration = (8 + 2 * profile.rank("ancestors")) * 20;
        boolean bloom = profile.rank("spirit_bloom") > 0;
        ItemDisplay totem = base.getWorld().spawn(base.clone().add(0, 1.2, 0), ItemDisplay.class, display -> {
            display.setItemStack(new ItemStack(Material.TOTEM_OF_UNDYING));
            display.setBillboard(Display.Billboard.VERTICAL);
            display.setTransformation(new Transformation(new Vector3f(), new AxisAngle4f(), new Vector3f(1.2f), new AxisAngle4f()));
            display.setBrightness(new Display.Brightness(15, 15));
            display.setPersistent(false);
        });
        Fx.sound(base, Sound.BLOCK_BAMBOO_PLACE, 1.4f, 0.6f);
        Fx.sound(base, Sound.ITEM_TOTEM_USE, 0.4f, 1.8f);
        new BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (ticks++ >= duration) {
                    Fx.burst(totem.getLocation(), Particle.TOTEM_OF_UNDYING, 30, 0.4, 0.3);
                    totem.remove();
                    cancel();
                    return;
                }
                Fx.dustRing(base.clone().add(0, 0.15, 0), 6, Color.fromRGB(90, 200, 80), 1f, 3);
                if (ticks % 20 != 0) {
                    return;
                }
                Fx.burst(totem.getLocation(), Particle.HAPPY_VILLAGER, 8, 0.6, 0);
                for (LivingEntity entity : base.getNearbyLivingEntities(6)) {
                    if (entity instanceof Player ally) {
                        ally.heal(2);
                        if (bloom) {
                            ally.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 40, 1));
                        }
                    } else if (entity instanceof Monster) {
                        entity.addPotionEffect(new PotionEffect(PotionEffectType.POISON, 40, 0));
                    }
                }
            }
        }.runTaskTimer(plugin, 1L, 1L);
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (inBiome(player, JUNGLES)) {
            effect(player, PotionEffectType.JUMP_BOOST, profile.rank("leap"));
        }
        if (profile.rank("glide") > 0 && player.isSneaking() && player.getFallDistance() > 1) {
            effect(player, PotionEffectType.SLOW_FALLING, 0);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onShoot(EntityShootBowEvent event) {
        if (event.getEntity() instanceof Player player && is(player) && Kits.isKit(event.getBow(), id())
                && event.getProjectile() instanceof AbstractArrow arrow) {
            arrow.getPersistentDataContainer().set(dart, PersistentDataType.INTEGER, Profile.of(player).level());
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof LivingEntity target)) {
            return;
        }
        Player player = event.getDamager() instanceof AbstractArrow arrow && arrow.getShooter() instanceof Player shooter ? shooter
                : event.getDamager() instanceof Player melee ? melee : null;
        if (player == null || !is(player)) {
            return;
        }
        if (rank(player, "rot") > 0 && target.hasPotionEffect(PotionEffectType.POISON)) {
            event.setDamage(event.getDamage() * 1.2);
        }
        if (event.getDamager() instanceof AbstractArrow arrow && arrow.getPersistentDataContainer().has(dart)) {
            int level = arrow.getPersistentDataContainer().getOrDefault(dart, PersistentDataType.INTEGER, 1);
            int seconds = 4 + 2 * rank(player, "toxin");
            target.addPotionEffect(new PotionEffect(PotionEffectType.POISON, seconds * 20, Kits.scale(level, 0, 2)));
            Fx.burst(target.getLocation().add(0, 1, 0), Particle.ITEM_SLIME, 8, 0.3, 0.05);
            xp(player, 2);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player) || !is(player)) {
            return;
        }
        switch (event.getCause()) {
            case BLOCK_EXPLOSION, ENTITY_EXPLOSION -> event.setDamage(event.getDamage() * 1.5);
            case FALL -> {
                if (Tag.LEAVES.isTagged(player.getLocation().subtract(0, 0.5, 0).getBlock().getType())) {
                    event.setCancelled(true);
                }
            }
            default -> {
            }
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
