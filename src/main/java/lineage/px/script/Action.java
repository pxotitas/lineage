package lineage.px.script;

import com.google.gson.JsonObject;

@FunctionalInterface
public interface Action {
    // Returning false stops the script and refunds the cooldown.
    boolean run(ScriptContext context, JsonObject args);
}
