package lineage.px.listener;

import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.LineagePlugin;
import lineage.px.data.Profile;
import lineage.px.menu.ClassSelectMenu;
import lineage.px.origin.Kits;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Iterator;

public final class SessionListener implements Listener {
    private final LineagePlugin plugin;
    private final Lineage lineage;

    public SessionListener(LineagePlugin plugin, Lineage lineage) {
        this.plugin = plugin;
        this.lineage = lineage;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        if (lineage.classOf(player).isPresent()) {
            lineage.classOf(player).get().refresh(player);
            return;
        }
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            if (player.isOnline() && !Profile.of(player).hasClass()) {
                player.sendMessage(Text.info(plugin.language().text(player, "messages.choose_lineage", "Choose your lineage with /class.")));
                new ClassSelectMenu(lineage, player).open(player);
            }
        }, 40L);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onRespawn(PlayerRespawnEvent event) {
        if (event.isBedSpawn() || event.isAnchorSpawn()) {
            return;
        }
        lineage.classOf(event.getPlayer()).ifPresent(origin -> {
            Location home = lineage.homelands().get(origin);
            if (home != null) {
                event.setRespawnLocation(home);
            }
        });
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDeath(PlayerDeathEvent event) {
        if (event.getKeepInventory()) {
            return;
        }
        Iterator<ItemStack> drops = event.getDrops().iterator();
        while (drops.hasNext()) {
            ItemStack item = drops.next();
            if (Kits.isKit(item)) {
                drops.remove();
                event.getItemsToKeep().add(item);
            }
        }
    }
}
