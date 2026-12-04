package lineage.px.bosses.kira

import lineage.px.bosses.core.Boss
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Everyone nearby goes back to where they stood five seconds ago; Kira is back home at half health.
object BitesTheDust {
    fun trigger(boss: Boss, history: Map<UUID, ArrayDeque<Location>>) {
        boss.shout("bites_the_dust", 64.0)
        boss.nearby(40.0).forEach { player ->
            history[player.uniqueId]?.firstOrNull()?.takeIf { it.world == player.world }?.let { player.teleport(it.clone().setDirection(player.location.direction)) }
            player.addPotionEffect(PotionEffect(PotionEffectType.BLINDNESS, 30, 0, false, false, false))
            player.playSound(player.location, Sound.BLOCK_BELL_RESONATE, 1f, 0.6f)
        }
        boss.teleport(boss.home)
        boss.body.health = boss.maxHealth * 0.5
        boss.busy(30)
        boss.body.world.spawnParticle(Particle.REVERSE_PORTAL, boss.body.location.add(0.0, 1.0, 0.0), 120, 1.0, 1.5, 1.0, 0.1)
    }
}
