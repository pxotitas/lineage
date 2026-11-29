package lineage.px.locale;

import lineage.px.Lineage;
import lineage.px.LineagePlugin;
import lineage.px.origin.OriginClass;
import lineage.px.content.AbilityDef;
import lineage.px.content.NodeDef;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Map;

public final class LocaleText {
    private LocaleText() { }

    private static LanguageService language(Lineage lineage) {
        return ((LineagePlugin) lineage.plugin()).language();
    }

    public static String text(Lineage lineage, Player player, String key, String fallback) {
        return language(lineage).text(player, key, fallback);
    }

    public static String text(Lineage lineage, Player player, String key, String fallback, Map<String, String> values) {
        return language(lineage).text(player, key, fallback, values);
    }

    public static List<String> list(Lineage lineage, Player player, String key, List<String> fallback) {
        return language(lineage).list(player, key, fallback);
    }

    public static String className(Lineage lineage, Player player, OriginClass origin) {
        return language(lineage).className(player, origin);
    }

    public static List<String> classDescription(Lineage lineage, Player player, OriginClass origin) {
        return language(lineage).classDescription(player, origin);
    }

    public static String classPassive(Lineage lineage, Player player, OriginClass origin) {
        return language(lineage).classPassive(player, origin);
    }

    public static String classWeakness(Lineage lineage, Player player, OriginClass origin) {
        return language(lineage).classWeakness(player, origin);
    }

    public static String homelandLabel(Lineage lineage, Player player, OriginClass origin) {
        return language(lineage).homelandLabel(player, origin);
    }

    public static String enchantmentName(Lineage lineage, Player player, String id, String fallback) {
        return language(lineage).enchantmentName(player, id, fallback);
    }

    public static List<String> enchantmentDescription(Lineage lineage, Player player, String id, List<String> fallback) {
        return language(lineage).enchantmentDescription(player, id, fallback);
    }

    public static String abilityName(Lineage lineage, Player player, OriginClass origin, AbilityDef ability) {
        return language(lineage).abilityName(player, origin, ability);
    }

    public static String abilityDescription(Lineage lineage, Player player, OriginClass origin, AbilityDef ability) {
        return language(lineage).abilityDescription(player, origin, ability);
    }

    public static String nodeName(Lineage lineage, Player player, OriginClass origin, AbilityDef ability, NodeDef node) {
        return language(lineage).nodeName(player, origin, ability, node);
    }

    public static String nodeDescription(Lineage lineage, Player player, OriginClass origin, AbilityDef ability, NodeDef node) {
        return language(lineage).nodeDescription(player, origin, ability, node);
    }
}
