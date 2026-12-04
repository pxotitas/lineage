package lineage.px.bosses.kira

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossStand
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// "Look over here!": a little tank that rolls after the nearest player and explodes on contact. Outrun it for 8 seconds.
class SheerHeartAttack : Move("sheer_heart_attack", 400, range = 24.0, weight = 2) {
    override fun use(boss: Boss, target: Player) {
        var at: Location = Steering.ground(boss.body.location.add(boss.body.location.direction.setY(0).normalize()))
        val model = BossStand.spawn("sheer_heart_attack", at)?.also { it.animate("idle", true) }
        boss.busy(10)
        boss.shout("sha", 24.0)
        var age = 0
        var done = false
        fun step() {
            if (done) return
            age++
            val chase = boss.around(at, 24.0).minByOrNull { it.location.distanceSquared(at) }
            if (chase != null) {
                val direction = chase.location.toVector().subtract(at.toVector()).setY(0)
                if (direction.lengthSquared() > 1.0E-4) at = Steering.ground(at.clone().add(direction.normalize().multiply(0.28))).setDirection(direction)
            }
            model?.place(at) ?: Fx.dust(listOf(at.clone().add(0.0, 0.3, 0.0)), Color.fromRGB(90, 90, 100), 1.4f)
            if (age % 20 == 0) at.world.playSound(at, Sound.BLOCK_NOTE_BLOCK_BIT, 1f, 1.8f)
            val touched = chase != null && chase.location.distance(at) < 1.2
            if (touched || age >= 160 || !boss.alive) {
                done = true
                model?.close()
                Fx.blast(at, 3.0)
                if (boss.alive) boss.around(at, 3.0).forEach { boss.hit(it, 9.0) }
                return
            }
            boss.ctx.later(1) { step() }
        }
        at.world.spawnParticle(Particle.SMOKE, at, 10, 0.2, 0.1, 0.2, 0.01)
        step()
    }
}
