package lineage.px.classes.samurai

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound

// A thousand cuts: the cone is shown first, then the samurai jumps from enemy to enemy inside it. The last cut is the big one.
class ThousandCuts : Ability("thousand_cuts", AbilitySlot.ULTIMATE) {
    override fun check(context: CastContext): CastResult =
        if (targets(context).isEmpty()) CastResult.Fail("cast.no-target") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 8.0)
        val interval = context.paramInt("interval-ticks", 6).coerceAtLeast(1)
        player.world.playSound(player.location, Sound.ITEM_TRIDENT_RIPTIDE_1, 1f, 1.4f)
        context.services.messages.actionBar(player, "classes.samurai.shout.thousand_cuts")
        context.services.vfx.telegraph.cone(player.location.add(0.0, 0.2, 0.0), player.location.direction, range, context.param("arc", 70.0),
            context.paramInt("windup-ticks", 10), Color.fromRGB(255, 170, 200)) {
            val marked = targets(context)
            var age = 0
            context.services.vfx.particles.animate(marked.size * interval) { _ ->
                if (!player.isOnline || player.isDead || ++age % interval != 0) return@animate
                val index = age / interval - 1
                val target = marked.getOrNull(index)?.takeIf { it.isValid && !it.isDead && it.world == player.world } ?: return@animate
                val away = player.location.toVector().subtract(target.location.toVector()).setY(0)
                val side = if (away.lengthSquared() < 1.0E-4) player.location.direction.multiply(-1) else away.normalize()
                player.teleport(target.location.add(side.multiply(1.2)).setDirection(target.location.toVector().subtract(player.location.toVector())))
                player.fallDistance = 0f
                val last = index == marked.size - 1
                context.services.damage.deal(player, target, context.param(if (last) "final-damage" else "damage", if (last) 10.0 else 4.0), ignoreInvulnerability = true)
                target.world.spawnParticle(Particle.SWEEP_ATTACK, target.location.add(0.0, 1.0, 0.0), if (last) 6 else 2, 0.5, 0.3, 0.5, 0.0)
                target.world.spawnParticle(Particle.CHERRY_LEAVES, target.location.add(0.0, 1.0, 0.0), 25, 0.6, 0.6, 0.6, 0.0)
                player.world.playSound(target.location, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1f, if (last) 0.7f else 1.5f)
            }
        }
        return CastResult.Ok
    }

    private fun targets(context: CastContext) =
        Targeting.cone(context.player, context.param("range", 8.0), context.param("arc", 70.0))
            .sortedBy { it.location.distanceSquared(context.player.location) }
            .take(context.paramInt("targets", 5))
}
