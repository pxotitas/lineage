package lineage.px.effect;

import lineage.px.content.AbilityDef;
import lineage.px.origin.OriginClass;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Locale;

public final class CastEffects {
    private CastEffects() {
    }

    // {"on_cast": "speed", "ability": "dynamite", "seconds": 4} runs on the caster after that ability goes off.
    // Without "ability" it follows every ability of the lineage.
    public static void apply(OriginClass origin, Player player, AbilityDef ability) {
        for (Applied applied : origin.active(player)) {
            var effect = applied.effect();
            String only = effect.str("ability", null);
            if (!effect.type().equals("on_cast") || (only != null && !only.equals(ability.id()))) {
                continue;
            }
            double amount = effect.num("amount", 0) + applied.value();
            int ticks = (int) Math.round(effect.num("seconds", 4) * 20);
            switch (effect.key().toLowerCase(Locale.ROOT)) {
                case "heal" -> {
                    var max = player.getAttribute(Attribute.MAX_HEALTH);
                    player.setHealth(Math.min(max == null ? 20 : max.getValue(), player.getHealth() + amount));
                }
                case "absorption" -> origin.shield(player, amount, ticks);
                case "cleanse" -> player.getActivePotionEffects().stream()
                        .filter(active -> active.getType().getEffectCategory() == PotionEffectType.Category.HARMFUL)
                        .forEach(active -> player.removePotionEffect(active.getType()));
                default -> {
                    PotionEffectType type = EffectListener.potion(effect.key());
                    if (type != null) {
                        int amplifier = (int) effect.num("amplifier", Math.max(0, applied.rank() - 1));
                        player.addPotionEffect(new PotionEffect(type, ticks, amplifier));
                    }
                }
            }
        }
    }
}
