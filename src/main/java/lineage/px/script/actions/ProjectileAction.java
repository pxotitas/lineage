package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Projectile;
import java.util.Locale;

public final class ProjectileAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        EntityType type;
        try {
            type = EntityType.valueOf(context.str(args, "entity", "snowball").toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return false;
        }
        Class<?> kind = type.getEntityClass();
        if (kind == null || !Projectile.class.isAssignableFrom(kind)) {
            return false;
        }
        @SuppressWarnings("unchecked")
        int count = Math.max(1, Math.min(12, (int) context.num(args, "count", 1)));
        for (int i = 0; i < count; i++) {
            Projectile shot = context.player().launchProjectile((Class<? extends Projectile>) kind,
                    context.player().getLocation().getDirection().multiply(context.num(args, "speed", 1.5)));
            shot.setShooter(context.player());
        }
        return true;
    }
}
