package lineage.px.content;

import com.google.gson.JsonObject;

import java.util.List;

public record NodeDef(String id, String name, String description, int max, int cost, int row, int col,
                      List<String> requires, int level, String unlocks, List<EffectDef> effects) {
    public static NodeDef of(JsonObject raw) {
        List<String> pos = raw.has("pos") ? Json.strings(raw, "pos") : List.of("0", "0");
        return new NodeDef(
                Json.str(raw, "id", ""),
                Json.str(raw, "name", Json.str(raw, "id", "?")),
                Json.str(raw, "description", ""),
                Math.max(1, Json.integer(raw, "max", 1)),
                Math.max(1, Json.integer(raw, "cost", 1)),
                (int) Double.parseDouble(pos.get(0)),
                (int) Double.parseDouble(pos.size() > 1 ? pos.get(1) : "0"),
                Json.strings(raw, "requires"),
                Json.integer(raw, "level", 1),
                Json.str(raw, "unlocks", null),
                Json.objects(raw, "effects").stream().map(EffectDef::of).toList());
    }
}
