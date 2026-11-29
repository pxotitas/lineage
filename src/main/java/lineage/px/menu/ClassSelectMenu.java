package lineage.px.menu;

import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.locale.LocaleText;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import lineage.px.origins.Classes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public final class ClassSelectMenu extends Menu {
    private static final int[] SLOTS = {10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25,
            28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};
    private final Lineage lineage;
    private final Player viewer;
    private final boolean rebirth;
    private int page;

    public ClassSelectMenu(Lineage lineage, Player viewer) {
        this(lineage, viewer, false);
    }

    public ClassSelectMenu(Lineage lineage, Player viewer, boolean rebirth) {
        super(6, Component.text(LocaleText.text(lineage, viewer,
                rebirth ? "gui.class_select.title_rebirth" : "gui.class_select.title",
                rebirth ? "Choose a new lineage" : "Choose your lineage")));
        this.lineage = lineage;
        this.viewer = viewer;
        this.rebirth = rebirth;
    }

    @Override
    protected void draw() {
        String current = Profile.of(viewer).classId();
        String headerKey = rebirth && "herobrine".equals(current)
                ? "gui.class_select.header_herobrine" : rebirth ? "gui.class_select.header_rebirth" : "gui.class_select.header_new";
        List<String> headerLines = LocaleText.list(lineage, viewer, headerKey, List.of());
        List<Component> header = new ArrayList<>();
        for (int i = 0; i < headerLines.size(); i++) {
            String line = headerLines.get(i);
            if (line.isBlank()) header.add(Component.empty());
            else if (i == headerLines.size() - 1) header.add(Text.plain(line,
                    "herobrine".equals(current) ? NamedTextColor.GREEN : NamedTextColor.RED));
            else header.add(Text.gray(line));
        }
        set(4, Icons.head(viewer, Text.plain(viewer.getName(), NamedTextColor.YELLOW), header));
        List<OriginClass> all = Classes.all().stream()
                .filter(origin -> origin.def().evolvesFrom() == null)
                .filter(origin -> !origin.id().equals("herobrine") || viewer.getPersistentDataContainer().has(
                        new NamespacedKey(lineage.plugin(), "herobrine_unlocked"), PersistentDataType.BYTE))
                .toList();
        int pages = Math.max(1, (all.size() + SLOTS.length - 1) / SLOTS.length);
        page = Math.min(page, pages - 1);
        if (page > 0) {
            set(45, Items.of(Material.ARROW, Text.plain(LocaleText.text(lineage, viewer, "gui.class_select.previous", "Previous page"), NamedTextColor.WHITE)), event -> {
                page--;
                redraw();
            });
        }
        if (page < pages - 1) {
            set(53, Items.of(Material.ARROW, Text.plain(LocaleText.text(lineage, viewer, "gui.class_select.next", "Next page"), NamedTextColor.WHITE)), event -> {
                page++;
                redraw();
            });
        }
        for (int i = 0; i + page * SLOTS.length < all.size() && i < SLOTS.length; i++) {
            OriginClass origin = all.get(i + page * SLOTS.length);
            List<Component> lore = new ArrayList<>(ClassLore.of(lineage, viewer, origin));
            lore.add(Component.empty());
            if (origin.id().equals(current)) {
                lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.class_select.current", "Your current lineage"), NamedTextColor.GRAY));
                set(SLOTS[i], Icons.named(lineage.icon(origin), Text.plain(LocaleText.className(lineage, viewer, origin), NamedTextColor.GOLD), lore));
                continue;
            }
            lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.class_select.choose", "Click to choose"), NamedTextColor.YELLOW));
            set(SLOTS[i], Icons.named(lineage.icon(origin), Text.plain(LocaleText.className(lineage, viewer, origin), NamedTextColor.GOLD), lore), event -> {
                viewer.playSound(viewer, Sound.UI_BUTTON_CLICK, 0.5f, 1f);
                new ConfirmMenu(lineage, origin, rebirth, viewer).open(viewer);
            });
        }
        for (int slot = 0; slot < 9; slot++) {
            if (slot != 4) {
                set(slot, Items.filler(Material.BLACK_STAINED_GLASS_PANE));
            }
        }
        fill(Items.filler());
    }
}
