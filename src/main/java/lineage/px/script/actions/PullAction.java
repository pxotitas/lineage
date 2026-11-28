package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;

public final class PullAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        var targets = context.targets(args);
        if (targets == null) {
            return false;
        }
        double power = context.num(args, "power", 0.8);
        Vector center = context.player().getLocation().toVector();
        for (LivingEntity target : targets) {
            Vector pull = center.clone().subtract(target.getLocation().toVector());
            if (pull.lengthSquared() > 1.0E-4) {
                target.setVelocity(pull.normalize().multiply(power).setY(0.25));
            }
        }
        return true;
    }
}
