package lineage.px.bosses.ringo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Move
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import java.util.UUID

// Mandom: everyone close goes back to where they stood six seconds ago, then Ringo shoots them.
class Rewind(private val history: Map<UUID, ArrayDeque<Location>>) : Move("rewind", 400, range = 16.0, phase = 1) {
    override fun use(boss: Boss, target: Player) {
        boss.busy(40)
        boss.shout("mandom", 24.0)
        val caught = boss.nearby(16.0)
        caught.forEach {
            it.world.spawnParticle(Particle.ENCHANT, it.location.add(0.0, 1.0, 0.0), 60, 0.5, 0.8, 0.5, 0.8)
            it.world.playSound(it.location, Sound.BLOCK_NOTE_BLOCK_CHIME, 1f, 0.6f)
        }
        boss.later(20) {
            val back = caught.filter { boss.fair(it) }.mapNotNull { player ->
                history[player.uniqueId]?.firstOrNull()?.takeIf { it.world == player.world }?.let { player.teleport(it); player }
            }
            boss.later(10) {
                back.filter { boss.fair(it) }.forEach {
                    boss.hit(it, 7.0)
                    it.world.playSound(it.location, Sound.ENTITY_GENERIC_EXPLODE, 0.5f, 2f)
                }
            }
        }
    }
}
