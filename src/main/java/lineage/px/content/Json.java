package lineage.px.content;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.Strictness;
import com.google.gson.stream.JsonReader;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Json {
    private Json() {
    }

    public static JsonObject read(Path path) throws IOException {
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            JsonReader json = new JsonReader(reader);
            json.setStrictness(Strictness.LENIENT);
            JsonElement element = JsonParser.parseReader(json);
            if (!element.isJsonObject()) {
                throw new IOException("expected an object at the top of " + path.getFileName());
            }
            return element.getAsJsonObject();
        }
    }

    public static String str(JsonObject object, String key, String fallback) {
        JsonElement value = object.get(key);
        return value == null || value.isJsonNull() ? fallback : value.getAsString();
    }

    public static double num(JsonObject object, String key, double fallback) {
        JsonElement value = object.get(key);
        return value == null || value.isJsonNull() || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()
                ? fallback : value.getAsDouble();
    }

    public static int integer(JsonObject object, String key, int fallback) {
        return (int) Math.round(num(object, key, fallback));
    }

    public static boolean bool(JsonObject object, String key, boolean fallback) {
        JsonElement value = object.get(key);
        return value == null || value.isJsonNull() ? fallback : value.getAsBoolean();
    }

    public static List<String> strings(JsonObject object, String key) {
        List<String> list = new ArrayList<>();
        JsonElement value = object.get(key);
        if (value == null || value.isJsonNull()) {
            return list;
        }
        if (value.isJsonArray()) {
            value.getAsJsonArray().forEach(element -> list.add(element.getAsString()));
        } else {
            list.add(value.getAsString());
        }
        return list;
    }

    public static List<JsonObject> objects(JsonObject object, String key) {
        List<JsonObject> list = new ArrayList<>();
        JsonElement value = object.get(key);
        if (value instanceof JsonArray array) {
            array.forEach(element -> {
                if (element.isJsonObject()) {
                    list.add(element.getAsJsonObject());
                }
            });
        }
        return list;
    }

    public static Map<String, Double> numbers(JsonObject object, String key) {
        Map<String, Double> map = new LinkedHashMap<>();
        if (object.get(key) instanceof JsonObject numbers) {
            numbers.entrySet().forEach(entry -> {
                if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isNumber()) {
                    map.put(entry.getKey(), entry.getValue().getAsDouble());
                }
            });
        }
        return map;
    }
}
