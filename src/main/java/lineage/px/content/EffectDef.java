package lineage.px.content;

import com.google.gson.JsonObject;

import java.util.List;

public record EffectDef(String type, JsonObject raw) {
    private static final List<String> TYPES = List.of("attribute", "param", "potion", "damage", "resist",
            "on_hit", "lifesteal", "on_kill", "on_cast", "xp", "cooldown");

    public static EffectDef of(JsonObject raw) {
        for (String type : TYPES) {
            if (raw.has(type)) {
                return new EffectDef(type, raw);
            }
        }
        return new EffectDef("unknown", raw);
    }

    public String str(String key, String fallback) {
        return Json.str(raw, key, fallback);
    }

    public double num(String key, double fallback) {
        return Json.num(raw, key, fallback);
    }

    // {"damage": 0.05} is short for {"damage": "", "per_rank": 0.05}.
    public double perRank() {
        return num("per_rank", num("value", num(type, 0)));
    }

    public String key() {
        var value = raw.get(type);
        return value == null || !value.isJsonPrimitive() || value.getAsJsonPrimitive().isNumber() ? "" : value.getAsString();
    }
}
