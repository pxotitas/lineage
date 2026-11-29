package lineage.px.menu;

import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.locale.LocaleText;
import lineage.px.bind.Bind;
import lineage.px.bind.ExternalBind;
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
    private static final int[] EXTERNAL_SLOTS = {17, 18, 19, 20, 21, 22, 23};
    private static final List<String> HUD_MODES = List.of("hud", "cast", "off");
    private final Lineage lineage;
    private final OriginClass origin;
    private final Player viewer;

    public BindMenu(Lineage lineage, OriginClass origin, Player viewer) {
        super(4, Component.text(LocaleText.text(lineage, viewer, "gui.bind.title", "Binds and settings")));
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
            List<Component> lore = new ArrayList<>(Icons.wrap(LocaleText.abilityDescription(lineage, viewer, origin, ability), NamedTextColor.GRAY));
            lore.add(Component.empty());
            lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.bind.bind", "Bind: {bind}",
                    java.util.Map.of("bind", bind.label())), NamedTextColor.YELLOW));
            if (bind == Bind.SHIFT_RMB && origin.kitless(ability)) {
                lore.add(Text.gray(LocaleText.text(lineage, viewer, "gui.bind.empty_hand", "With both hands empty: {bind}",
                        java.util.Map.of("bind", ability.emptyHandBind().label()))));
            }
            lore.add(Text.gray(LocaleText.text(lineage, viewer, origin.kitless(ability) ? "gui.bind.kitless" : "gui.bind.kit",
                    origin.kitless(ability) ? "Works with your lineage item or an empty hand." : "Hold your lineage item to use it.")));
            if (locked) {
                lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.bind.not_learned", "Not learned yet"), NamedTextColor.RED));
            }
            lore.add(Component.empty());
            lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.bind.next", "Left click: next bind"), NamedTextColor.WHITE));
            lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.bind.default", "Right click: default ({bind})",
                    java.util.Map.of("bind", ability.bind().label())), NamedTextColor.WHITE));
            set(SLOTS[i], Items.of(locked ? Material.GRAY_DYE : Material.BLAZE_POWDER,
                    Text.plain(LocaleText.abilityName(lineage, viewer, origin, ability), locked ? NamedTextColor.DARK_GRAY : NamedTextColor.GOLD), lore), event -> {
                Binds.set(viewer, ability, event.getClick() == ClickType.RIGHT ? ability.bind() : bind.next());
                viewer.playSound(viewer, Sound.UI_BUTTON_CLICK, 0.6f, 1.4f);
                redraw();
            });
        }
        List<ExternalBind> externalBinds = lineage.externalBinds();
        for (int i = 0; i < externalBinds.size() && i < EXTERNAL_SLOTS.length; i++) {
            ExternalBind external = externalBinds.get(i);
            Bind bind = Bind.parse(profile.binds().get(external.id()), external.defaultBind());
            List<Component> lore = new ArrayList<>(external.description(viewer));
            lore.add(Component.empty());
            lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.bind.bind", "Bind: {bind}",
                    java.util.Map.of("bind", bind.label())), NamedTextColor.YELLOW));
            if (bind == Bind.SHIFT_RMB) {
                lore.add(Text.gray(LocaleText.text(lineage, viewer, "gui.bind.empty_hand", "With both hands empty: {bind}",
                        java.util.Map.of("bind", external.emptyHandBind().label()))));
            }
            lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.bind.next", "Left click: next bind"), NamedTextColor.WHITE));
            lore.add(Text.plain(LocaleText.text(lineage, viewer, "gui.bind.default", "Right click: default ({bind})",
                    java.util.Map.of("bind", external.defaultBind().label())), NamedTextColor.WHITE));
            set(EXTERNAL_SLOTS[i], Items.of(Material.BLAZE_POWDER, external.name(viewer), lore), event -> {
                Bind selected = event.getClick() == ClickType.RIGHT ? external.defaultBind() : bind.next();
                profile.bind(external.id(), selected == external.defaultBind() ? null : selected.name());
                viewer.playSound(viewer, Sound.UI_BUTTON_CLICK, 0.6f, 1.4f);
                redraw();
            });
        }
        boolean emptyHand = profile.emptyHand();
        set(29, Items.of(emptyHand ? Material.LIME_DYE : Material.RED_DYE, Text.plain(LocaleText.text(lineage, viewer,
                "gui.bind.empty_hand_casting", "Empty-hand casting: {state}", java.util.Map.of("state", LocaleText.text(lineage, viewer,
                        emptyHand ? "gui.bind.on" : "gui.bind.off_state", emptyHand ? "on" : "off"))), NamedTextColor.AQUA),
                LocaleText.list(lineage, viewer, "gui.bind.empty_hand_description", List.of("Lineages that don't need a weapon", "can cast with an empty main hand.")).stream().map(Text::gray).toList()),
                event -> {
                    profile.emptyHand(!emptyHand);
                    redraw();
                });
        String hud = profile.hud();
        set(31, Items.of(Material.CLOCK, Text.plain(LocaleText.text(lineage, viewer, "gui.bind.cooldown_display", "Cooldown display: {mode}",
                java.util.Map.of("mode", LocaleText.text(lineage, viewer, "gui.bind." + hud, hud))), NamedTextColor.AQUA), List.of(
                Text.gray(LocaleText.text(lineage, viewer, "gui.bind.hud", "hud: actionbar while something is cooling down")),
                Text.gray(LocaleText.text(lineage, viewer, "gui.bind.cast", "cast: only when you cast")),
                Text.gray(LocaleText.text(lineage, viewer, "gui.bind.off", "off: nothing")))), event -> {
            profile.hud(HUD_MODES.get((HUD_MODES.indexOf(hud) + 1) % HUD_MODES.size()));
            redraw();
        });
        set(33, Items.of(Material.BARRIER, Text.plain(LocaleText.text(lineage, viewer, "gui.bind.reset", "Reset binds"), NamedTextColor.RED)), event -> {
            profile.clearBinds();
            redraw();
        });
        set(27, Items.of(Material.ARROW, Text.plain(LocaleText.text(lineage, viewer, "gui.bind.back", "Back"), NamedTextColor.WHITE)),
                event -> new ProfileMenu(lineage, origin, viewer).open(viewer));
        fill(Items.filler());
    }
}
