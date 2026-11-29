package lineage.px.menu;

import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.locale.LocaleText;
import lineage.px.content.AbilityDef;
import lineage.px.content.NodeDef;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class SkillTreeMenu extends Menu {
    private static final int[] TABS = {47, 48, 49, 50, 51};
    private final Lineage lineage;
    private final OriginClass origin;
    private final Player viewer;
    private final AbilityDef tab;

    public SkillTreeMenu(Lineage lineage, OriginClass origin, Player viewer) {
        this(lineage, origin, viewer, null);
    }

    // tab == null shows the lineage tree, otherwise the mini tree of that ability.
    public SkillTreeMenu(Lineage lineage, OriginClass origin, Player viewer, AbilityDef tab) {
        super(6, Component.text(tab == null
                ? LocaleText.text(lineage, viewer, "gui.skill_tree.title", "{class} skills",
                        java.util.Map.of("class", LocaleText.className(lineage, viewer, origin)))
                : LocaleText.text(lineage, viewer, "gui.skill_tree.upgrades", "{ability} upgrades",
                        java.util.Map.of("ability", LocaleText.abilityName(lineage, viewer, origin, tab)))));
        this.lineage = lineage;
        this.origin = origin;
        this.viewer = viewer;
        this.tab = tab;
    }

    @Override
    protected void draw() {
        Profile profile = Profile.of(viewer);
        List<NodeDef> nodes = tab == null ? origin.def().nodes() : tab.nodes();
        for (NodeDef node : nodes) {
            links(node, nodes, profile);
        }
        for (NodeDef node : nodes) {
            int slot = node.row() * 9 + node.col();
            if (node.row() >= 0 && node.row() < 5 && node.col() >= 0 && node.col() < 9) {
                nodeSlot(slot, node, profile);
            }
        }
        set(45, Items.of(Material.ARROW, Text.plain(LocaleText.text(lineage, viewer, "gui.skill_tree.back", "Back"), NamedTextColor.WHITE)),
                event -> new ProfileMenu(lineage, origin, viewer).open(viewer));
        tabs();
        int spent = profile.spentPoints(id -> origin.def().node(id).map(NodeDef::cost).orElse(0));
        set(53, Icons.head(viewer, Text.plain(LocaleText.text(lineage, viewer, "gui.skill_tree.points", "{points} skill point(s)",
                java.util.Map.of("points", String.valueOf(origin.points(viewer)))), NamedTextColor.YELLOW), List.of(
                Text.gray(LocaleText.text(lineage, viewer, "gui.skill_tree.points_explanation", "1 point per level up to 30, 2 per level after.")),
                Text.gray(LocaleText.text(lineage, viewer, "gui.skill_tree.spent", "Spent: {spent} / {total} to master everything.",
                        java.util.Map.of("spent", String.valueOf(spent), "total", String.valueOf(origin.def().totalCost())))))));
        fill(Items.filler());
    }

    private void tabs() {
        List<AbilityDef> abilities = origin.abilities().stream().filter(ability -> !ability.nodes().isEmpty()).toList();
        ItemStack lineageTab = Items.of(Material.KNOWLEDGE_BOOK, Text.plain(LocaleText.text(lineage, viewer, "gui.skill_tree.class_tree", "{class} tree",
                java.util.Map.of("class", LocaleText.className(lineage, viewer, origin))), NamedTextColor.GOLD));
        set(TABS[0], tab == null ? Items.glow(lineageTab) : lineageTab,
                event -> new SkillTreeMenu(lineage, origin, viewer, null).open(viewer));
        for (int i = 0; i < abilities.size() && i + 1 < TABS.length; i++) {
            AbilityDef ability = abilities.get(i);
            boolean locked = !origin.unlocked(viewer, ability);
            ItemStack item = Items.of(locked ? Material.GRAY_DYE : Material.BLAZE_POWDER,
                    Text.plain(LocaleText.text(lineage, viewer, "gui.skill_tree.upgrades", "{ability} upgrades",
                            java.util.Map.of("ability", LocaleText.abilityName(lineage, viewer, origin, ability))), locked ? NamedTextColor.DARK_GRAY : NamedTextColor.AQUA),
                    locked ? List.of(Text.gray(LocaleText.text(lineage, viewer, "gui.skill_tree.learn_first", "Learn {node} first.",
                            java.util.Map.of("node", nodeName(ability.unlock(), null))))) : List.of());
            set(TABS[i + 1], ability.equals(tab) ? Items.glow(item) : item,
                    event -> new SkillTreeMenu(lineage, origin, viewer, ability).open(viewer));
        }
    }

    // Draws a pane between a node and each requirement in the same column, lime once the requirement is learned.
    private void links(NodeDef node, List<NodeDef> nodes, Profile profile) {
        for (String required : node.requires()) {
            NodeDef from = nodes.stream().filter(other -> other.id().equals(required)).findFirst().orElse(null);
            if (from == null || from.col() != node.col() || from.row() >= node.row()) {
                continue;
            }
            Material pane = profile.rank(from.id()) > 0 ? Material.LIME_STAINED_GLASS_PANE : Material.BLACK_STAINED_GLASS_PANE;
            for (int row = from.row() + 1; row < node.row(); row++) {
                set(row * 9 + node.col(), Items.filler(pane));
            }
        }
    }

    private String nodeName(String id, AbilityDef ability) {
        if (id == null) return "?";
        NodeDef node = (ability == null ? origin.def().node(id) : ability.nodes().stream().filter(value -> value.id().equals(id)).findFirst())
                .orElseGet(() -> origin.def().node(id).orElse(null));
        return node == null ? id : LocaleText.nodeName(lineage, viewer, origin, ability, node);
    }

    private String lockReason(NodeDef node, Profile profile) {
        if (profile.level() < node.level()) {
            return LocaleText.text(lineage, viewer, "gui.skill_tree.requires_level", "Requires lineage level {level}",
                    java.util.Map.of("level", String.valueOf(node.level())));
        }
        if (tab != null && !origin.unlocked(viewer, tab)) {
            return LocaleText.text(lineage, viewer, "gui.skill_tree.requires_node", "Requires {node}",
                    java.util.Map.of("node", nodeName(tab.unlock(), null)));
        }
        for (String required : node.requires()) {
            if (profile.rank(required) == 0) {
                return LocaleText.text(lineage, viewer, "gui.skill_tree.requires_node", "Requires {node}",
                        java.util.Map.of("node", nodeName(required, tab)));
            }
        }
        return null;
    }

    private void nodeSlot(int slot, NodeDef node, Profile profile) {
        int rank = profile.rank(node.id());
        String locked = lockReason(node, profile);
        boolean maxed = rank >= node.max();
        int points = origin.points(viewer);
        Material material = locked != null ? Material.GRAY_DYE : node.unlocks() != null ? Material.NETHER_STAR
                : maxed ? Material.ENCHANTED_BOOK : Material.BOOK;
        List<Component> lore = new ArrayList<>(Icons.wrap(LocaleText.nodeDescription(lineage, viewer, origin, tab, node), NamedTextColor.GRAY));
        if (node.unlocks() != null) {
            origin.def().ability(node.unlocks()).ifPresent(ability -> {
                lore.add(Component.empty());
                lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.skill_tree.unlocks", "Unlocks {ability}",
                        java.util.Map.of("ability", LocaleText.abilityName(lineage, viewer, origin, ability))), NamedTextColor.LIGHT_PURPLE));
                lore.addAll(Icons.wrap(LocaleText.abilityDescription(lineage, viewer, origin, ability), NamedTextColor.DARK_PURPLE));
            });
        }
        lore.add(Component.empty());
        lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.skill_tree.rank", "Rank {rank} / {max}",
                java.util.Map.of("rank", String.valueOf(rank), "max", String.valueOf(node.max())))
                + (node.cost() > 1 ? "  " + LocaleText.text(lineage, viewer, "gui.skill_tree.points_each", "({cost} points each)",
                        java.util.Map.of("cost", String.valueOf(node.cost()))) : ""), NamedTextColor.WHITE));
        if (locked != null) {
            lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.skill_tree.locked", "Locked: {reason}",
                    java.util.Map.of("reason", locked)), NamedTextColor.RED));
        } else if (maxed) {
            lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.skill_tree.maxed", "Maxed"), NamedTextColor.GREEN));
        } else {
            boolean afford = points >= node.cost();
            lore.add(Text.plain(afford ? LocaleText.text(lineage, viewer, "gui.skill_tree.learn", "Click to learn ({cost} point(s))",
                    java.util.Map.of("cost", String.valueOf(node.cost())))
                    : LocaleText.text(lineage, viewer, "gui.skill_tree.not_enough_points", "Not enough points"),
                    afford ? NamedTextColor.YELLOW : NamedTextColor.RED));
        }
        ItemStack item = Items.of(material, Text.plain(LocaleText.nodeName(lineage, viewer, origin, tab, node),
                locked != null ? NamedTextColor.DARK_GRAY : NamedTextColor.AQUA), lore);
        set(slot, rank > 0 ? Items.glow(item) : item, event -> learn(node, locked != null, maxed));
    }

    private void learn(NodeDef node, boolean locked, boolean maxed) {
        Profile profile = Profile.of(viewer);
        if (locked || maxed || origin.points(viewer) < node.cost()) {
            viewer.playSound(viewer, Sound.BLOCK_NOTE_BLOCK_BASS, 0.6f, 0.6f);
            return;
        }
        profile.rank(node.id(), profile.rank(node.id()) + 1);
        origin.refresh(viewer);
        viewer.playSound(viewer, Sound.ENTITY_PLAYER_LEVELUP, 0.5f, 1.6f);
        redraw();
    }
}
