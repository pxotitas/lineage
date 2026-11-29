package lineage.px.origins;

import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

/** The secret primary lineage. Its passive is strongest in darkness; direct sunlight is its weakness. */
public final class Herobrine extends OriginClass {
    @Override
    public void tick(Player player, Profile profile) {
        if (!is(player)) return;
        if (player.getLocation().getBlock().getLightLevel() <= 7) {
            PotionEffect current = player.getPotionEffect(PotionEffectType.SPEED);
            if (current == null || current.getDuration() <= 25 || current.getAmplifier() < 0) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 40, 0, true, false, false));
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onSunlightDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player) || !is(player)) return;
        long time = player.getWorld().getTime() % 24000L;
        boolean daylight = time < 12000L && !player.getWorld().hasStorm()
                && !player.getWorld().isThundering()
                && player.getLocation().getBlock().getLightFromSky() >= 12;
        if (daylight) event.setDamage(event.getDamage() * 1.20);
    }
}
