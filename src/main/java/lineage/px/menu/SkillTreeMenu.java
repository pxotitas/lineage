package lineage.px.menu;

import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import lineage.px.origin.Skill;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class SkillTreeMenu extends Menu {
    private static final int[] COLUMNS = {1, 4, 7};
    private final Lineage lineage;
    private final OriginClass origin;
    private final Player viewer;

    public SkillTreeMenu(Lineage lineage, OriginClass origin, Player viewer) {
        super(6, Component.text(origin.name() + " skills"));
        this.lineage = lineage;
        this.origin = origin;
        this.viewer = viewer;
    }

    @Override
    protected void draw() {
        Profile profile = Profile.of(viewer);
        List<String> branches = origin.branches();
        for (int branch = 0; branch < branches.size() && branch < COLUMNS.length; branch++) {
            int column = COLUMNS[branch];
            set(column, Items.of(Material.PAPER, Text.plain(branches.get(branch), NamedTextColor.GOLD)));
            Skill first = skill(branch, 0);
            Skill second = skill(branch, 1);
            if (first != null) {
                skillSlot(9 + column, first, profile, null);
            }
            boolean linked = first != null && profile.rank(first.id()) > 0;
            set(18 + column, Items.filler(linked ? Material.LIME_STAINED_GLASS_PANE : Material.BLACK_STAINED_GLASS_PANE));
            set(27 + column, Items.filler(linked ? Material.LIME_STAINED_GLASS_PANE : Material.BLACK_STAINED_GLASS_PANE));
            if (second != null) {
                skillSlot(36 + column, second, profile, first);
            }
        }
        set(45, Items.of(Material.ARROW, Text.plain("Back", NamedTextColor.WHITE)),
                event -> new ProfileMenu(lineage, origin, viewer).open(viewer));
        set(49, Icons.head(viewer, Text.plain(profile.points() + " skill point(s)", NamedTextColor.YELLOW),
                List.of(Text.gray("You earn one point per lineage level."))));
        fill(Items.filler());
    }

    private Skill skill(int branch, int tier) {
        return origin.skills().stream().filter(s -> s.branch() == branch && s.tier() == tier).findFirst().orElse(null);
    }

    private void skillSlot(int slot, Skill skill, Profile profile, Skill requirement) {
        int rank = profile.rank(skill.id());
        boolean locked = requirement != null && profile.rank(requirement.id()) == 0;
        boolean maxed = rank >= skill.maxRank();
        Material material = locked ? Material.GRAY_DYE : maxed ? Material.ENCHANTED_BOOK : Material.BOOK;
        List<Component> lore = new ArrayList<>(Icons.wrap(skill.description(), NamedTextColor.GRAY));
        lore.add(Component.empty());
        lore.add(Text.plain("Rank " + rank + " / " + skill.maxRank(), NamedTextColor.WHITE));
        if (locked) {
            lore.add(Text.plain("Requires " + requirement.name(), NamedTextColor.RED));
        } else if (maxed) {
            lore.add(Text.plain("Maxed", NamedTextColor.GREEN));
        } else {
            lore.add(Text.plain(profile.points() > 0 ? "Click to learn (1 point)" : "No points left",
                    profile.points() > 0 ? NamedTextColor.YELLOW : NamedTextColor.RED));
        }
        ItemStack item = Items.of(material, Text.plain(skill.name(), locked ? NamedTextColor.DARK_GRAY : NamedTextColor.AQUA), lore);
        set(slot, rank > 0 ? Items.glow(item) : item, event -> learn(skill, locked, maxed));
    }

    private void learn(Skill skill, boolean locked, boolean maxed) {
        Profile profile = Profile.of(viewer);
        if (locked || maxed || profile.points() <= 0) {
            viewer.playSound(viewer, Sound.BLOCK_NOTE_BLOCK_BASS, 0.6f, 0.6f);
            return;
        }
        profile.rank(skill.id(), profile.rank(skill.id()) + 1);
        origin.refresh(viewer);
        viewer.playSound(viewer, Sound.ENTITY_PLAYER_LEVELUP, 0.5f, 1.6f);
        redraw();
    }
}
