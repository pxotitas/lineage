package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;

public final class LaunchAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        var targets = context.targets(args);
        if (targets == null) {
            return false;
        }
        double power = context.num(args, "power", 1);
        double up = context.num(args, "up", 0.5);
        for (LivingEntity target : targets) {
            Vector away = target.equals(context.player()) ? context.player().getLocation().getDirection()
                    : target.getLocation().toVector().subtract(context.player().getLocation().toVector());
            if (away.lengthSquared() < 1.0E-4) {
                away = new Vector(0, 0, 0);
            } else {
                away.setY(0).normalize();
            }
            target.setVelocity(away.multiply(power).setY(up));
        }
        return true;
    }
}
