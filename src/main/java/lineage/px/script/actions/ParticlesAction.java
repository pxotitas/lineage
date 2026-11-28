package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Registry;
import org.bukkit.entity.LivingEntity;
import java.util.Locale;

public final class ParticlesAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        Particle particle = Registry.PARTICLE_TYPE.get(NamespacedKey.minecraft(context.str(args, "particle", "cloud").toLowerCase(Locale.ROOT)));
        if (particle == null || particle.getDataType() != Void.class) {
            return true;
        }
        var targets = context.targets(args);
        if (targets == null) {
            return true;
        }
        int count = (int) context.num(args, "count", 20);
        double spread = context.num(args, "spread", 0.5);
        for (LivingEntity target : targets) {
            Location at = context.origin(target);
            at.getWorld().spawnParticle(particle, at, count, spread, spread, spread, context.num(args, "speed", 0.02));
        }
        return true;
    }
}
