package lineage.px.listener;

import arcana.px.api.EnchantProcEvent;
import arcana.px.util.Cooldowns;
import lineage.px.Lineage;
import lineage.px.data.Progression;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public final class AffinityListener implements Listener {
    private final Lineage lineage;
    private final Cooldowns throttle = new Cooldowns();

    public AffinityListener(Lineage lineage) {
        this.lineage = lineage;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onProc(EnchantProcEvent event) {
        lineage.classOf(event.getPlayer()).ifPresent(origin -> {
            if (origin.affinities().contains(event.enchant().id()) && throttle.tryStart(event.getPlayer().getUniqueId(), 1000)) {
                Progression.grant(event.getPlayer(), 3);
            }
        });
    }
}
