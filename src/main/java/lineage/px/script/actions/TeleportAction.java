package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

public final class TeleportAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        Player player = context.player();
        int range = (int) context.num(args, "range", 12);
        Block hit = player.getTargetBlockExact(range);
        Location to = hit == null ? player.getEyeLocation().add(player.getLocation().getDirection().multiply(range))
                : hit.getLocation().add(0.5, 1, 0.5);
        if (!to.getBlock().isPassable() || !to.clone().add(0, 1, 0).getBlock().isPassable()) {
            return false;
        }
        to.setDirection(player.getLocation().getDirection());
        player.teleport(to, PlayerTeleportEvent.TeleportCause.PLUGIN);
        player.setFallDistance(0);
        return true;
    }
}
