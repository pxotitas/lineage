package lineage.px.menu;

import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import lineage.px.origins.Classes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public final class ClassSelectMenu extends Menu {
    private static final int[] SLOTS = {11, 12, 13, 14, 15, 20, 21, 22, 23, 24, 29, 30, 31, 32, 33, 38, 39, 40, 41, 42};
    private final Lineage lineage;
    private final Player viewer;
    private final boolean rebirth;

    public ClassSelectMenu(Lineage lineage, Player viewer) {
        this(lineage, viewer, false);
    }

    public ClassSelectMenu(Lineage lineage, Player viewer, boolean rebirth) {
        super(6, Component.text(rebirth ? "Choose a new lineage" : "Choose your lineage"));
        this.lineage = lineage;
        this.viewer = viewer;
        this.rebirth = rebirth;
    }

    @Override
    protected void draw() {
        List<Component> header = rebirth
                ? List.of(Text.gray("The Rebirth Star lets you"), Text.gray("start over as another lineage."),
                        Component.empty(), Text.plain("Your level and skills reset.", NamedTextColor.RED))
                : List.of(Text.gray("Pick the lineage you'll carry"), Text.gray("for the rest of this world."),
                        Component.empty(), Text.plain("Changing it later needs a Rebirth Star.", NamedTextColor.RED));
        set(4, Icons.head(viewer, Text.plain(viewer.getName(), NamedTextColor.YELLOW), header));
        String current = Profile.of(viewer).classId();
        List<OriginClass> all = Classes.all();
        for (int i = 0; i < all.size() && i < SLOTS.length; i++) {
            OriginClass origin = all.get(i);
            List<Component> lore = new ArrayList<>(ClassLore.of(origin));
            lore.add(Component.empty());
            if (origin.id().equals(current)) {
                lore.add(Text.plain("Your current lineage", NamedTextColor.GRAY));
                set(SLOTS[i], Icons.named(lineage.icon(origin), Text.plain(origin.name(), NamedTextColor.GOLD), lore));
                continue;
            }
            lore.add(Text.plain("Click to choose", NamedTextColor.YELLOW));
            set(SLOTS[i], Icons.named(lineage.icon(origin), Text.plain(origin.name(), NamedTextColor.GOLD), lore), event -> {
                viewer.playSound(viewer, Sound.UI_BUTTON_CLICK, 0.5f, 1f);
                new ConfirmMenu(lineage, origin, rebirth).open(viewer);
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
