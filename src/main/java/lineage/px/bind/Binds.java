package lineage.px.bind;

import lineage.px.content.AbilityDef;
import lineage.px.data.Profile;
import org.bukkit.entity.Player;

public final class Binds {
    private Binds() {
    }

    public static Bind of(Player player, AbilityDef ability) {
        return Bind.parse(Profile.of(player).binds().get(ability.id()), ability.bind());
    }

    public static void set(Player player, AbilityDef ability, Bind bind) {
        Profile.of(player).bind(ability.id(), bind == ability.bind() ? null : bind.name());
    }
}
