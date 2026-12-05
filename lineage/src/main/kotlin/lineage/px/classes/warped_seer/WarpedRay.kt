package lineage.px.classes.warped_seer

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// A straight purple bolt: damage and a short slow on the first one it reaches.
class WarpedRay : Ability("warped_ray", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val windup = context.paramInt("windup-ticks", 5)
        context.services.vfx.particles.animate(windup) { _ ->
            player.world.spawnParticle(Particle.PORTAL, player.eyeLocation.add(player.location.direction.multiply(0.6)), 6, 0.1, 0.1, 0.1, 0.3)
        }
        player.world.playSound(player.location, Sound.ENTITY_ENDERMAN_AMBIENT, 0.6f, 1.6f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            val hit = Hitscan.line(player, context.param("range", 14.0), context.param("width", 0.4))
            val target = hit.targets.firstOrNull { !(it is Player && Allies.allied(player, it)) }
            val end = target?.location?.add(0.0, target.height / 2, 0.0) ?: hit.end
            Hitscan.draw(context.services.vfx.particles, player, end, Color.fromRGB(150, 60, 220), 0.9f)
            end.world.spawnParticle(Particle.REVERSE_PORTAL, end, 12, 0.2, 0.2, 0.2, 0.05)
            if (target != null) {
                context.services.damage.deal(player, target, context.param("damage", 6.0))
                context.services.status.apply(target, StatusType.SLOW, context.ticks("slow", 1.0), player, 0.3)
            }
            player.world.playSound(player.location, Sound.ENTITY_SHULKER_SHOOT, 0.8f, 1.4f)
        }, windup.toLong())
        return CastResult.Ok
    }
}
