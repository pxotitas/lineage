package lineage.px;

import arcana.px.api.Arcana;
import arcana.px.enchant.ArcanaEnchant;
import arcana.px.util.Fx;
import arcana.px.util.Text;
import lineage.px.data.Profile;
import lineage.px.menu.Icons;
import lineage.px.origin.Attributes;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import lineage.px.origins.Classes;
import lineage.px.rebirth.Rebirth;
import lineage.px.spawn.Homelands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;
import java.util.Optional;

public final class Lineage {
    private final JavaPlugin plugin;
    private final Homelands homelands;
    private final Rebirth rebirth;

    public Lineage(JavaPlugin plugin) {
        this.plugin = plugin;
        this.homelands = new Homelands(plugin);
        this.rebirth = new Rebirth(plugin, this);
    }

    public JavaPlugin plugin() {
        return plugin;
    }

    // Reads every class folder again. Text and numbers change right away; a lineage that is
    // new since the last load also gets its listeners here.
    public int reload() {
        lineage.px.content.Content.load(plugin);
        List<OriginClass> created = Classes.build(plugin.getLogger());
        for (OriginClass origin : created) {
            origin.enable(plugin);
            plugin.getServer().getPluginManager().registerEvents(origin, plugin);
        }
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            classOf(player).ifPresent(origin -> origin.refresh(player));
        }
        return Classes.all().size();
    }

    public Rebirth rebirth() {
        return rebirth;
    }

    public Homelands homelands() {
        return homelands;
    }

    public Optional<OriginClass> classOf(Player player) {
        return Classes.find(Profile.of(player).classId());
    }

    public void select(Player player, OriginClass origin) {
        Profile profile = Profile.of(player);
        clearKits(player);
        profile.reset(origin.id());
        Attributes.clear(player);
        player.sendActionBar(Text.info("Finding your homeland..."));
        homelands.find(origin).thenAccept(home -> {
            if (!player.isOnline()) {
                return;
            }
            player.teleport(home);
            player.setRespawnLocation(null);
            giveKit(player, origin);
            origin.refresh(player);
            origin.welcome(player);
            player.showTitle(Title.title(Component.text(origin.name(), NamedTextColor.GOLD),
                    Text.info("Welcome to the " + origin.homeland().label())));
            player.playSound(player, Sound.UI_TOAST_CHALLENGE_COMPLETE, 0.7f, 1.2f);
            Fx.burst(player.getLocation().add(0, 1, 0), Particle.TOTEM_OF_UNDYING, 30, 0.5, 0.3);
        });
    }

    public void change(Player player, OriginClass origin) {
        clear(player);
        select(player, origin);
    }

    public void clear(Player player) {
        classOf(player).ifPresent(origin -> origin.release(player));
        clearKits(player);
        Profile.of(player).reset(null);
        Attributes.clear(player);
    }

    public void giveKit(Player player, OriginClass origin) {
        ItemStack kit = origin.kit(Profile.of(player));
        if (kit == null) {
            return;
        }
        player.getInventory().addItem(kit).values().forEach(left -> player.getWorld().dropItem(player.getLocation(), left,
                item -> item.setOwner(player.getUniqueId())));
    }

    private static void clearKits(Player player) {
        var inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            if (Kits.isKit(inventory.getItem(slot))) {
                inventory.setItem(slot, null);
            }
        }
    }

    public ItemStack icon(OriginClass origin) {
        String texture = plugin.getConfig().getString("icons." + origin.id(), "");
        return texture.isEmpty() ? new ItemStack(origin.icon()) : Icons.texturedHead(texture);
    }

    public static List<String> affinityNames(OriginClass origin) {
        return origin.affinities().stream()
                .map(id -> Arcana.find(id).map(ArcanaEnchant::name).orElse(id))
                .toList();
    }
}
