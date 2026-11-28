package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;


public final class ShieldAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        context.origin().shield(context.player(), context.num(args, "amount", 4),
                (int) Math.round(context.num(args, "seconds", 10) * 20));
        return true;
    }
}
