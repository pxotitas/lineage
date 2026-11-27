package lineage.px.menu;

import arcana.px.api.Arcana;
import arcana.px.menu.EnchantsMenu;
import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.data.Profile;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public final class ProfileMenu extends Menu {
    private static final int[] AFFINITY_SLOTS = {30, 31, 32};
    private final Lineage lineage;
    private final OriginClass origin;
    private final Player viewer;

    public ProfileMenu(Lineage lineage, OriginClass origin, Player viewer) {
        super(5, Component.text(origin.name()));
        this.lineage = lineage;
        this.origin = origin;
        this.viewer = viewer;
    }

    @Override
    protected void draw() {
        Profile profile = Profile.of(viewer);
        int level = profile.level();
        String progress = level >= Profile.MAX_LEVEL ? "Max level"
                : profile.xp() + " / " + Profile.xpToNext(level) + " XP";
        set(4, Icons.head(viewer, Text.plain(viewer.getName(), NamedTextColor.YELLOW), List.of(
                Text.gray(origin.name() + ", level " + level),
                Text.plain(bar(profile), NamedTextColor.GREEN),
                Text.gray(progress))));
        set(20, Icons.named(lineage.icon(origin), Text.plain(origin.name(), NamedTextColor.GOLD), ClassLore.of(origin)));
        set(22, Items.glow(Items.of(Material.KNOWLEDGE_BOOK, Text.plain("Skill tree", NamedTextColor.AQUA),
                List.of(Text.gray(profile.points() + " point(s) to spend"), Component.empty(),
                        Text.plain("Click to open", NamedTextColor.YELLOW)))),
                event -> new SkillTreeMenu(lineage, origin, viewer).open(viewer));
        set(24, Items.of(Material.CLOCK, Text.plain(origin.abilityName(), NamedTextColor.GOLD), merge(
                Icons.wrap(origin.abilityDescription(), NamedTextColor.GRAY),
                List.of(Component.empty(), Text.gray("Cooldown: " + origin.baseCooldown() + "s"),
                        Text.gray("Hold your lineage item and press"), Text.gray("the swap-hands key (F).")))));
        List<String> affinities = origin.affinities();
        for (int i = 0; i < affinities.size() && i < AFFINITY_SLOTS.length; i++) {
            int slot = AFFINITY_SLOTS[i];
            Arcana.find(affinities.get(i)).ifPresent(enchant -> set(slot, Items.of(Material.ENCHANTED_BOOK,
                    Text.plain(enchant.name(), NamedTextColor.AQUA), merge(EnchantsMenu.lore(enchant),
                            List.of(Component.empty(), Text.plain("+1 level for you from lineage level 15.", NamedTextColor.GOLD))))));
        }
        if (Kits.find(viewer, origin.id()).isEmpty()) {
            set(40, Items.of(Material.CHEST, Text.plain("Get your lineage item back", NamedTextColor.YELLOW),
                    List.of(Text.gray("You don't have it with you."))), event -> {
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
