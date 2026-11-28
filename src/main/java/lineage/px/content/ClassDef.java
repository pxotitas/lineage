package lineage.px.content;

import lineage.px.origin.Homeland;
import org.bukkit.Material;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public record ClassDef(String id, String name, Material icon, String behavior, int order, boolean enabled,
                       Material kitMaterial, String kitName, boolean kitless, List<String> description,
                       Homeland homeland, List<String> affinities, String passive, String weakness,
                       List<AbilityDef> abilities, List<NodeDef> nodes, Map<String, Double> params,
                       List<EffectDef> effects, String evolvesInto, String evolvesFrom) {

    public Optional<AbilityDef> ability(String id) {
        return abilities.stream().filter(ability -> ability.id().equals(id)).findFirst();
    }

    public AbilityDef primary() {
        return abilities.isEmpty() ? null : abilities.getFirst();
    }

    public List<NodeDef> allNodes() {
        List<NodeDef> all = new ArrayList<>(nodes);
        abilities.forEach(ability -> all.addAll(ability.nodes()));
        return all;
    }

    public Optional<NodeDef> node(String id) {
        return allNodes().stream().filter(node -> node.id().equals(id)).findFirst();
    }

    public int totalCost() {
        return allNodes().stream().mapToInt(node -> node.max() * node.cost()).sum();
    }
}
