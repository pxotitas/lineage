package lineage.px.bind;

import lineage.px.Lineage;
import lineage.px.content.AbilityDef;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;

public final class CooldownHud {
    private final Lineage lineage;

    public CooldownHud(Lineage lineage) {
        this.lineage = lineage;
    }

    // Shown only while something is cooling down and the player could cast, so it stays out of the way.
    public void show(Player player) {
        OriginClass origin = lineage.classOf(player).orElse(null);
        if (origin == null || !Profile.of(player).hud().equals("hud")) {
            return;
        }
        Component line = Component.empty();
        boolean cooling = false;
        boolean first = true;
        for (AbilityDef ability : origin.abilities()) {
            if (!origin.unlocked(player, ability) || !origin.canCast(player, ability) || Binds.of(player, ability) == Bind.NONE) {
                continue;
            }
            long remaining = origin.remaining(player, ability);
            cooling |= remaining > 0;
            if (!first) {
                line = line.append(Component.text("  |  ", NamedTextColor.DARK_GRAY));
            }
            first = false;
            line = line.append(Component.text(ability.name() + " ", NamedTextColor.GOLD))
                    .append(remaining > 0 ? Component.text((remaining / 1000 + 1) + "s", NamedTextColor.RED)
                            : Component.text("ready", NamedTextColor.GREEN));
        }
        if (cooling) {
            player.sendActionBar(line);
        }
    }
}
