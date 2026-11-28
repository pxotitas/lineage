package lineage.px.effect;

import io.papermc.paper.registry.RegistryAccess;
import io.papermc.paper.registry.RegistryKey;
import lineage.px.origin.Attributes;
import net.kyori.adventure.key.Key;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Player;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class AttributeEffects {
    private AttributeEffects() {
    }

    public static void apply(Player player, List<Applied> active) {
        Map<String, Double> totals = new LinkedHashMap<>();
        for (Applied applied : active) {
            if (applied.effect().type().equals("attribute") && applied.effect().str("when", null) == null) {
                String op = applied.effect().str("op", "add").toLowerCase(Locale.ROOT);
                totals.merge(applied.effect().key().toLowerCase(Locale.ROOT) + "|" + op, applied.value(), Double::sum);
            }
        }
        totals.forEach((key, value) -> {
            String[] split = key.split("\\|");
            Attribute attribute = attribute(split[0]);
            if (attribute == null) {
                return;
            }
            AttributeModifier.Operation operation = split[1].startsWith("mul")
                    ? AttributeModifier.Operation.ADD_SCALAR : AttributeModifier.Operation.ADD_NUMBER;
            Attributes.set(player, attribute, "fx_" + split[0].replace(':', '_').replace('.', '_') + "_" + split[1], value, operation);
        });
    }

    public static Attribute attribute(String name) {
        String key = name.contains(":") ? name : "minecraft:" + name;
        return RegistryAccess.registryAccess().getRegistry(RegistryKey.ATTRIBUTE).get(Key.key(key));
    }
}
