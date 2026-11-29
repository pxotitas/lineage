package lineage.px.menu;

import arcana.px.api.Arcana;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.locale.LocaleText;
import lineage.px.origin.OriginClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class ClassLore {
    private ClassLore() { }

    public static List<Component> of(Lineage lineage, Player viewer, OriginClass origin) {
        List<Component> lore = new ArrayList<>();
        LocaleText.classDescription(lineage, viewer, origin)
                .forEach(line -> lore.addAll(Icons.wrap(line, NamedTextColor.WHITE)));
        lore.add(Component.empty());
        String homeland = LocaleText.homelandLabel(lineage, viewer, origin);
        lore.add(Text.gray(LocaleText.text(lineage, viewer, "gui.class_lore.homeland", "Homeland: {homeland}",
                java.util.Map.of("homeland", homeland))));
        lore.add(Component.empty());
        for (var ability : origin.abilities()) {
            String label = LocaleText.text(lineage, viewer,
                    ability.unlock() == null ? "gui.class_lore.ability" : "gui.class_lore.unlockable",
                    ability.unlock() == null ? "Ability" : "Unlockable");
            String name = LocaleText.abilityName(lineage, viewer, origin, ability);
            String description = LocaleText.abilityDescription(lineage, viewer, origin, ability);
            lore.addAll(Icons.wrap(label, name + " (" + Math.round(ability.cooldown()) + "s). " + description,
                    NamedTextColor.GOLD));
        }
        lore.addAll(Icons.wrap(LocaleText.text(lineage, viewer, "gui.class_lore.passive", "Passive"),
                LocaleText.classPassive(lineage, viewer, origin), NamedTextColor.GREEN));
        lore.addAll(Icons.wrap(LocaleText.text(lineage, viewer, "gui.class_lore.weakness", "Weakness"),
                LocaleText.classWeakness(lineage, viewer, origin), NamedTextColor.RED));
        lore.add(Component.empty());
        String affinities = origin.affinities().stream().map(id -> Arcana.find(id)
                .map(enchant -> LocaleText.enchantmentName(lineage, viewer, id, enchant.name())).orElse(id))
                .collect(Collectors.joining(", "));
        lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.class_lore.affinity", "Affinity: {affinity}",
                java.util.Map.of("affinity", affinities)), NamedTextColor.AQUA));
        return lore;
    }
}
