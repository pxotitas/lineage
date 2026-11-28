package lineage.px.origins;

import lineage.px.origin.OriginClass;

import java.util.List;
import java.util.Optional;

public final class Classes {
    private static final List<OriginClass> ALL = List.of(
            new Samurai(), new Nomad(), new Frostborn(), new Druid(), new Mariner(),
            new BogWitch(), new Deepdelver(), new SculkWarden(), new InfernalSmith(), new Ranger(),
            new Beastmaster(), new JungleShaman(), new Sporeling(), new Gunslinger(), new PaleWatcher(),
            new Dinosaur(), new TheWorld(), new Necromancer(), new Arachno(), new Iceologer());

    private Classes() {
    }

    public static List<OriginClass> all() {
        return ALL;
    }

    public static Optional<OriginClass> find(String id) {
        return id == null ? Optional.empty() : ALL.stream().filter(origin -> origin.id().equals(id)).findFirst();
    }
}
