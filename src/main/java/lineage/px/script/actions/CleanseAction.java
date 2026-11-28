package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public final class CleanseAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        var targets = context.targets(args);
        if (targets == null) {
            return false;
        }
        for (LivingEntity target : targets) {
            for (PotionEffect effect : target.getActivePotionEffects()) {
                if (effect.getType().getEffectCategory() == PotionEffectType.Category.HARMFUL) {
                    target.removePotionEffect(effect.getType());
                }
            }
            target.setFireTicks(0);
            target.setFreezeTicks(0);
        }
        return true;
    }
}
