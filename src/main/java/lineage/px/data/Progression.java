package lineage.px.data;

import arcana.px.util.Fx;
import arcana.px.util.Text;
import lineage.px.origins.Classes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public final class Progression {
    private Progression() {
    }

    public static void grant(Player player, int amount) {
        Profile profile = Profile.of(player);
        if (!profile.hasClass() || amount <= 0 || profile.level() >= Profile.MAX_LEVEL) {
            return;
        }
        double bonus = Classes.find(profile.classId()).map(origin -> origin.xpBonus(player)).orElse(0.0);
        int xp = profile.xp() + (int) Math.round(amount * (1 + Math.max(-0.9, bonus)));
        int level = profile.level();
        boolean leveled = false;
        while (level < Profile.MAX_LEVEL && xp >= Profile.xpToNext(level)) {
            xp -= Profile.xpToNext(level);
            level++;
            leveled = true;
        }
        profile.level(level);
        profile.xp(level >= Profile.MAX_LEVEL ? 0 : xp);
        if (leveled) {
            levelUp(player, level);
        }
    }

    private static void levelUp(Player player, int level) {
        Classes.find(Profile.of(player).classId()).ifPresent(origin -> {
            origin.refresh(player);
            player.showTitle(Title.title(Component.text(origin.name(), NamedTextColor.GOLD),
                    Text.info("Level " + level + (level >= Profile.MAX_LEVEL ? " (max)" : "") + ", +" + Profile.pointsFor(level) + " skill point" + (Profile.pointsFor(level) > 1 ? "s" : ""))));
        });
        player.playSound(player, Sound.ENTITY_PLAYER_LEVELUP, 0.8f, 1.2f);
        Fx.burst(player.getLocation().add(0, 1, 0), Particle.TOTEM_OF_UNDYING, 20, 0.4, 0.3);
    }
}
