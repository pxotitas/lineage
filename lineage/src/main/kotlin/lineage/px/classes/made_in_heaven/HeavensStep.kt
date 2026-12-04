package lineage.px.classes.made_in_heaven

import lineage.px.classes.common.Blink
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// A chain of short blinks along where Pucci looks. Stairway to Heaven (keystone): each step gives absorption.
class HeavensStep : Ability("heavens_step", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val steps = context.paramInt("steps", 3).coerceAtLeast(1)
        val interval = context.paramInt("interval-ticks", 4).coerceAtLeast(1)
        val absorption = context.param("absorption", 0.0)
        var age = 0
        context.services.vfx.particles.animate(steps * interval) { _ ->
            if (age++ % interval != 0 || !player.isOnline || player.isDead) return@animate
            val from = player.location
            val to = Blink.ahead(player, context.param("distance", 5.0)) ?: return@animate
            to.yaw = from.yaw
            to.pitch = from.pitch
            player.world.spawnParticle(Particle.END_ROD, from.add(0.0, 1.0, 0.0), 10, 0.2, 0.5, 0.2, 0.02)
            player.teleport(to)
            player.fallDistance = 0f
            if (absorption > 0) player.absorptionAmount = (player.absorptionAmount + absorption / steps).coerceAtMost(absorption)
            player.world.playSound(to, Sound.ENTITY_ENDERMAN_TELEPORT, 0.5f, 1.8f)
        }
        return CastResult.Ok
    }
}
