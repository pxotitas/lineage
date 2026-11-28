package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import arcana.px.util.Damage;
import org.bukkit.entity.LivingEntity;

public final class LightningAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        var targets = context.targets(args);
        if (targets == null) {
            return false;
        }
        double amount = context.num(args, "amount", 6);
        for (LivingEntity target : targets) {
            target.getWorld().strikeLightningEffect(target.getLocation());
            Damage.deal(target, amount, context.player());
        }
        return !targets.isEmpty();
    }
}
