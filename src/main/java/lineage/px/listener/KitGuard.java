package lineage.px.listener;

import lineage.px.origin.Kits;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Allay;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerArmorStandManipulateEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

// Lineage items can be asked for again from /class, so they must never leave their owner's inventory.
public final class KitGuard implements Listener {
    private static boolean personal(Inventory top) {
        return top.getType() == InventoryType.CRAFTING || top.getType() == InventoryType.CREATIVE;
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onDrop(PlayerDropItemEvent event) {
        if (Kits.isKit(event.getItemDrop().getItemStack())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }
        ItemStack hotbar = event.getClick() == ClickType.NUMBER_KEY ? player.getInventory().getItem(event.getHotbarButton())
                : event.getClick() == ClickType.SWAP_OFFHAND ? player.getInventory().getItemInOffHand() : null;
        boolean cursor = Kits.isKit(event.getCursor());
        boolean current = Kits.isKit(event.getCurrentItem());
        boolean swapped = Kits.isKit(hotbar);
        if (!cursor && !current && !swapped) {
            return;
        }
        InventoryAction action = event.getAction();
        if (action.name().contains("BUNDLE")
                || (cursor && (action == InventoryAction.DROP_ALL_CURSOR || action == InventoryAction.DROP_ONE_CURSOR))
                || (current && (action == InventoryAction.DROP_ALL_SLOT || action == InventoryAction.DROP_ONE_SLOT))) {
            event.setCancelled(true);
            return;
        }
        Inventory top = event.getView().getTopInventory();
        if (personal(top)) {
            return;
        }
        boolean inTop = top.equals(event.getClickedInventory());
        if ((inTop && (cursor || swapped)) || (!inTop && event.isShiftClick() && current)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onDrag(InventoryDragEvent event) {
        Inventory top = event.getView().getTopInventory();
        if (Kits.isKit(event.getOldCursor()) && !personal(top)
                && event.getRawSlots().stream().anyMatch(slot -> slot < top.getSize())) {
            event.setCancelled(true);
        }
    }

    // Clears lineage items stashed in containers before this guard existed.
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onOpen(InventoryOpenEvent event) {
        Inventory top = event.getView().getTopInventory();
        if (personal(top) || top.getHolder() instanceof Player) {
            return;
        }
        for (int slot = 0; slot < top.getSize(); slot++) {
            if (Kits.isKit(top.getItem(slot))) {
                top.setItem(slot, null);
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPickup(EntityPickupItemEvent event) {
        Item item = event.getItem();
        if (!Kits.isKit(item.getItemStack())) {
            return;
        }
        UUID owner = item.getOwner();
        if (owner == null || !owner.equals(event.getEntity().getUniqueId())) {
            event.setCancelled(true);
            item.remove();
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onEntity(PlayerInteractEntityEvent event) {
        Entity clicked = event.getRightClicked();
        if ((clicked instanceof ItemFrame || clicked instanceof Allay)
                && Kits.isKit(event.getPlayer().getInventory().getItem(event.getHand()))) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onArmorStand(PlayerArmorStandManipulateEvent event) {
        if (Kits.isKit(event.getPlayerItem())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onBlock(PlayerInteractEvent event) {
        Block block = event.getClickedBlock();
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK || block == null || !Kits.isKit(event.getItem())) {
            return;
        }
        Material type = block.getType();
        if (type == Material.DECORATED_POT || type == Material.FLOWER_POT || type.name().endsWith("_SHELF")
                || type == Material.COMPOSTER || type == Material.CHISELED_BOOKSHELF) {
            event.setUseInteractedBlock(Event.Result.DENY);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onPlace(org.bukkit.event.block.BlockPlaceEvent event) {
        if (Kits.isKit(event.getItemInHand())) {
            event.setCancelled(true);
        }
    }
}
