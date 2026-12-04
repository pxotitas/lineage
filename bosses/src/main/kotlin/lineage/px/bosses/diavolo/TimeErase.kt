package lineage.px.bosses.diavolo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// Epitaph marks the target first (red glow over the head), then time skips: Diavolo vanishes and lands behind them.
// Turning around or moving away in that window is the answer.
class TimeErase : Move("time_erase", 280, range = 20.0, weight = 2) {
    override fun use(boss: Boss, target: Player) {
        val body = boss.body
        boss.busy(MARK + 16)
        target.sendActionBar(boss.ctx.lang.text(target, "bosses.diavolo.shout.epitaph"))
        target.playSound(target.location, Sound.BLOCK_AMETHYST_BLOCK_RESONATE, 1f, 0.5f)
        repeat(MARK / 4) { i ->
            boss.later(i * 4 + 1) { Fx.dust(Fx.ring(target.location.add(0.0, 2.3, 0.0), 0.4, 10), Color.RED, 1f) }
        }
        boss.later(MARK) {
            boss.shout("king_crimson", 32.0)
            body.world.playSound(body.location, Sound.ENTITY_ENDERMAN_TELEPORT, 1.2f, 0.5f)
            body.isInvisible = true
            boss.teleport(Fx.behind(target, 1.6))
            boss.face(target.location)
            boss.later(10) {
                body.isInvisible = false
                body.swingMainHand()
                boss.stand?.front(10, "punch")
                if (target.location.distance(body.location) < 3.5) {
                    boss.hit(target, 12.0)
                    target.velocity = body.location.direction.setY(0).normalize().multiply(1.1).setY(0.35)
                }
                body.world.spawnParticle(Particle.DAMAGE_INDICATOR, body.location.add(0.0, 1.0, 0.0), 10, 0.4, 0.4, 0.4)
            }
        }
    }

    private companion object {
        const val MARK = 28
    }
}
