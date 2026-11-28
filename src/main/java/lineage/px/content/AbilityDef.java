package lineage.px.content;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import lineage.px.bind.Bind;

import java.util.List;
import java.util.Map;

public record AbilityDef(String id, String name, String description, double cooldown, Bind bind, Bind emptyHandBind,
                         String unlock, Boolean kitless, Map<String, Double> params, List<NodeDef> nodes,
                         JsonArray script) {
    public static AbilityDef of(JsonObject raw) {
        Bind bind = Bind.parse(Json.str(raw, "bind", "F"), Bind.F);
        return new AbilityDef(
                Json.str(raw, "id", ""),
                Json.str(raw, "name", Json.str(raw, "id", "?")),
                Json.str(raw, "description", ""),
                Json.num(raw, "cooldown", 10),
                bind,
                Bind.parse(Json.str(raw, "empty_hand_bind", null), bind == Bind.SHIFT_RMB ? Bind.SHIFT_F : bind),
                Json.str(raw, "unlock", null),
                raw.has("kitless") && !raw.get("kitless").isJsonNull() ? raw.get("kitless").getAsBoolean() : null,
                Json.numbers(raw, "params"),
                Json.objects(raw, "tree").stream().map(NodeDef::of).toList(),
                raw.get("script") instanceof JsonArray array ? array : null);
    }
}
