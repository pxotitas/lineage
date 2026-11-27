package lineage.px.menu;

import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.List;

public final class ConfirmMenu extends Menu {
    private final Lineage lineage;
    private final OriginClass origin;

    public ConfirmMenu(Lineage lineage, OriginClass origin) {
        super(3, Component.text("Become a " + origin.name() + "?"));
        this.lineage = lineage;
        this.origin = origin;
    }

    @Override
    protected void draw() {
        set(11, Items.of(Material.LIME_CONCRETE, Text.plain("Become a " + origin.name(), NamedTextColor.GREEN),
                List.of(Text.gray("You'll be taken to the " + origin.homeland().label() + "."),
                        Text.plain("You can't change this later.", NamedTextColor.RED))), event -> {
            if (event.getWhoClicked() instanceof Player player) {
                player.closeInventory();
                if (!Profile.of(player).hasClass()) {
                    lineage.select(player, origin);
                }
            }
        });
        set(13, Icons.named(lineage.icon(origin), Text.plain(origin.name(), NamedTextColor.GOLD), ClassLore.of(origin)));
        set(15, Items.of(Material.RED_CONCRETE, Text.plain("Go back", NamedTextColor.RED)), event -> {
            if (event.getWhoClicked() instanceof Player player) {
                new ClassSelectMenu(lineage, player).open(player);
            }
        });
        fill(Items.filler());
    }
}
