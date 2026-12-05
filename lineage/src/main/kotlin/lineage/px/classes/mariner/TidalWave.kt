package lineage.px.classes.mariner

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.util.Vector
import java.util.UUID
import kotlin.math.abs

// A wave rolls forward: enemies get hurt and thrown back, allies get their fire put out. Sea Salt also heals them.
class TidalWave : Ability("tidal_wave", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val origin = player.location
        val forward = origin.direction.setY(0).normalize()
        val side = Vector(-forward.z, 0.0, forward.x)
        val length = context.param("length", 8.0)
        val width = context.param("width", 5.0)
        val travel = context.paramInt("travel-ticks", 10)
        context.services.vfx.telegraph.line(origin.clone().add(0.0, 0.1, 0.0), forward, length, context.paramInt("windup-ticks", 8), Color.fromRGB(60, 140, 220)) {
            val hit = HashSet<UUID>()
            var age = 0
            origin.world.playSound(origin, Sound.ENTITY_GENERIC_SPLASH, 1.5f, 0.6f)
            context.services.vfx.particles.animate(travel) { _ ->
                if (!player.isOnline) return@animate
                val front = length * ++age / travel
                for (s in -2..2) {
                    val at = origin.clone().add(forward.clone().multiply(front)).add(side.clone().multiply(s * width / 5))
                    at.world.spawnParticle(Particle.SPLASH, at.clone().add(0.0, 1.0, 0.0), 6, 0.3, 0.6, 0.3, 0.0)
                    at.world.spawnParticle(Particle.BUBBLE_POP, at.clone().add(0.0, 1.6, 0.0), 2, 0.3, 0.2, 0.3, 0.0)
                }
                val reach = { x: org.bukkit.Location ->
                    val d = x.toVector().subtract(origin.toVector())
                    abs(d.dot(forward) - front) < 1.2 && abs(d.dot(side)) <= width / 2
                }
                Friends.foes(player, origin, length + 2).filter { reach(it.location) && hit.add(it.uniqueId) }.forEach {
                    context.services.damage.deal(player, it, context.param("damage", 5.0))
                    it.velocity = forward.clone().multiply(context.param("push", 1.4)).setY(0.45)
                }
                Friends.around(player, origin, length + 2).filter { it != player && reach(it.location) && hit.add(it.uniqueId) }.forEach {
                    it.fireTicks = 0
                    if (context.has("sea_salt")) it.heal(context.param("salt-heal", 3.0))
                }
            }
        }
        return CastResult.Ok
    }
}
