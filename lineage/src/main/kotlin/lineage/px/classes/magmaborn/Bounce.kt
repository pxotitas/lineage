package lineage.px.classes.magmaborn

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound

// Squashes down and springs forward like a magma cube. Landing hurts and burns around her and leaves a Pool.
// No fall damage. Cubs: two small magma cubes jump out and fight for her. Recharges fast during Volcano Heart.
class Bounce(private val owner: MagmabornClass) : Ability("bounce", AbilitySlot.UTILITY) {
    override fun cooldownTicks(context: CastContext): Int =
        if (owner.erupting(context.player)) context.ticks("heart-cooldown", 2.0) else super.cooldownTicks(context)

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val windup = context.paramInt("windup-ticks", 4)
        player.world.playSound(player.location, Sound.ENTITY_MAGMA_CUBE_SQUISH, 1f, 1.2f)
        context.services.vfx.particles.animate(windup) { _ ->
            player.world.spawnParticle(Particle.SMALL_FLAME, player.location.add(0.0, 0.2, 0.0), 4, 0.3, 0.0, 0.3, 0.02)
        }
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            player.velocity = player.location.direction.setY(0).normalize().multiply(context.param("leap", 1.0)).setY(context.param("height", 1.0))
            player.world.playSound(player.location, Sound.ENTITY_MAGMA_CUBE_JUMP, 1.2f, 0.7f)
            var age = 0
            var landed = false
            context.services.vfx.particles.animate(60) { _ ->
                if (landed || !player.isOnline || player.isDead) return@animate
                player.fallDistance = 0f
                player.world.spawnParticle(Particle.FLAME, player.location, 1, 0.1, 0.1, 0.1, 0.0)
                if (age++ > 4 && (player.isOnGround || player.isInWater || age >= 59)) {
                    landed = true
                    land(context, player.location)
                }
            }
        }, windup.toLong())
        return CastResult.Ok
    }

    private fun land(context: CastContext, at: Location) {
        val player = context.player
        val radius = context.param("radius", 3.0)
        Friends.foes(player, at, radius).forEach {
            context.services.damage.deal(player, it, context.param("damage", 5.0))
            it.fireTicks = maxOf(it.fireTicks, context.ticks("burn", 3.0))
        }
        at.world.spawnParticle(Particle.LAVA, at, 10, radius / 3, 0.1, radius / 3, 0.0)
        at.world.playSound(at, Sound.ENTITY_MAGMA_CUBE_SQUISH, 1.2f, 0.5f)
        Props.ground(at.clone().add(0.0, 0.5, 0.0))?.let { owner.pool(player, it, radius, context.ticks("pool-seconds", 3.0)) }
        if (owner.has(player, "cubs")) owner.cubs(player, at)
    }
}
