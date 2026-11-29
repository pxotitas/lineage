package lineage.px.script.actions;

import lineage.px.script.Action;

import java.util.Locale;
import java.util.Map;

public final class Actions {
    private static final Map<String, Action> ALL = Map.ofEntries(
            Map.entry("damage", new DamageAction()),
            Map.entry("potion", new PotionAction()),
            Map.entry("heal", new HealAction()),
            Map.entry("cleanse", new CleanseAction()),
            Map.entry("shield", new ShieldAction()),
            Map.entry("fire", new FireAction()),
            Map.entry("freeze", new FreezeAction()),
            Map.entry("dash", new DashAction()),
            Map.entry("launch", new LaunchAction()),
            Map.entry("pull", new PullAction()),
            Map.entry("teleport", new TeleportAction()),
            Map.entry("lightning", new LightningAction()),
            Map.entry("projectile", new ProjectileAction()),
            Map.entry("summon", new SummonAction()),
            Map.entry("particles", new ParticlesAction()),
            Map.entry("sound", new SoundAction()),
            Map.entry("temporary_wall", new WorldActions.TemporaryWall()),
            Map.entry("temporary_web", new WorldActions.TemporaryWeb()),
            Map.entry("ore_sense", new WorldActions.OreSense()),
            Map.entry("decoy", new WorldActions.Decoy()),
            Map.entry("recall_mount", new WorldActions.RecallMount()),
            Map.entry("road_roller", new WorldActions.RoadRoller()));

    private Actions() {
    }

    public static Action get(String name) {
        return ALL.get(name.toLowerCase(Locale.ROOT));
    }

    public static java.util.Set<String> names() {
        return ALL.keySet();
    }
}