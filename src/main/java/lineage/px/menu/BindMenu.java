package lineage.px.menu;

import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.bind.Bind;
import lineage.px.bind.Binds;
import lineage.px.content.AbilityDef;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;

import java.util.ArrayList;
import java.util.List;

public final class BindMenu extends Menu {
    private static final int[] SLOTS = {10, 11, 12, 13, 14, 15, 16};
    private static final List<String> HUD_MODES = List.of("hud", "cast", "off");
    private final Lineage lineage;
    private final OriginClass origin;
    private final Player viewer;

    public BindMenu(Lineage lineage, OriginClass origin, Player viewer) {
        super(4, Component.text("Binds and settings"));
        this.lineage = lineage;
        this.origin = origin;
        this.viewer = viewer;
    }

    @Override
    protected void draw() {
        Profile profile = Profile.of(viewer);
        List<AbilityDef> abilities = origin.abilities();
        for (int i = 0; i < abilities.size() && i < SLOTS.length; i++) {
            AbilityDef ability = abilities.get(i);
            Bind bind = Binds.of(viewer, ability);
            boolean locked = !origin.unlocked(viewer, ability);
            List<Component> lore = new ArrayList<>(Icons.wrap(ability.description(), NamedTextColor.GRAY));
            lore.add(Component.empty());
            lore.add(Text.plain("Bind: " + bind.label(), NamedTextColor.YELLOW));
            if (bind == Bind.SHIFT_RMB && origin.kitless(ability)) {
                lore.add(Text.gray("With both hands empty: " + ability.emptyHandBind().label()));
            }
            lore.add(Text.gray(origin.kitless(ability) ? "Works with your lineage item or an empty hand."
                    : "Hold your lineage item to use it."));
            if (locked) {
                lore.add(Text.plain("Not learned yet", NamedTextColor.RED));
            }
            lore.add(Component.empty());
            lore.add(Text.plain("Left click: next bind", NamedTextColor.WHITE));
            lore.add(Text.plain("Right click: default (" + ability.bind().label() + ")", NamedTextColor.WHITE));
            set(SLOTS[i], Items.of(locked ? Material.GRAY_DYE : Material.BLAZE_POWDER,
                    Text.plain(ability.name(), locked ? NamedTextColor.DARK_GRAY : NamedTextColor.GOLD), lore), event -> {
                Binds.set(viewer, ability, event.getClick() == ClickType.RIGHT ? ability.bind() : bind.next());
                viewer.playSound(viewer, Sound.UI_BUTTON_CLICK, 0.6f, 1.4f);
                redraw();
            });
        }
        boolean emptyHand = profile.emptyHand();
        set(29, Items.of(emptyHand ? Material.LIME_DYE : Material.RED_DYE, Text.plain("Empty-hand casting: " + (emptyHand ? "on" : "off"),
                NamedTextColor.AQUA), List.of(Text.gray("Lineages that don't need a weapon"), Text.gray("can cast with an empty main hand."))),
                event -> {
                    profile.emptyHand(!emptyHand);
                    redraw();
                });
        String hud = profile.hud();
        set(31, Items.of(Material.CLOCK, Text.plain("Cooldown display: " + hud, NamedTextColor.AQUA), List.of(
                Text.gray("hud: actionbar while something is cooling down"),
                Text.gray("cast: only when you cast"),
                Text.gray("off: nothing"))), event -> {
            profile.hud(HUD_MODES.get((HUD_MODES.indexOf(hud) + 1) % HUD_MODES.size()));
            redraw();
        });
        set(33, Items.of(Material.BARRIER, Text.plain("Reset binds", NamedTextColor.RED)), event -> {
            profile.clearBinds();
            redraw();
        });
        set(27, Items.of(Material.ARROW, Text.plain("Back", NamedTextColor.WHITE)),
                event -> new ProfileMenu(lineage, origin, viewer).open(viewer));
        fill(Items.filler());
    }
}
