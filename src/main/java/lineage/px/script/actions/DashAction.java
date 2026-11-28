package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.util.Vector;

public final class DashAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        Vector direction = context.player().getLocation().getDirection();
        if (args.has("flat") && args.get("flat").getAsBoolean()) {
            direction.setY(0).normalize();
        }
        context.player().setVelocity(direction.multiply(context.num(args, "power", 1.4))
                .add(new Vector(0, context.num(args, "up", 0.2), 0)));
        context.player().setFallDistance(0);
        return true;
    }
}
