package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.entity.LivingEntity;

public final class FreezeAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        var targets = context.targets(args);
        if (targets == null) {
            return false;
        }
        int ticks = (int) Math.round(context.num(args, "seconds", 4) * 20);
        for (LivingEntity target : targets) {
            target.setFreezeTicks(target.getMaxFreezeTicks() + ticks);
        }
        return true;
    }
}
