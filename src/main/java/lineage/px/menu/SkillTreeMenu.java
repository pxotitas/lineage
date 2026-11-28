package lineage.px.menu;

import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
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
        super(6, Component.text(tab == null ? origin.name() + " skills" : tab.name() + " upgrades"));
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
        set(45, Items.of(Material.ARROW, Text.plain("Back", NamedTextColor.WHITE)),
                event -> new ProfileMenu(lineage, origin, viewer).open(viewer));
        tabs();
        int spent = profile.spentPoints(id -> origin.def().node(id).map(NodeDef::cost).orElse(0));
        set(53, Icons.head(viewer, Text.plain(origin.points(viewer) + " skill point(s)", NamedTextColor.YELLOW), List.of(
                Text.gray("1 point per level up to 30, 2 per level after."),
                Text.gray("Spent: " + spent + " / " + origin.def().totalCost() + " to master everything."))));
        fill(Items.filler());
    }

    private void tabs() {
        List<AbilityDef> abilities = origin.abilities().stream().filter(ability -> !ability.nodes().isEmpty()).toList();
        ItemStack lineageTab = Items.of(Material.KNOWLEDGE_BOOK, Text.plain(origin.name() + " tree", NamedTextColor.GOLD));
        set(TABS[0], tab == null ? Items.glow(lineageTab) : lineageTab,
                event -> new SkillTreeMenu(lineage, origin, viewer, null).open(viewer));
        for (int i = 0; i < abilities.size() && i + 1 < TABS.length; i++) {
            AbilityDef ability = abilities.get(i);
            boolean locked = !origin.unlocked(viewer, ability);
            ItemStack item = Items.of(locked ? Material.GRAY_DYE : Material.BLAZE_POWDER,
                    Text.plain(ability.name() + " upgrades", locked ? NamedTextColor.DARK_GRAY : NamedTextColor.AQUA),
                    locked ? List.of(Text.gray("Learn " + nodeName(ability.unlock()) + " first.")) : List.of());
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

    private String nodeName(String id) {
        return id == null ? "?" : origin.def().node(id).map(NodeDef::name).orElse(id);
    }

    private String lockReason(NodeDef node, Profile profile) {
        if (profile.level() < node.level()) {
            return "Requires lineage level " + node.level();
        }
        if (tab != null && !origin.unlocked(viewer, tab)) {
            return "Requires " + nodeName(tab.unlock());
        }
        for (String required : node.requires()) {
            if (profile.rank(required) == 0) {
                return "Requires " + nodeName(required);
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
        List<Component> lore = new ArrayList<>(Icons.wrap(node.description(), NamedTextColor.GRAY));
        if (node.unlocks() != null) {
            origin.def().ability(node.unlocks()).ifPresent(ability -> {
                lore.add(Component.empty());
                lore.add(Text.plain("Unlocks " + ability.name(), NamedTextColor.LIGHT_PURPLE));
                lore.addAll(Icons.wrap(ability.description(), NamedTextColor.DARK_PURPLE));
            });
        }
        lore.add(Component.empty());
        lore.add(Text.plain("Rank " + rank + " / " + node.max() + (node.cost() > 1 ? "  (" + node.cost() + " points each)" : ""),
                NamedTextColor.WHITE));
        if (locked != null) {
            lore.add(Text.plain(locked, NamedTextColor.RED));
        } else if (maxed) {
            lore.add(Text.plain("Maxed", NamedTextColor.GREEN));
        } else {
            boolean afford = points >= node.cost();
            lore.add(Text.plain(afford ? "Click to learn (" + node.cost() + " point" + (node.cost() > 1 ? "s" : "") + ")"
                    : "Not enough points", afford ? NamedTextColor.YELLOW : NamedTextColor.RED));
        }
        ItemStack item = Items.of(material, Text.plain(node.name(), locked != null ? NamedTextColor.DARK_GRAY : NamedTextColor.AQUA), lore);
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
