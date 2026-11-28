package lineage.px.menu;

import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.origin.OriginClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.ArrayList;
import java.util.List;

public final class ClassLore {
    private ClassLore() {
    }

    public static List<Component> of(OriginClass origin) {
        List<Component> lore = new ArrayList<>();
        origin.description().forEach(line -> lore.addAll(Icons.wrap(line, NamedTextColor.WHITE)));
        lore.add(Component.empty());
        lore.add(Text.gray("Homeland: " + origin.homeland().label()));
        lore.add(Component.empty());
        for (var ability : origin.abilities()) {
            lore.addAll(Icons.wrap(ability.unlock() == null ? "Ability" : "Unlockable", ability.name() + " ("
                    + Math.round(ability.cooldown()) + "s). " + ability.description(), NamedTextColor.GOLD));
        }
        lore.addAll(Icons.wrap("Passive", origin.passive(), NamedTextColor.GREEN));
        lore.addAll(Icons.wrap("Weakness", origin.weakness(), NamedTextColor.RED));
        lore.add(Component.empty());
        lore.add(Text.plain("Affinity: " + String.join(", ", Lineage.affinityNames(origin)), NamedTextColor.AQUA));
        return lore;
    }
}
