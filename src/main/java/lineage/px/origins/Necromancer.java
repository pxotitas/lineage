package lineage.px.origins;

import arcana.px.util.Cooldowns;
import arcana.px.util.Damage;
import arcana.px.util.Fx;
import arcana.px.util.Text;
import lineage.px.data.Profile;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.Tag;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractSkeleton;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.WitherSkeleton;
import org.bukkit.entity.Zombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.entity.EntityTransformEvent;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static lineage.px.origin.ClassInfo.skill;

// Thralls are never saved and drop nothing, so they can't be farmed or left behind after a restart.
public final class Necromancer extends OriginClass {
    private static final NamespacedKey THRALL = new NamespacedKey("lineage", "thrall");
    private static final int LIFETIME = 400;
    private static final EquipmentSlot[] SLOTS = {EquipmentSlot.HAND, EquipmentSlot.OFF_HAND, EquipmentSlot.HEAD,
            EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    private final Map<UUID, UUID> owners = new HashMap<>();
    private final Map<UUID, UUID> lastTarget = new HashMap<>();
    private final Set<UUID> provoked = new HashSet<>();
    private final Cooldowns phylactery = new Cooldowns();

    public Necromancer() {
        super(ClassInfo.of("necromancer", "Necromancer", Material.WITHER_SKELETON_SKULL)
                .describe("A grave-keeper from the soul sand valleys who never lets the dead rest.")
                .homeland(Homeland.nether("Soul Sand Valley", Biome.SOUL_SAND_VALLEY))
                .affinity("soul_siphon", "last_breath", "soulbound")
                .passive("Undead mobs leave you alone until you strike them.")
                .weakness("Healing potions and Regeneration heal you 50% less.")
                .ability("Raise Dead", 35, "Raise 2 undead thralls for 20s that fight whatever you fight.")
                .branch("Horde",
                        skill("legion", "Legion", 3, "Raise 1 more thrall per rank."),
                        skill("wither_knights", "Wither Knights", 1, "Your thralls rise as wither skeletons."))
                .branch("Soul",
                        skill("soul_harvest", "Soul Harvest", 3, "Kills by you or your thralls heal 1 heart per rank."),
                        skill("phylactery", "Phylactery", 1, "Once every 10 minutes, survive a killing blow with 2 hearts."))
                .branch("Grave",
                        skill("grave_chill", "Grave Chill", 3, "Thrall hits slow the target for 1s per rank."),
                        skill("death_pact", "Death Pact", 1, "Fallen thralls burst in soul fire, hurting enemies nearby.")));
    }

    @Override
    public void enable(Plugin plugin) {
        super.enable(plugin);
        plugin.getServer().getScheduler().runTaskTimer(plugin, this::steerAll, 10L, 10L);
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.IRON_HOE, "Soul Scythe", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        ItemStack tuned = profile.level() >= 20 && kit.getType() == Material.IRON_HOE ? kit.withType(Material.DIAMOND_HOE) : kit;
        Kits.set(tuned, Enchantment.SHARPNESS, Kits.scale(profile.level(), 1, 5));
        return tuned;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        int count = 2 + profile.rank("legion");
        boolean knights = profile.rank("wither_knights") > 0;
        LivingEntity aimed = aimed(player, 24);
        if (aimed != null) {
            lastTarget.put(player.getUniqueId(), aimed.getUniqueId());
        }
        for (int i = 0; i < count; i++) {
            double angle = Math.PI * 2 * i / count;
            Location spot = player.getLocation().add(Math.cos(angle) * 2, 0, Math.sin(angle) * 2);
            if (!spot.getBlock().isPassable() || !spot.clone().add(0, 1, 0).getBlock().isPassable()) {
                spot = player.getLocation();
            }
            Class<? extends Mob> type = knights ? WitherSkeleton.class : i % 2 == 0 ? Zombie.class : Skeleton.class;
            Mob thrall = player.getWorld().spawn(spot, type, false, mob -> prepare(mob, player));
            owners.put(thrall.getUniqueId(), player.getUniqueId());
            Fx.burst(spot.clone().add(0, 1, 0), Particle.SOUL, 20, 0.4, 0.03);
            UUID id = thrall.getUniqueId();
            plugin.getServer().getScheduler().runTaskLater(plugin, () -> dismiss(id), LIFETIME);
        }
        Fx.sound(player.getLocation(), Sound.ENTITY_EVOKER_PREPARE_SUMMON, 1f, 0.6f);
        Fx.sound(player.getLocation(), Sound.PARTICLE_SOUL_ESCAPE, 1.5f, 0.8f);
        return true;
    }

    private static void prepare(Mob mob, Player owner) {
        mob.setPersistent(false);
        mob.setCanPickupItems(false);
        mob.customName(Text.plain(owner.getName() + "'s Thrall", NamedTextColor.GRAY));
        mob.getPersistentDataContainer().set(THRALL, PersistentDataType.STRING, owner.getUniqueId().toString());
        EntityEquipment equipment = mob.getEquipment();
        if (mob instanceof WitherSkeleton) {
            equipment.setItemInMainHand(new ItemStack(Material.STONE_SWORD));
        } else if (mob instanceof Skeleton) {
            equipment.setItemInMainHand(new ItemStack(Material.BOW));
        }
        for (EquipmentSlot slot : SLOTS) {
            equipment.setDropChance(slot, 0f);
        }
        if (mob instanceof Zombie zombie) {
            zombie.setAdult();
            zombie.setShouldBurnInDay(false);
        }
        if (mob instanceof AbstractSkeleton skeleton) {
            skeleton.setShouldBurnInDay(false);
        }
    }

    private void dismiss(UUID id) {
        if (owners.remove(id) == null) {
            return;
        }
        Entity thrall = plugin.getServer().getEntity(id);
        if (thrall != null && thrall.isValid()) {
            Fx.burst(thrall.getLocation().add(0, 1, 0), Particle.SOUL, 12, 0.3, 0.02);
            thrall.remove();
        }
    }

    @Override
    public void release(Player player) {
        UUID owner = player.getUniqueId();
        owners.entrySet().stream().filter(entry -> entry.getValue().equals(owner)).map(Map.Entry::getKey).toList()
                .forEach(this::dismiss);
        lastTarget.remove(owner);
    }

    @Override
    public void disable() {
        List.copyOf(owners.keySet()).forEach(this::dismiss);
    }

    private UUID ownerOf(Entity entity) {
        return entity == null ? null : owners.get(entity.getUniqueId());
    }

    private boolean friendly(UUID owner, Entity entity) {
        return entity.getUniqueId().equals(owner) || owner.equals(ownerOf(entity));
    }

    private void steerAll() {
        for (Map.Entry<UUID, UUID> entry : List.copyOf(owners.entrySet())) {
            Entity entity = plugin.getServer().getEntity(entry.getKey());
            Player owner = plugin.getServer().getPlayer(entry.getValue());
            if (!(entity instanceof Mob thrall) || thrall.isDead() || owner == null || owner.isDead()) {
                dismiss(entry.getKey());
                continue;
            }
            steer(thrall, owner);
        }
    }

    private void steer(Mob thrall, Player owner) {
        LivingEntity target = thrall.getTarget();
        if (target == null || !target.isValid() || target.isDead() || friendly(owner.getUniqueId(), target)) {
            target = pick(owner);
            thrall.setTarget(target);
        }
        if (target != null) {
            return;
        }
        if (thrall.getWorld() != owner.getWorld() || thrall.getLocation().distanceSquared(owner.getLocation()) > 400) {
            thrall.teleport(owner.getLocation());
        } else if (thrall.getLocation().distanceSquared(owner.getLocation()) > 16) {
            thrall.getPathfinder().moveTo(owner.getLocation(), 1.2);
        }
    }

    private LivingEntity pick(Player owner) {
        UUID remembered = lastTarget.get(owner.getUniqueId());
        if (remembered != null && plugin.getServer().getEntity(remembered) instanceof LivingEntity living
                && living.isValid() && !living.isDead() && living.getWorld() == owner.getWorld()
                && living.getLocation().distanceSquared(owner.getLocation()) < 576 && !friendly(owner.getUniqueId(), living)) {
            return living;
        }
        LivingEntity nearest = null;
        double best = Double.MAX_VALUE;
        for (LivingEntity candidate : owner.getLocation().getNearbyLivingEntities(10)) {
            if (candidate instanceof Monster && !friendly(owner.getUniqueId(), candidate)) {
                double distance = candidate.getLocation().distanceSquared(owner.getLocation());
                if (distance < best) {
                    best = distance;
                    nearest = candidate;
                }
            }
        }
        return nearest;
    }

    private static Entity source(Entity damager) {
        return damager instanceof Projectile projectile && projectile.getShooter() instanceof Entity shooter ? shooter : damager;
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        LivingEntity target = event.getTarget();
        if (target == null) {
            return;
        }
        UUID owner = ownerOf(event.getEntity());
        if (owner != null) {
            if (friendly(owner, target)) {
                event.setCancelled(true);
            }
            return;
        }
        if (target instanceof Player player && is(player) && Tag.ENTITY_TYPES_UNDEAD.isTagged(event.getEntityType())
                && !provoked.contains(event.getEntity().getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        Entity victim = event.getEntity();
        Entity attacker = source(event.getDamager());
        UUID attackerOwner = ownerOf(attacker);
        UUID victimOwner = ownerOf(victim);
        if ((victimOwner != null && victimOwner.equals(attacker.getUniqueId()))
                || (attackerOwner != null && friendly(attackerOwner, victim))) {
            event.setCancelled(true);
            return;
        }
        if (attacker instanceof Player player && is(player)) {
            lastTarget.put(player.getUniqueId(), victim.getUniqueId());
            if (Tag.ENTITY_TYPES_UNDEAD.isTagged(victim.getType())) {
                provoked.add(victim.getUniqueId());
            }
        }
        if (victim instanceof Player player && is(player) && attackerOwner == null && attacker instanceof LivingEntity) {
            lastTarget.put(player.getUniqueId(), attacker.getUniqueId());
        }
        if (attackerOwner != null && victim instanceof LivingEntity living) {
            Player owner = plugin.getServer().getPlayer(attackerOwner);
            int chill = owner == null ? 0 : rank(owner, "grave_chill");
            if (chill > 0) {
                living.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 20 * chill, 0));
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onLethal(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player) || !is(player) || rank(player, "phylactery") <= 0
                || player.getHealth() - event.getFinalDamage() > 0
                || !phylactery.tryStart(player.getUniqueId(), 10 * 60 * 1000L)) {
            return;
        }
        event.setCancelled(true);
        player.setHealth(4);
        Fx.sound(player.getLocation(), Sound.ITEM_TOTEM_USE, 1f, 0.7f);
        Fx.burst(player.getLocation().add(0, 1, 0), Particle.SOUL, 40, 0.5, 0.05);
        player.sendActionBar(Text.plain("Your phylactery shatters.", NamedTextColor.DARK_AQUA));
    }

    @EventHandler(ignoreCancelled = true)
    public void onHeal(EntityRegainHealthEvent event) {
        var reason = event.getRegainReason();
        if (event.getEntity() instanceof Player player && is(player)
                && (reason == EntityRegainHealthEvent.RegainReason.MAGIC || reason == EntityRegainHealthEvent.RegainReason.MAGIC_REGEN)) {
            event.setAmount(event.getAmount() * 0.5);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTransform(EntityTransformEvent event) {
        if (owners.containsKey(event.getEntity().getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDeath(EntityDeathEvent event) {
        LivingEntity dead = event.getEntity();
        provoked.remove(dead.getUniqueId());
        UUID thrallOwner = owners.remove(dead.getUniqueId());
        if (thrallOwner != null) {
            event.getDrops().clear();
            event.setDroppedExp(0);
            Player owner = plugin.getServer().getPlayer(thrallOwner);
            if (owner != null && rank(owner, "death_pact") > 0) {
                Location at = dead.getLocation().add(0, 1, 0);
                Fx.burst(at, Particle.SOUL_FIRE_FLAME, 30, 0.6, 0.05);
                Fx.sound(at, Sound.PARTICLE_SOUL_ESCAPE, 1.5f, 0.6f);
                for (LivingEntity nearby : at.getNearbyLivingEntities(3)) {
                    if (!friendly(thrallOwner, nearby)) {
                        Damage.deal(nearby, 4, owner);
                        nearby.setFireTicks(60);
                    }
                }
            }
            return;
        }
        Player owner = dead.getKiller() != null && is(dead.getKiller()) ? dead.getKiller() : null;
        if (owner == null && dead.getLastDamageCause() instanceof EntityDamageByEntityEvent cause) {
            UUID id = ownerOf(source(cause.getDamager()));
            owner = id == null ? null : plugin.getServer().getPlayer(id);
        }
        if (owner == null) {
            return;
        }
        xp(owner, dead instanceof Monster ? 6 : 2);
        int harvest = rank(owner, "soul_harvest");
        if (harvest > 0) {
            owner.heal(2.0 * harvest);
        }
    }
}
