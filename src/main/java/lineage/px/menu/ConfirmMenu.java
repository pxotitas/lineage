package lineage.px.menu;

import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.locale.LocaleText;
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
    private final Player viewer;

    public ConfirmMenu(Lineage lineage, OriginClass origin, boolean rebirth, Player viewer) {
        super(3, Component.text(LocaleText.text(lineage, viewer, "gui.confirm.title", "Become a {class}?",
                java.util.Map.of("class", LocaleText.className(lineage, viewer, origin)))));
        this.lineage = lineage;
        this.origin = origin;
        this.rebirth = rebirth;
        this.viewer = viewer;
    }

    @Override
    protected void draw() {
        String className = LocaleText.className(lineage, viewer, origin);
        boolean freeSecretSwitch = "herobrine".equals(Profile.of(viewer).classId()) || "herobrine".equals(origin.id());
        String homeland = LocaleText.homelandLabel(lineage, viewer, origin);
        List<Component> confirmLore = new java.util.ArrayList<>();
        confirmLore.add(Text.gray(LocaleText.text(lineage, viewer, "gui.confirm.homeland", "You will be taken to the {homeland}.",
                java.util.Map.of("homeland", homeland))));
        if (freeSecretSwitch) {
            confirmLore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.confirm.secret_switch",
                    "Your progress in both classes is preserved. No Rebirth Star is consumed."), NamedTextColor.GREEN));
        } else if (rebirth) {
            confirmLore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.confirm.rebirth",
                    "Uses a Rebirth Star. Your level and skills reset."), NamedTextColor.RED));
        } else {
            confirmLore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.confirm.rebirth_required",
                    "Changing it later needs a Rebirth Star."), NamedTextColor.RED));
        }
        set(11, Items.of(Material.LIME_CONCRETE, Text.plain(LocaleText.text(lineage, viewer, "gui.confirm.become", "Become a {class}",
                java.util.Map.of("class", className)), NamedTextColor.GREEN), confirmLore), event -> {
            if (event.getWhoClicked() instanceof Player player) {
                player.closeInventory();
                choose(player);
            }
        });
        set(13, Icons.named(lineage.icon(origin), Text.plain(className, NamedTextColor.GOLD), ClassLore.of(lineage, viewer, origin)));
        set(15, Items.of(Material.RED_CONCRETE, Text.plain(LocaleText.text(lineage, viewer, "gui.confirm.back", "Go back"), NamedTextColor.RED)), event -> {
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
        boolean secretClassSwitch = "herobrine".equals(profile.classId()) || "herobrine".equals(origin.id());
        if (!secretClassSwitch && !lineage.rebirth().take(player)) {
            player.sendMessage(Text.error(LocaleText.text(lineage, player, "gui.confirm.need_rebirth",
                    "You need a Rebirth Star to change your lineage.")));
            return;
        }
        lineage.change(player, origin);
    }
}
