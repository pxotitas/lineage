package lineage.px.origins;

import lineage.px.content.ClassDef;
import lineage.px.content.Content;
import lineage.px.origin.CustomClass;
import lineage.px.origin.OriginClass;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.logging.Logger;

public final class Classes {
    // Java behaviors that a class.json can point at with "behavior". Anything else is "custom".
    private static final Map<String, Supplier<OriginClass>> BEHAVIORS = Map.ofEntries(
            Map.entry("samurai", Samurai::new), Map.entry("nomad", Nomad::new),
            Map.entry("frostborn", Frostborn::new), Map.entry("druid", Druid::new),
            Map.entry("mariner", Mariner::new), Map.entry("bog_witch", BogWitch::new),
            Map.entry("deepdelver", Deepdelver::new), Map.entry("sculk_warden", SculkWarden::new),
            Map.entry("infernal_smith", InfernalSmith::new), Map.entry("ranger", Ranger::new),
            Map.entry("beastmaster", Beastmaster::new), Map.entry("jungle_shaman", JungleShaman::new),
            Map.entry("sporeling", Sporeling::new), Map.entry("gunslinger", Gunslinger::new),
            Map.entry("pale_watcher", PaleWatcher::new), Map.entry("dinosaur", Dinosaur::new),
            Map.entry("world", TheWorld::new), Map.entry("necromancer", Necromancer::new),
            Map.entry("arachno", Arachno::new), Map.entry("iceologer", Iceologer::new),
            Map.entry("king_crimson", KingCrimson::new), Map.entry("november_rain", NovemberRain::new),
            Map.entry("hamon", Hamon::new), Map.entry("spin", Spin::new),
            Map.entry("c_moon", CMoon::new), Map.entry("made_in_heaven", MadeInHeaven::new),
            Map.entry("magmaborn", Magmaborn::new), Map.entry("warped_seer", WarpedSeer::new),
            Map.entry("apiarist", Apiarist::new), Map.entry("herobrine", Herobrine::new));

    private static final Map<String, OriginClass> LOADED = new LinkedHashMap<>();
    private static List<OriginClass> enabled = List.of();

    private Classes() {
    }

    // Matches every class.json with its behavior. Instances survive a reload, so only
    // classes that are new since the last call come back and still need their listeners.
    public static List<OriginClass> build(Logger logger) {
        List<OriginClass> created = new ArrayList<>();
        List<OriginClass> active = new ArrayList<>();
        for (ClassDef def : Content.classes()) {
            OriginClass origin = LOADED.get(def.id());
            if (origin == null) {
                Supplier<OriginClass> behavior = BEHAVIORS.get(def.behavior());
                if (behavior == null && !def.behavior().equals("custom")) {
                    logger.warning("Lineage " + def.id() + " has unknown behavior '" + def.behavior() + "', using custom.");
                }
                origin = behavior == null ? new CustomClass() : behavior.get();
                LOADED.put(def.id(), origin);
                created.add(origin);
            }
            origin.define(def);
            if (def.enabled()) {
                active.add(origin);
            }
        }
        enabled = List.copyOf(active);
        return created;
    }

    public static List<OriginClass> all() {
        return enabled;
    }

    public static List<OriginClass> loaded() {
        return List.copyOf(LOADED.values());
    }

    public static Optional<OriginClass> find(String id) {
        return id == null ? Optional.empty() : enabled.stream().filter(origin -> origin.id().equals(id)).findFirst();
    }
}
