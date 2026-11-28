package lineage.px.menu;

import arcana.px.api.Arcana;
import arcana.px.menu.EnchantsMenu;
import arcana.px.menu.Items;
import arcana.px.menu.Menu;
import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.bind.Binds;
import lineage.px.data.Profile;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import lineage.px.origins.Classes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public final class ProfileMenu extends Menu {
    private static final int[] AFFINITY_SLOTS = {37, 38, 39};
    private static final int[] ABILITY_SLOTS = {29, 30, 31, 32, 33};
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
                List.of(Text.gray(origin.points(viewer) + " point(s) to spend"), Component.empty(),
                        Text.plain("Click to open", NamedTextColor.YELLOW)))),
                event -> new SkillTreeMenu(lineage, origin, viewer).open(viewer));
        set(24, Items.of(Material.COMPARATOR, Text.plain("Binds and settings", NamedTextColor.AQUA),
                List.of(Text.gray("Choose which key casts each ability."), Component.empty(),
                        Text.plain("Click to open", NamedTextColor.YELLOW))),
                event -> new BindMenu(lineage, origin, viewer).open(viewer));
        var abilities = origin.abilities();
        for (int i = 0; i < abilities.size() && i < ABILITY_SLOTS.length; i++) {
            var ability = abilities.get(i);
            boolean locked = !origin.unlocked(viewer, ability);
            List<Component> lore = new ArrayList<>(Icons.wrap(ability.description(), NamedTextColor.GRAY));
            lore.add(Component.empty());
            lore.add(Text.gray("Cooldown: " + Math.round(origin.cooldownSeconds(viewer, ability) * 10) / 10.0 + "s"));
            lore.add(Text.gray("Bind: " + Binds.of(viewer, ability).label()));
            if (locked) {
                lore.add(Text.plain("Unlocked in the skill tree", NamedTextColor.RED));
            }
            if (!ability.nodes().isEmpty()) {
                lore.add(Text.plain("Click for its upgrades", NamedTextColor.YELLOW));
            }
            set(ABILITY_SLOTS[i], Items.of(locked ? Material.GRAY_DYE : Material.BLAZE_POWDER,
                    Text.plain(ability.name(), locked ? NamedTextColor.DARK_GRAY : NamedTextColor.GOLD), lore),
                    event -> {
                        if (!ability.nodes().isEmpty()) {
                            new SkillTreeMenu(lineage, origin, viewer, ability).open(viewer);
                        }
                    });
        }
        List<String> affinities = origin.affinities();
        for (int i = 0; i < affinities.size() && i < AFFINITY_SLOTS.length; i++) {
            int slot = AFFINITY_SLOTS[i];
            Arcana.find(affinities.get(i)).ifPresent(enchant -> set(slot, Items.of(Material.ENCHANTED_BOOK,
                    Text.plain(enchant.name(), NamedTextColor.AQUA), merge(EnchantsMenu.lore(enchant),
                            List.of(Component.empty(), Text.plain("+1 level for you from lineage level 15.", NamedTextColor.GOLD))))));
        }
        String into = origin.def().evolvesInto();
        if (into != null) {
            boolean ready = origin.mastered(viewer);
            String name = Classes.find(into).map(OriginClass::name).orElse(into);
            set(41, Items.glow(Items.of(ready ? Material.NETHER_STAR : Material.FIREWORK_STAR,
                    Text.plain(ready ? "Evolve into " + name : "Evolution: " + name, NamedTextColor.LIGHT_PURPLE),
                    ready ? List.of(Text.gray("You mastered every skill."), Text.gray("Start over at level 1 as " + name + ","),
                            Text.gray("keeping your " + origin.name() + " passives."), Component.empty(),
                            Text.plain("Click to evolve", NamedTextColor.YELLOW))
                            : List.of(Text.gray("Master every node of every tree"), Text.gray("to unlock it.")))), event -> {
                if (ready && lineage.evolve(viewer, origin)) {
                    viewer.closeInventory();
                }
            });
        }
        if (origin.def().kitMaterial() != null && Kits.find(viewer, origin.id()).isEmpty()) {
            set(43, Items.of(Material.CHEST, Text.plain("Get your lineage item back", NamedTextColor.YELLOW),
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
