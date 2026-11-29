package lineage.px.menu;

import arcana.px.api.Arcana;
import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.LineagePlugin;
import lineage.px.locale.LocaleText;
import lineage.px.bind.Binds;
import lineage.px.data.Profile;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import lineage.px.origins.Classes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public final class ProfileMenu extends Menu {
    private static final int[] AFFINITY_SLOTS = {37, 38, 39};
    private static final int[] ABILITY_SLOTS = {29, 30, 31, 32, 33};
    private final Lineage lineage;
    private final OriginClass origin;
    private final Player viewer;

    public ProfileMenu(Lineage lineage, OriginClass origin, Player viewer) {
        super(5, Component.text(LocaleText.className(lineage, viewer, origin)));
        this.lineage = lineage;
        this.origin = origin;
        this.viewer = viewer;
    }

    @Override
    protected void draw() {
        Profile profile = Profile.of(viewer);
        int level = profile.level();
        String className = LocaleText.className(lineage, viewer, origin);
        String progress = level >= Profile.MAX_LEVEL
                ? LocaleText.text(lineage, viewer, "gui.profile.max_level", "Max level")
                : LocaleText.text(lineage, viewer, "gui.profile.xp_progress", "{xp} / {next} XP",
                        java.util.Map.of("xp", String.valueOf(profile.xp()), "next", String.valueOf(Profile.xpToNext(level))));
        set(4, Icons.head(viewer, Text.plain(viewer.getName(), NamedTextColor.YELLOW), List.of(
                Text.gray(LocaleText.text(lineage, viewer, "gui.profile.level", "{class}, level {level}",
                        java.util.Map.of("class", className, "level", String.valueOf(level)))),
                Text.plain(bar(profile), NamedTextColor.GREEN),
                Text.gray(progress))));
        set(20, Icons.named(lineage.icon(origin), Text.plain(className, NamedTextColor.GOLD), ClassLore.of(lineage, viewer, origin)));
        set(22, Items.glow(Items.of(Material.KNOWLEDGE_BOOK, Text.plain(LocaleText.text(lineage, viewer, "gui.profile.skill_tree", "Skill tree"), NamedTextColor.AQUA),
                List.of(Text.gray(LocaleText.text(lineage, viewer, "gui.profile.points", "{points} point(s) to spend",
                                java.util.Map.of("points", String.valueOf(origin.points(viewer))))), Component.empty(),
                        Text.plain(LocaleText.text(lineage, viewer, "gui.profile.click_open", "Click to open"), NamedTextColor.YELLOW)))),
                event -> new SkillTreeMenu(lineage, origin, viewer).open(viewer));
        set(24, Items.of(Material.COMPARATOR, Text.plain(LocaleText.text(lineage, viewer, "gui.profile.binds", "Binds and settings"), NamedTextColor.AQUA),
                List.of(Text.gray(LocaleText.text(lineage, viewer, "gui.profile.binds_description", "Choose which key casts each ability.")), Component.empty(),
                        Text.plain(LocaleText.text(lineage, viewer, "gui.profile.click_open", "Click to open"), NamedTextColor.YELLOW))),
                event -> new BindMenu(lineage, origin, viewer).open(viewer));

        // Class switching is a post-Herobrine reward feature, not a standard profile action.
        if (((LineagePlugin) lineage.plugin()).isHerobrineClassUnlocked(viewer)) {
            set(40, Items.of(Material.COMPASS, Text.plain(LocaleText.text(lineage, viewer, "gui.profile.change_lineage", "Change lineage"), NamedTextColor.LIGHT_PURPLE),
                    List.of(Text.gray(LocaleText.text(lineage, viewer, "gui.profile.change_lineage_description",
                            "Switch lineages. Switching to or from Herobrine preserves progress and costs no Rebirth Star.")),
                            Text.plain(LocaleText.text(lineage, viewer, "gui.profile.click_open", "Click to open"), NamedTextColor.YELLOW))),
                    event -> new ClassSelectMenu(lineage, viewer, true).open(viewer));
        }

        var abilities = origin.abilities();
        for (int i = 0; i < abilities.size() && i < ABILITY_SLOTS.length; i++) {
            var ability = abilities.get(i);
            boolean locked = !origin.unlocked(viewer, ability);
            String abilityName = LocaleText.abilityName(lineage, viewer, origin, ability);
            List<Component> lore = new ArrayList<>(Icons.wrap(LocaleText.abilityDescription(lineage, viewer, origin, ability), NamedTextColor.GRAY));
            lore.add(Component.empty());
            lore.add(Text.gray(LocaleText.text(lineage, viewer, "gui.profile.cooldown", "Cooldown: {seconds}s",
                    java.util.Map.of("seconds", String.valueOf(Math.round(origin.cooldownSeconds(viewer, ability) * 10) / 10.0)))));
            lore.add(Text.gray(LocaleText.text(lineage, viewer, "gui.profile.bind", "Bind: {bind}",
                    java.util.Map.of("bind", Binds.of(viewer, ability).label()))));
            if (locked) {
                lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.profile.locked", "Unlocked in the skill tree"), NamedTextColor.RED));
            }
            if (!ability.nodes().isEmpty()) {
                lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.profile.upgrades", "Click for its upgrades"), NamedTextColor.YELLOW));
            }
            set(ABILITY_SLOTS[i], Items.of(locked ? Material.GRAY_DYE : Material.BLAZE_POWDER,
                    Text.plain(abilityName, locked ? NamedTextColor.DARK_GRAY : NamedTextColor.GOLD), lore),
                    event -> {
                        if (!ability.nodes().isEmpty()) {
                            new SkillTreeMenu(lineage, origin, viewer, ability).open(viewer);
                        }
                    });
        }
        List<String> affinities = origin.affinities();
        for (int i = 0; i < affinities.size() && i < AFFINITY_SLOTS.length; i++) {
            int slot = AFFINITY_SLOTS[i];
            String affinityId = affinities.get(i);
            Arcana.find(affinityId).ifPresent(enchant -> {
                List<Component> enchantLore = LocaleText.enchantmentDescription(lineage, viewer, affinityId, enchant.description())
                        .stream().map(Text::gray).collect(java.util.stream.Collectors.toCollection(ArrayList::new));
                set(slot, Items.of(Material.ENCHANTED_BOOK,
                        Text.plain(LocaleText.enchantmentName(lineage, viewer, affinityId, enchant.name()), NamedTextColor.AQUA),
                        merge(enchantLore, List.of(Component.empty(), Text.plain(LocaleText.text(lineage, viewer, "gui.profile.affinity_level",
                                "+1 level for you from lineage level 15."), NamedTextColor.GOLD)))));
            });
        }
        String into = origin.def().evolvesInto();
        if (into != null) {
            boolean ready = origin.mastered(viewer);
            OriginClass evolution = Classes.find(into).orElse(null);
            String name = evolution == null ? into : LocaleText.className(lineage, viewer, evolution);
            List<Component> evolutionLore = new ArrayList<>();
            if (ready) {
                evolutionLore.add(Text.gray(LocaleText.text(lineage, viewer, "gui.profile.mastered", "You mastered every skill.")));
                evolutionLore.add(Text.gray(LocaleText.text(lineage, viewer, "gui.profile.evolution_level", "Start over at level 1 as {class},",
                        java.util.Map.of("class", name))));
                evolutionLore.add(Text.gray(LocaleText.text(lineage, viewer, "gui.profile.keep_passives", "keeping your {class} passives.",
                        java.util.Map.of("class", className))));
                evolutionLore.add(Component.empty());
                evolutionLore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.profile.evolve_click", "Click to evolve"), NamedTextColor.YELLOW));
            } else {
                evolutionLore.add(Text.gray(LocaleText.text(lineage, viewer, "gui.profile.evolution_requirements",
                        "Master every node of every tree to unlock it.")));
            }
            String evolutionTitle = LocaleText.text(lineage, viewer, ready ? "gui.profile.evolve" : "gui.profile.evolution",
                    ready ? "Evolve into {class}" : "Evolution: {class}", java.util.Map.of("class", name));
            set(41, Items.glow(Items.of(ready ? Material.NETHER_STAR : Material.FIREWORK_STAR,
                    Text.plain(evolutionTitle, NamedTextColor.LIGHT_PURPLE), evolutionLore)), event -> {
                if (ready && lineage.evolve(viewer, origin)) {
                    viewer.closeInventory();
                }
            });
        }
        if (origin.def().kitMaterial() != null && Kits.find(viewer, origin.id()).isEmpty()) {
            set(43, Items.of(Material.CHEST, Text.plain(LocaleText.text(lineage, viewer, "gui.profile.item_back", "Get your lineage item back"), NamedTextColor.YELLOW),
                    List.of(Text.gray(LocaleText.text(lineage, viewer, "gui.profile.item_missing", "You don't have it with you.")))), event -> {
                if (Kits.find(viewer, origin.id()).isEmpty()) {
                    lineage.giveKit(viewer, origin);
                }
                redraw();
            });
        }
        fill(Items.filler());
    }

    private static String bar(Profile profile) {
        int filled = profile.level() >= Profile.MAX_LEVEL ? 20 : profile.xp() * 20 / Profile.xpToNext(profile.level());
        return "|".repeat(filled) + ".".repeat(20 - filled);
    }

    private static List<Component> merge(List<Component> first, List<Component> second) {
        List<Component> all = new ArrayList<>(first);
        all.addAll(second);
        return all;
    }
}
