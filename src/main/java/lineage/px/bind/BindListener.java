package lineage.px.bind;

import lineage.px.Lineage;
import lineage.px.content.AbilityDef;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.inventory.EquipmentSlot;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class BindListener implements Listener {
    private static final long DOUBLE_SNEAK_MS = 350;
    private final Lineage lineage;
    private final Map<UUID, Long> lastSneak = new HashMap<>();

    public BindListener(Lineage lineage) {
        this.lineage = lineage;
    }

    @EventHandler(ignoreCancelled = true)
    public void onSwap(PlayerSwapHandItemsEvent event) {
        Player player = event.getPlayer();
        boolean holdingKit = lineage.classOf(player).map(origin -> Kits.isKit(player.getInventory().getItemInMainHand(), origin.id()))
                .orElse(false);
        if (fire(player, player.isSneaking() ? Bind.SHIFT_F : Bind.F) || holdingKit) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onInteract(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND || !event.getPlayer().isSneaking() || event.getAction() == Action.PHYSICAL) {
            return;
        }
        Bind bind = event.getAction().isLeftClick() ? Bind.SHIFT_LMB : Bind.SHIFT_RMB;
        if (fire(event.getPlayer(), bind)) {
            event.setUseItemInHand(Event.Result.DENY);
            event.setUseInteractedBlock(Event.Result.DENY);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onSneak(PlayerToggleSneakEvent event) {
        if (!event.isSneaking()) {
            return;
        }
        long now = System.currentTimeMillis();
        Long last = lastSneak.put(event.getPlayer().getUniqueId(), now);
        if (last != null && now - last <= DOUBLE_SNEAK_MS) {
            lastSneak.remove(event.getPlayer().getUniqueId());
            fire(event.getPlayer(), Bind.DOUBLE_SNEAK);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        lastSneak.remove(event.getPlayer().getUniqueId());
    }

    private boolean fire(Player player, Bind bind) {
        OriginClass origin = lineage.classOf(player).orElse(null);
        if (origin != null) {
            AbilityDef chosen = find(player, origin, bind, false);
            // Shift + right click in the air with both hands empty sends nothing to the server,
            // so those abilities answer to their empty-hand bind (Shift + F by default) as well.
            if (chosen == null && player.getInventory().getItemInMainHand().isEmpty()) {
                chosen = find(player, origin, bind, true);
            }
            if (chosen != null) {
                origin.trigger(player, chosen);
                return true;
            }
        }
        return lineage.fireExternalBind(player, bind);
    }

    private static AbilityDef find(Player player, OriginClass origin, Bind bind, boolean emptyHand) {
        for (AbilityDef ability : origin.abilities()) {
            Bind current = Binds.of(player, ability);
            boolean matches = emptyHand ? current == Bind.SHIFT_RMB && ability.emptyHandBind() == bind && bind != Bind.SHIFT_RMB
                    : current == bind;
            if (matches && origin.unlocked(player, ability) && origin.canCast(player, ability)) {
                return ability;
            }
        }
        return null;
    }
}
