package lineage.px.origin;

import org.bukkit.Material;

import java.util.ArrayList;
import java.util.List;

public final class ClassInfo {
    final String id;
    final String name;
    final Material icon;
    final List<String> description = new ArrayList<>();
    final List<String> affinities = new ArrayList<>();
    final List<Skill> skills = new ArrayList<>();
    final List<String> branches = new ArrayList<>();
    Homeland homeland;
    String passive = "";
    String weakness = "";
    String abilityName = "";
    String abilityDescription = "";
    int cooldownSeconds = 10;

    private ClassInfo(String id, String name, Material icon) {
        this.id = id;
        this.name = name;
        this.icon = icon;
    }

    public static ClassInfo of(String id, String name, Material icon) {
        return new ClassInfo(id, name, icon);
    }

    public ClassInfo describe(String... lines) {
        description.addAll(List.of(lines));
        return this;
    }

    public ClassInfo homeland(Homeland homeland) {
        this.homeland = homeland;
        return this;
    }

    public ClassInfo affinity(String... enchants) {
        affinities.addAll(List.of(enchants));
        return this;
    }

    public ClassInfo passive(String passive) {
        this.passive = passive;
        return this;
    }

    public ClassInfo weakness(String weakness) {
        this.weakness = weakness;
        return this;
    }

    public ClassInfo ability(String name, int cooldownSeconds, String description) {
        this.abilityName = name;
        this.cooldownSeconds = cooldownSeconds;
        this.abilityDescription = description;
        return this;
    }

    public ClassInfo branch(String name, Skill first, Skill second) {
        int index = branches.size();
        branches.add(name);
        skills.add(new Skill(first.id(), first.name(), index, 0, first.maxRank(), first.description()));
        skills.add(new Skill(second.id(), second.name(), index, 1, second.maxRank(), second.description()));
        return this;
    }

    public static Skill skill(String id, String name, int maxRank, String description) {
        return new Skill(id, name, 0, 0, maxRank, description);
    }
}
