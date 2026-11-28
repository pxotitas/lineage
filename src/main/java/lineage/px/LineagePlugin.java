package lineage.px;

import arcana.px.api.Arcana;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import lineage.px.command.ClassCommand;
import lineage.px.data.Profile;
import lineage.px.bind.BindListener;
import lineage.px.bind.CooldownHud;
import lineage.px.effect.EffectListener;
import lineage.px.listener.AffinityListener;
import lineage.px.listener.KitGuard;
import lineage.px.listener.SessionListener;
import lineage.px.origin.OriginClass;
import lineage.px.origins.Classes;
import lineage.px.world.PlacedOres;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class LineagePlugin extends JavaPlugin {
    private static final int AFFINITY_LEVEL = 15;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        Lineage lineage = new Lineage(this);
        PluginManager plugins = getServer().getPluginManager();
        int count = lineage.reload();
        getLogger().info("Loaded " + count + " lineages.");
        EffectListener effects = new EffectListener(lineage);
        CooldownHud hud = new CooldownHud(lineage);
        plugins.registerEvents(effects, this);
        plugins.registerEvents(new BindListener(lineage), this);
        plugins.registerEvents(new SessionListener(this, lineage), this);
        plugins.registerEvents(new AffinityListener(lineage), this);
        plugins.registerEvents(lineage.rebirth(), this);
        plugins.registerEvents(new KitGuard(), this);
        plugins.registerEvents(new PlacedOres(this), this);
        lineage.rebirth().load();

        Arcana.setLevelBonus((player, enchant) -> lineage.classOf(player)
                .filter(origin -> origin.affinities().contains(enchant.id()) && Profile.of(player).level() >= AFFINITY_LEVEL)
                .map(origin -> 1).orElse(0));
        Arcana.setAffinityProvider(enchant -> Classes.all().stream()
                .filter(origin -> origin.affinities().contains(enchant.id()))
                .map(OriginClass::name).toList());

        getServer().getScheduler().runTaskTimer(this, () -> {
            for (Player player : getServer().getOnlinePlayers()) {
                lineage.classOf(player).ifPresent(origin -> origin.tick(player, Profile.of(player)));
                effects.tick(player);
            }
        }, 20L, 20L);
        getServer().getScheduler().runTaskTimer(this, () -> getServer().getOnlinePlayers().forEach(hud::show), 10L, 10L);
        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS,
                event -> new ClassCommand(lineage).register(event.registrar()));
        lineage.homelands().precompute();
    }

    @Override
    public void onDisable() {
        Classes.loaded().forEach(OriginClass::disable);
        Arcana.setLevelBonus((player, enchant) -> 0);
        Arcana.setAffinityProvider(enchant -> List.of());
    }
}
