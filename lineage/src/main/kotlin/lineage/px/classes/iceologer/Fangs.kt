package lineage.px.classes.iceologer

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.util.Vector
import java.util.UUID

// Illager magic: a row of evoker fangs bursts from the ground one after another. Runes mark each spot first.
// Fan of Fangs sends three rows out in a fan.
class Fangs : Ability("fangs", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val forward = player.location.direction.setY(0).normalize()
        val rows = if (context.has("fang_fan")) listOf(-context.param("fan-angle", 25.0), 0.0, context.param("fan-angle", 25.0)) else listOf(0.0)
        val hit = HashSet<UUID>()
        rows.forEach { angle -> row(context, forward.clone().rotateAroundY(Math.toRadians(angle)), hit) }
        player.world.playSound(player.location, Sound.ENTITY_EVOKER_CAST_SPELL, 1f, 1.1f)
        return CastResult.Ok
    }

    private fun row(context: CastContext, direction: Vector, hit: MutableSet<UUID>) {
        val player = context.player
        val plugin = context.services.plugin
        val length = context.param("length", 8.0).toInt()
        val gap = context.paramInt("gap-ticks", 2)
        val bite = 6
        for (i in 1..length) {
            val spot = Props.ground(player.location.add(direction.clone().multiply(i.toDouble())).add(0.0, 1.5, 0.0)) ?: continue
            plugin.server.scheduler.runTaskLater(plugin, Runnable {
                if (!player.isOnline) return@Runnable
                spot.world.spawnParticle(Particle.ENCHANT, spot.clone().add(0.0, 0.2, 0.0), 8, 0.3, 0.05, 0.3, 0.2)
                Conclave.fang(spot, bite)
            }, (i * gap).toLong())
            plugin.server.scheduler.runTaskLater(plugin, Runnable {
                if (!player.isOnline) return@Runnable
                Friends.foes(player, spot, 1.0).filter { hit.add(it.uniqueId) }.forEach {
                    context.services.damage.deal(player, it, context.param("damage", 5.0))
                    it.velocity = it.velocity.setY(context.param("lift", 0.35))
                }
            }, (i * gap + bite).toLong())
        }
    }
}
