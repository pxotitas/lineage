package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.LivingEntity;

public final class HealAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        var targets = context.targets(args);
        if (targets == null) {
            return false;
        }
        double amount = context.num(args, "amount", 4);
        for (LivingEntity target : targets) {
            var max = target.getAttribute(Attribute.MAX_HEALTH);
            target.setHealth(Math.min(max == null ? 20 : max.getValue(), target.getHealth() + amount));
        }
        return true;
    }
}
