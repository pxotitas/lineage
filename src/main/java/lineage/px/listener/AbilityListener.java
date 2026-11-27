package lineage.px.listener;

import lineage.px.Lineage;
import lineage.px.origin.Kits;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public final class AbilityListener implements Listener {
    private final Lineage lineage;

    public AbilityListener(Lineage lineage) {
        this.lineage = lineage;
    }

    @EventHandler(ignoreCancelled = true)
    public void onSwap(PlayerSwapHandItemsEvent event) {
        Player player = event.getPlayer();
        lineage.classOf(player).ifPresent(origin -> {
            if (Kits.isKit(player.getInventory().getItemInMainHand(), origin.id())) {
                event.setCancelled(true);
                origin.trigger(player);
            }
        });
    }
}
