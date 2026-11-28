package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Tameable;
import java.util.Locale;

public final class SummonAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        EntityType type;
        try {
            type = EntityType.valueOf(context.str(args, "entity", "wolf").toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return false;
        }
        if (type.getEntityClass() == null || !Mob.class.isAssignableFrom(type.getEntityClass())) {
            return false;
        }
        int count = (int) context.num(args, "count", 1);
        long ticks = Math.round(context.num(args, "seconds", 20) * 20);
        Location at = context.player().getLocation();
        for (int i = 0; i < count; i++) {
            Entity entity = at.getWorld().spawn(at, type.getEntityClass(), false, spawned -> {
                spawned.setPersistent(false);
                if (spawned instanceof Tameable pet) {
                    pet.setOwner(context.player());
                }
            });
            entity.getScheduler().runDelayed(context.origin().pluginRef(), task -> entity.remove(), null, Math.max(1, ticks));
        }
        return true;
    }
}
