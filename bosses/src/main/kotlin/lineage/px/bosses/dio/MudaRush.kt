package lineage.px.bosses.dio

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// The World steps forward and rushes everything in front of DIO: many small hits.
class MudaRush : Move("muda_rush", 140, range = 5.0) {
    override fun use(boss: Boss, target: Player) {
        val origin = boss.body.location
        val direction = target.location.toVector().subtract(origin.toVector()).setY(0).normalize()
        boss.busy(46)
        boss.cone(origin, direction, 4.0, 70.0, 12, Color.fromRGB(255, 220, 80)) {
            boss.shout("muda", 24.0)
            boss.stand?.front(34, "barrage", true)
            repeat(8) { i ->
                boss.later(i * 4 + 1) {
                    boss.around(origin, 4.5).filter { Fx.inCone(it, origin, direction, 4.0, 70.0) }.forEach {
                        it.noDamageTicks = 0
                        boss.hit(it, 1.6)
                    }
                    origin.world.spawnParticle(Particle.CRIT, origin.clone().add(direction.clone().multiply(1.8)).add(0.0, 1.2, 0.0), 10, 0.6, 0.5, 0.6, 0.2)
                    origin.world.playSound(origin, Sound.ENTITY_PLAYER_ATTACK_STRONG, 0.7f, 1.4f)
                }
            }
            boss.later(34) { boss.stand?.stop("barrage") }
        }
    }
}
