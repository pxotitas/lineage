package lineage.px.script.actions;

import com.google.gson.JsonObject;
import lineage.px.script.Action;
import lineage.px.script.ScriptContext;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import java.util.Locale;

public final class SoundAction implements Action {
    @Override
    public boolean run(ScriptContext context, JsonObject args) {
        Sound sound = Registry.SOUNDS.get(NamespacedKey.minecraft(context.str(args, "sound", "entity.player.attack.sweep").toLowerCase(Locale.ROOT)));
        if (sound != null) {
            context.player().getWorld().playSound(context.player().getLocation(), sound,
                    (float) context.num(args, "volume", 1), (float) context.num(args, "pitch", 1));
        }
        return true;
    }
}
