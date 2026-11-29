package lineage.px.origins;

import arcana.px.util.Fx;
import io.papermc.paper.event.entity.EntityLoadCrossbowEvent;
import lineage.px.data.Profile;
import lineage.px.origin.Attributes;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import lineage.px.world.PlacedOres;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.CrossbowMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class Gunslinger extends OriginClass {
    private static final Set<Biome> DUSTY = Set.of(Biome.BADLANDS, Biome.ERODED_BADLANDS, Biome.WOODED_BADLANDS, Biome.DESERT);
    private final NamespacedKey dynamite = new NamespacedKey("lineage", "dynamite");
    private final NamespacedKey infiniteArrow = new NamespacedKey("lineage", "gunslinger_infinite_arrow");
    private final Map<UUID, PendingAmmo> pendingAmmo = new HashMap<>();

    private record PendingAmmo(EquipmentSlot hand, ItemStack displaced) {
    }

    private boolean temporary(ItemStack item) {
        return item != null && item.getType() == Material.ARROW
                && item.getItemMeta().getPersistentDataContainer().has(infiniteArrow, PersistentDataType.BYTE);
    }

    private ItemStack hand(Player player, EquipmentSlot slot) {
        return slot == EquipmentSlot.OFF_HAND ? player.getInventory().getItemInOffHand()
                : player.getInventory().getItemInMainHand();
    }

    private void hand(Player player, EquipmentSlot slot, ItemStack item) {
        if (slot == EquipmentSlot.OFF_HAND) {
            player.getInventory().setItemInOffHand(item);
        } else {
            player.getInventory().setItemInMainHand(item);
        }
    }

    private void supplyArrow(Player player, EquipmentSlot crossbowHand) {
        UUID id = player.getUniqueId();
        if (pendingAmmo.containsKey(id)) {
            return;
        }
        EquipmentSlot ammoHand = crossbowHand == EquipmentSlot.HAND ? EquipmentSlot.OFF_HAND : EquipmentSlot.HAND;
        ItemStack displaced = hand(player, ammoHand);
        displaced = displaced == null || displaced.isEmpty() ? null : displaced.clone();
        ItemStack arrow = new ItemStack(Material.ARROW);
        arrow.editMeta(meta -> meta.getPersistentDataContainer().set(infiniteArrow, PersistentDataType.BYTE, (byte) 1));
        hand(player, ammoHand, arrow);
        PendingAmmo pending = new PendingAmmo(ammoHand, displaced);
        pendingAmmo.put(id, pending);
        // If the player cancels the draw without swapping items, don't leave a fake arrow behind.
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            if (pendingAmmo.get(id) == pending) {
                clearTemporaryAmmo(player, pending);
            }
        }, 100L);
    }

    private void clearTemporaryAmmo(Player player, PendingAmmo pending) {
        pendingAmmo.remove(player.getUniqueId(), pending);
        ItemStack held = hand(player, pending.hand());
        if (temporary(held)) {
            hand(player, pending.hand(), pending.displaced());
        } else {
            for (int slot = 0; slot < player.getInventory().getStorageContents().length; slot++) {
                if (temporary(player.getInventory().getItem(slot))) {
                    player.getInventory().setItem(slot, null);
                }
            }
            if (temporary(player.getInventory().getItemInOffHand())) {
                player.getInventory().setItemInOffHand(null);
            }
            if (pending.displaced() != null) {
                Map<Integer, ItemStack> leftovers = player.getInventory().addItem(pending.displaced().clone());
                leftovers.values().forEach(item -> player.getWorld().dropItemNaturally(player.getLocation(), item));
            }
        }
        player.updateInventory();
    }

    private void clearTemporaryAmmo(Player player) {
        PendingAmmo pending = pendingAmmo.get(player.getUniqueId());
        if (pending != null) {
            clearTemporaryAmmo(player, pending);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onCrossbowUse(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        Player player = event.getPlayer();
        if (!is(player) || !Kits.isKit(event.getItem(), id()) || event.getItem().getType() != Material.CROSSBOW
                || !(event.getItem().getItemMeta() instanceof CrossbowMeta meta) || meta.hasChargedProjectiles()) {
            return;
        }
        supplyArrow(player, event.getHand());
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onCrossbowLoad(EntityLoadCrossbowEvent event) {
        if (!(event.getEntity() instanceof Player player) || !is(player)
                || !Kits.isKit(event.getCrossbow(), id())) {
            return;
        }
        PendingAmmo pending = pendingAmmo.get(player.getUniqueId());
        if (pending == null) {
            return;
        }
        // Keep the temporary arrow from being consumed; remove it ourselves once the
        // crossbow has copied the projectile into its charged-projectiles component.
        event.setConsumeItem(false);
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> clearTemporaryAmmo(player, pending), 1L);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onShoot(EntityShootBowEvent event) {
        if (event.getEntity() instanceof Player player && is(player)
                && Kits.isKit(event.getBow(), id()) && event.getProjectile() instanceof AbstractArrow arrow) {
            // Creative-mode arrows cannot be picked up; match that behavior for the infinite-ammo kit.
            arrow.setPickupStatus(AbstractArrow.PickupStatus.DISALLOWED);
        }
    }

    @EventHandler
    public void onSlotChange(PlayerItemHeldEvent event) {
        if (pendingAmmo.containsKey(event.getPlayer().getUniqueId())) {
            clearTemporaryAmmo(event.getPlayer());
        }
    }

    @EventHandler
    public void onHandSwap(PlayerSwapHandItemsEvent event) {
        if (pendingAmmo.containsKey(event.getPlayer().getUniqueId())) {
            clearTemporaryAmmo(event.getPlayer());
        }
    }

    @EventHandler
    public void onDropTemporaryArrow(PlayerDropItemEvent event) {
        if (temporary(event.getItemDrop().getItemStack())) {
            event.setCancelled(true);
            clearTemporaryAmmo(event.getPlayer());
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        clearTemporaryAmmo(event.getPlayer());
    }

    @Override
    public void release(Player player) {
        clearTemporaryAmmo(player);
    }

    @Override
    public void disable() {
        for (UUID id : Set.copyOf(pendingAmmo.keySet())) {
            Player player = plugin.getServer().getPlayer(id);
            if (player != null) {
                clearTemporaryAmmo(player);
            } else {
                pendingAmmo.remove(id);
            }
        }
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        Kits.set(kit, Enchantment.QUICK_CHARGE, Kits.scale(profile.level(), 1, 3));
        Kits.set(kit, Enchantment.PIERCING, Kits.scale(profile.level(), 1, 4));
        return kit;
    }

    @Override
    protected void attributes(Player player, Profile profile) {
        Attributes.add(player, Attribute.MAX_HEALTH, "gunslinger_health", param(player, "health", -2));
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        int sticks = (int) param(player, "dynamite.sticks", 1);
        float power = (float) param(player, "dynamite.power", 3);
        int fuse = (int) param(player, "dynamite.fuse", 24);
        Location from = player.getEyeLocation();
        for (int i = 0; i < sticks; i++) {
            Vector direction = from.getDirection().rotateAroundY(Math.toRadians((i - (sticks - 1) / 2.0) * 12));
            from.getWorld().spawn(from, TNTPrimed.class, tnt -> {
                tnt.setFuseTicks(Math.max(5, fuse));
                tnt.setYield(power);
                tnt.setSource(player);
                tnt.setVelocity(direction.multiply(1.1).add(new Vector(0, 0.2, 0)));
                tnt.getPersistentDataContainer().set(dynamite, PersistentDataType.STRING, player.getUniqueId().toString());
            });
        }
        Fx.sound(from, Sound.ENTITY_TNT_PRIMED, 1f, 1.3f);
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (profile.rank("drifter") > 0 && inBiome(player, DUSTY)) {
            effect(player, PotionEffectType.SPEED, 0);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onExplode(EntityExplodeEvent event) {
        if (event.getEntity().getPersistentDataContainer().has(dynamite)) {
            event.blockList().clear();
            Fx.burst(event.getLocation(), Particle.LARGE_SMOKE, 20, 0.8, 0.05);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        String owner = event.getDamager().getPersistentDataContainer().get(dynamite, PersistentDataType.STRING);
        if (owner != null) {
            if (event.getEntity().getUniqueId().equals(UUID.fromString(owner))) {
                event.setCancelled(true);
            }
            return;
        }
        if (!(event.getDamager() instanceof AbstractArrow arrow) || !(arrow.getShooter() instanceof Player player)
                || !is(player) || !(event.getEntity() instanceof LivingEntity target)) {
            return;
        }
        double bonus = param(player, "bolt_bonus", 0.25);
        double headshot = param(player, "headshot_bonus", 0);
        if (headshot > 0 && arrow.getLocation().getY() >= target.getEyeLocation().getY() - 0.35) {
            bonus += headshot;
            Fx.burst(target.getEyeLocation(), Particle.CRIT, 12, 0.2, 0.2);
            Fx.sound(target.getEyeLocation(), Sound.BLOCK_ANVIL_LAND, 0.4f, 2f);
        }
        event.setDamage(event.getDamage() * (1 + bonus));
        xp(player, 2);
    }

    @EventHandler(ignoreCancelled = true)
    public void onGold(BlockDropItemEvent event) {
        Material type = event.getBlockState().getType();
        if ((type == Material.GOLD_ORE || type == Material.DEEPSLATE_GOLD_ORE) && is(event.getPlayer())
                && !event.getItems().isEmpty() && !PlacedOres.placed(event.getBlock())) {
            ItemStack stack = event.getItems().getFirst().getItemStack();
            stack.setAmount(Math.min(stack.getMaxStackSize(), stack.getAmount() + 1));
            event.getItems().getFirst().setItemStack(stack);
            xp(event.getPlayer(), 3);
        }
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer == null || !is(killer) || !(event.getEntity() instanceof Monster)) {
            return;
        }
        xp(killer, 6);
        if (rank(killer, "getaway") > 0) {
            killer.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 60, 1));
        }
    }
}
