package lineage.px;

import arcana.px.api.Arcana;
import arcana.px.enchant.ArcanaEnchant;
import arcana.px.util.Fx;
import arcana.px.util.Text;
import lineage.px.data.Profile;
import lineage.px.bind.Bind;
import lineage.px.bind.ExternalBind;
import lineage.px.data.ClassProgressStore;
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
import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.plugin.Plugin;

public final class Lineage {
    private final JavaPlugin plugin;
    private final Homelands homelands;
    private final Rebirth rebirth;
    private final ClassProgressStore progress;
    private final Map<String, ExternalBind> externalBinds = new LinkedHashMap<>();

    public Lineage(JavaPlugin plugin) {
        this.plugin = plugin;
        this.homelands = new Homelands(plugin);
        this.rebirth = new Rebirth(plugin, this);
        this.progress = new ClassProgressStore(plugin);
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

    public void registerExternalBind(ExternalBind bind) {
        externalBinds.put(bind.id(), bind);
    }

    public void unregisterExternalBinds(Plugin owner) {
        externalBinds.values().removeIf(bind -> bind.owner().equals(owner));
    }

    public List<ExternalBind> externalBinds() {
        return List.copyOf(externalBinds.values());
    }

    public boolean fireExternalBind(Player player, Bind pressed) {
        boolean emptyHand = player.getInventory().getItemInMainHand().isEmpty();
        for (ExternalBind bind : externalBinds.values()) {
            Bind configured = Bind.parse(Profile.of(player).binds().get(bind.id()), bind.defaultBind());
            boolean matches = configured == pressed || (emptyHand && configured == Bind.SHIFT_RMB
                    && bind.emptyHandBind() == pressed && pressed != Bind.SHIFT_RMB);
            if (matches) {
                bind.cast(player);
                return true;
            }
        }
        return false;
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
        if (origin.id().equals(profile.classId())) {
            origin.refresh(player);
            return;
        }
        String previous = profile.classId();
        if (previous != null && !previous.equals(origin.id())) {
            progress.save(player, profile, previous);
        }
        clearKits(player);
        profile.reset(origin.id());
        progress.restore(player, profile, origin.id());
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

    // Prestige: the player starts over at level 1 as the evolved lineage and keeps the old passives.
    public boolean evolve(Player player, OriginClass origin) {
        String into = origin.def().evolvesInto();
        OriginClass target = into == null ? null : Classes.find(into).orElse(null);
        if (target == null || !origin.mastered(player)) {
            return false;
        }
        origin.release(player);
        clearKits(player);
        Profile profile = Profile.of(player);
        profile.reset(target.id());
        profile.prestige(origin.id());
        Attributes.clear(player);
        giveKit(player, target);
        target.refresh(player);
        target.welcome(player);
        player.showTitle(Title.title(Component.text(target.name(), NamedTextColor.GOLD),
                Text.info(origin.name() + " has evolved")));
        player.playSound(player, Sound.UI_TOAST_CHALLENGE_COMPLETE, 1f, 0.8f);
        player.playSound(player, Sound.BLOCK_END_PORTAL_SPAWN, 0.6f, 1.4f);
        Fx.burst(player.getLocation().add(0, 1, 0), Particle.END_ROD, 80, 0.8, 0.2);
        return true;
    }

    public void change(Player player, OriginClass origin) {
        Profile profile = Profile.of(player);
        if (profile.hasClass() && !origin.id().equals(profile.classId())) {
            progress.save(player, profile, profile.classId());
        }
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
