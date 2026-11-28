package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import lineage.px.effect.EffectListener;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public final class PotionAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        var targets = context.targets(args);
        if (targets == null) {
            return false;
        }
        PotionEffectType type = EffectListener.potion(context.str(args, "effect", "speed"));
        if (type == null) {
            return true;
        }
        int ticks = (int) Math.round(context.num(args, "seconds", 5) * 20);
        int amplifier = (int) context.num(args, "amplifier", 0);
        for (LivingEntity target : targets) {
            target.addPotionEffect(new PotionEffect(type, ticks, amplifier));
        }
        return true;
    }
}
