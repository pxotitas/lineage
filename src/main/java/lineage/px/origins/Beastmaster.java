package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import arcana.px.util.Text;
import lineage.px.data.Profile;
import lineage.px.origin.Attributes;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Biome;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Horse;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityBreedEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityDismountEvent;
import org.bukkit.event.entity.EntityMountEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import static lineage.px.origin.ClassInfo.skill;

public final class Beastmaster extends OriginClass {
    public Beastmaster() {
        super(ClassInfo.of("beastmaster", "Beastmaster", Material.SADDLE)
                .describe("A rider of the savanna. Every animal answers to you.")
                .homeland(Homeland.surface("Savanna", Biome.SAVANNA, Biome.SAVANNA_PLATEAU))
                .affinity("anchor", "grapple", "updraft")
                .passive("Horses tame instantly and are faster and tougher under you. Starts with a horse.")
                .weakness("Melee damage on foot is 15% lower.")
                .ability("Stampede", 14, "While riding, charge forward and trample every mob in your way.")
                .branch("Mount",
                        skill("gallop", "Gallop", 3, "Your mount is 5% faster per rank."),
                        skill("barding", "Barding", 1, "Your mount takes 50% less damage."))
                .branch("Herd",
                        skill("fertile", "Fertile", 3, "15% chance per rank for bred animals to have twins."),
                        skill("shepherd", "Shepherd", 1, "Animals you kill drop double."))
                .branch("Charge",
                        skill("trample", "Trample", 3, "Stampede deals 2 more damage per rank."),
                        skill("crush", "Crush", 1, "Stampede knocks mobs further and slows them.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.LEAD, "Tamer's Lead", id());
    }

    @Override
    public void welcome(Player player) {
        player.getWorld().spawn(player.getLocation(), Horse.class, horse -> {
            horse.setTamed(true);
            horse.setOwner(player);
            horse.setAdult();
            horse.getInventory().setSaddle(new ItemStack(Material.SADDLE));
        });
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        if (!(player.getVehicle() instanceof LivingEntity mount)) {
            player.sendActionBar(Text.info("You need to be riding to stampede."));
            return false;
        }
        double damage = 4 + 2 * profile.rank("trample");
        boolean crush = profile.rank("crush") > 0;
        mount.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 60, 3, false, false));
        Fx.sound(mount.getLocation(), Sound.ENTITY_HORSE_ANGRY, 1.2f, 0.8f);
        new BukkitRunnable() {
            final Set<UUID> hit = new HashSet<>();
            int ticks = 0;

            @Override
            public void run() {
                if (ticks++ > 60 || !mount.isValid() || !mount.getPassengers().contains(player)) {
                    cancel();
                    return;
                }
                Fx.block(mount.getLocation(), mount.getLocation().subtract(0, 0.5, 0).getBlock().getBlockData(), 6, 0.4);
                for (LivingEntity target : mount.getLocation().getNearbyLivingEntities(1.8)) {
                    if (target == player || target == mount || !hit.add(target.getUniqueId())) {
                        continue;
                    }
                    Vector away = target.getLocation().toVector().subtract(mount.getLocation().toVector()).setY(0);
                    double force = crush ? 1.4 : 0.8;
                    target.setVelocity((away.lengthSquared() > 0 ? away.normalize() : new Vector()).multiply(force).setY(0.5));
                    Damage.deal(target, damage, player);
                    if (crush) {
                        target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 60, 1));
                    }
                }
            }
        }.runTaskTimer(plugin, 1L, 1L);
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (player.getVehicle() instanceof AbstractHorse horse && horse.getVelocity().setY(0).lengthSquared() > 0.01) {
            xp(player, 1);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onMount(EntityMountEvent event) {
        if (!(event.getEntity() instanceof Player player) || !is(player) || !(event.getMount() instanceof AbstractHorse horse)) {
            return;
        }
        Profile profile = Profile.of(player);
        Attributes.multiply(horse, Attribute.MOVEMENT_SPEED, "beast_speed", 0.2 + 0.05 * profile.rank("gallop"));
        Attributes.multiply(horse, Attribute.JUMP_STRENGTH, "beast_jump", 0.2);
        Attributes.add(horse, Attribute.MAX_HEALTH, "beast_health", 10);
    }

    @EventHandler
    public void onDismount(EntityDismountEvent event) {
        if (event.getEntity() instanceof Player && event.getDismounted() instanceof AbstractHorse horse) {
            Attributes.clear(horse);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTame(PlayerInteractEntityEvent event) {
        Player player = event.getPlayer();
        if (!(event.getRightClicked() instanceof AbstractHorse horse) || horse.isTamed() || !horse.isAdult() || !is(player)) {
            return;
        }
        horse.setTamed(true);
        horse.setOwner(player);
        Fx.burst(horse.getLocation().add(0, 1.5, 0), Particle.HEART, 6, 0.5, 0);
        xp(player, 10);
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDamage(EntityDamageEvent event) {
        Entity victim = event.getEntity();
        if (victim instanceof AbstractHorse horse && horse.getPassengers().stream()
                .anyMatch(rider -> rider instanceof Player player && is(player) && rank(player, "barding") > 0)) {
            event.setDamage(event.getDamage() * 0.5);
        }
        if (event instanceof EntityDamageByEntityEvent hit && hit.getDamager() instanceof Player player && is(player)
                && player.getVehicle() == null && !Damage.internal()) {
            event.setDamage(event.getDamage() * 0.85);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onBreed(EntityBreedEvent event) {
        if (!(event.getBreeder() instanceof Player player) || !is(player)) {
            return;
        }
        xp(player, 5);
        int fertile = rank(player, "fertile");
        if (fertile > 0 && ThreadLocalRandom.current().nextDouble() < 0.15 * fertile) {
            Entity twin = event.getEntity().getWorld().spawnEntity(event.getEntity().getLocation(), event.getEntity().getType());
            if (twin instanceof Ageable baby) {
                baby.setBaby();
            }
            Fx.burst(twin.getLocation().add(0, 0.5, 0), Particle.HEART, 4, 0.3, 0);
        }
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer == null || !is(killer) || !(event.getEntity() instanceof Animals)) {
            return;
        }
        if (rank(killer, "shepherd") > 0) {
            event.getDrops().addAll(event.getDrops().stream().map(ItemStack::clone).toList());
        }
    }
}
