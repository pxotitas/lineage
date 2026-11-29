package lineage.px.script;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lineage.px.content.AbilityDef;
import lineage.px.content.Json;
import lineage.px.effect.Targets;
import lineage.px.origin.OriginClass;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Tameable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScriptContext {
    private final OriginClass origin;
    private final Player player;
    private final AbilityDef ability;

    ScriptContext(OriginClass origin, Player player, AbilityDef ability) {
        this.origin = origin;
        this.player = player;
        this.ability = ability;
    }

    public OriginClass origin() {
        return origin;
    }

    public Player player() {
        return player;
    }

    public AbilityDef ability() {
        return ability;
    }

    // Numbers can be written as-is or as "$name", which reads the ability param of that name
    // (base value plus every tree node that adds to it).
    public double num(JsonObject args, String key, double fallback) {
        JsonElement value = args.get(key);
        if (value == null || value.isJsonNull()) {
            return fallback;
        }
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isString() && value.getAsString().startsWith("$")) {
            return origin.param(player, ability, value.getAsString().substring(1), fallback);
        }
        return Json.num(args, key, fallback);
    }

    public String str(JsonObject args, String key, String fallback) {
        return Json.str(args, key, fallback);
    }

    public LivingEntity aimed(JsonObject args) {
        Entity target = player.getTargetEntity((int) num(args, "range", 16), false);
        return target instanceof LivingEntity living && !living.isDead() ? living : null;
    }

    public Location aimedPoint(JsonObject args) {
        LivingEntity target = aimed(args);
        if (target != null) {
            return target.getLocation();
        }
        Block block = player.getTargetBlockExact((int) num(args, "range", 16));
        return block == null ? null : block.getLocation().add(0.5, 1, 0.5);
    }

    // null means a required target was missing, so the script should stop.
    public List<LivingEntity> targets(JsonObject args) {
        String mode = str(args, "target", "self").toLowerCase(Locale.ROOT);
        List<LivingEntity> found = new ArrayList<>();
        switch (mode) {
            case "self" -> found.add(player);
            case "aimed" -> {
                LivingEntity target = aimed(args);
                if (target == null) {
                    return Json.bool(args, "optional", false) ? found : null;
                }
                found.add(target);
            }
            case "area", "aimed_area" -> {
                Location center = mode.equals("area") ? player.getLocation() : aimedPoint(args);
                if (center == null) {
                    return Json.bool(args, "optional", false) ? found : null;
                }
                double radius = num(args, "radius", 5);
                for (Entity entity : center.getWorld().getNearbyEntities(center, radius, radius, radius)) {
                    if (entity instanceof LivingEntity living && hostileTo(living, args)) {
                        found.add(living);
                    }
                }
                if (Json.bool(args, "include_self", false)) {
                    found.add(player);
                }
            }
            default -> {
                return null;
            }
        }
        return found;
    }

    private boolean hostileTo(LivingEntity living, JsonObject args) {
        if (living.equals(player) || living.isDead()) {
            return false;
        }
        if (living instanceof Player && !Json.bool(args, "players", false)) {
            return false;
        }
        if (Json.bool(args, "player_only", false) && !(living instanceof Player)) {
            return false;
        }
        if (living instanceof Tameable pet && player.equals(pet.getOwner())) {
            return false;
        }
        return Targets.matches(str(args, "vs", "any"), living);
    }

    public Location origin(LivingEntity target) {
        return target.getLocation().add(0, target.getHeight() / 2, 0);
    }
}
