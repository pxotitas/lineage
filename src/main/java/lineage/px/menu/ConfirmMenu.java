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
    private final boolean rebirth;

    public ConfirmMenu(Lineage lineage, OriginClass origin, boolean rebirth) {
        super(3, Component.text("Become a " + origin.name() + "?"));
        this.lineage = lineage;
        this.origin = origin;
        this.rebirth = rebirth;
    }

    @Override
    protected void draw() {
        set(11, Items.of(Material.LIME_CONCRETE, Text.plain("Become a " + origin.name(), NamedTextColor.GREEN),
                List.of(Text.gray("You'll be taken to the " + origin.homeland().label() + "."),
                        rebirth ? Text.plain("Uses a Rebirth Star. Your level and skills reset.", NamedTextColor.RED)
                                : Text.plain("Changing it later needs a Rebirth Star.", NamedTextColor.RED))), event -> {
            if (event.getWhoClicked() instanceof Player player) {
                player.closeInventory();
                choose(player);
            }
        });
        set(13, Icons.named(lineage.icon(origin), Text.plain(origin.name(), NamedTextColor.GOLD), ClassLore.of(origin)));
        set(15, Items.of(Material.RED_CONCRETE, Text.plain("Go back", NamedTextColor.RED)), event -> {
            if (event.getWhoClicked() instanceof Player player) {
                new ClassSelectMenu(lineage, player, rebirth).open(player);
            }
        });
        fill(Items.filler());
    }

    private void choose(Player player) {
        Profile profile = Profile.of(player);
        if (!profile.hasClass()) {
            lineage.select(player, origin);
            return;
        }
        if (!rebirth || origin.id().equals(profile.classId())) {
            return;
        }
        if (!lineage.rebirth().take(player)) {
            player.sendMessage(Text.error("You need a Rebirth Star to change your lineage."));
            return;
        }
        lineage.change(player, origin);
    }
}
