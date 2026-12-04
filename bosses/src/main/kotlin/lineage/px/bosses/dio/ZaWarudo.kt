package lineage.px.bosses.dio

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// "ZA WARUDO!": after a loud warning, time stops for whoever is looking at DIO. Turn your back and you keep moving.
// While time is stopped he slips behind his target and sets knives that all land when it starts again.
class ZaWarudo : Move("za_warudo", 500, range = 20.0, phase = 1, weight = 3) {
    override fun use(boss: Boss, target: Player) {
        val body = boss.body
        boss.busy(30 + STOP + 10)
        boss.shout("za_warudo")
        boss.stand?.front(30, "time_stop")
        body.world.playSound(body.location, Sound.BLOCK_BELL_USE, 2f, 0.5f)
        boss.later(30) {
            val caught = boss.nearby(20.0).filter { looking(it, boss) }
            caught.forEach { boss.status(it, "TIME_STOP", STOP) }
            body.world.spawnParticle(Particle.REVERSE_PORTAL, body.location.add(0.0, 1.0, 0.0), 200, 6.0, 2.0, 6.0, 0.0)
            body.world.playSound(body.location, Sound.BLOCK_BEACON_DEACTIVATE, 2f, 0.5f)
            val victim = caught.firstOrNull() ?: return@later
            boss.teleport(Fx.behind(victim, 2.0))
            boss.later(STOP) {
                caught.forEach { boss.hit(it, 10.0) }
                body.world.playSound(body.location, Sound.ITEM_TRIDENT_HIT, 1.5f, 1.2f)
            }
        }
    }

    private fun looking(player: Player, boss: Boss): Boolean {
        val toBoss = boss.body.location.toVector().subtract(player.eyeLocation.toVector()).normalize()
        return player.eyeLocation.direction.dot(toBoss) > 0.3
    }

    private companion object {
        const val STOP = 40
    }
}
