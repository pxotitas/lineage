package lineage.px.script;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lineage.px.content.AbilityDef;
import lineage.px.content.Json;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import lineage.px.script.actions.Actions;
import org.bukkit.entity.Player;

public final class ScriptAbility {
    private ScriptAbility() {
    }

    // Runs the actions in order. An action with "requires": "<node>" only runs once that node is learned.
    // If an action can't find its target the script stops; the cooldown only starts if something already ran.
    public static boolean run(OriginClass origin, Player player, AbilityDef ability) {
        ScriptContext context = new ScriptContext(origin, player, ability);
        Profile profile = Profile.of(player);
        boolean any = false;
        for (JsonElement element : ability.script()) {
            if (!element.isJsonObject()) {
                continue;
            }
            JsonObject args = element.getAsJsonObject();
            String required = Json.str(args, "requires", null);
            if (required != null && profile.rank(required) <= 0) {
                continue;
            }
            Action action = Actions.get(Json.str(args, "do", ""));
            if (action == null) {
                continue;
            }
            if (!action.run(context, args)) {
                return any;
            }
            any = true;
        }
        return any;
    }
}
