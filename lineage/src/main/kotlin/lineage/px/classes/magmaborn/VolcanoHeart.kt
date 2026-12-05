package lineage.px.classes.magmaborn

import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// She grows huge and molten: bigger, more max health, a Pool under her every second and a fast Bounce.
class VolcanoHeart(private val owner: MagmabornClass) : Ability("volcano_heart", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 10.0)
        val interval = context.ticks("interval", 1.0).coerceAtLeast(1)
        owner.grow(player, ticks)
        context.services.cooldowns.start(player.uniqueId, "bounce", 0)
        context.services.messages.actionBar(player, "classes.magmaborn.shout.volcano_heart")
        player.world.playSound(player.location, Sound.ENTITY_MAGMA_CUBE_DEATH, 1.2f, 0.4f)
        player.world.playSound(player.location, Sound.BLOCK_LAVA_POP, 1.2f, 0.6f)
        player.world.spawnParticle(Particle.LAVA, player.location.add(0.0, 1.0, 0.0), 30, 0.8, 1.0, 0.8, 0.0)
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline || player.isDead) return@animate
            if (age % 3 == 0) player.world.spawnParticle(Particle.FLAME, player.location.add(0.0, 1.2, 0.0), 3, 0.5, 0.8, 0.5, 0.01)
            if (age++ % interval == 0) {
                Props.ground(player.location.add(0.0, 0.5, 0.0))?.let { owner.pool(player, it, context.param("pool-radius", 2.0), context.ticks("pool-seconds", 3.0)) }
            }
        }
        return CastResult.Ok
    }
}
