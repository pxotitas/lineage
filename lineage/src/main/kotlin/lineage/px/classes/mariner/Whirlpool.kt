package lineage.px.classes.mariner

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.util.Vector

// A current spins around her and drags enemies to the middle, hurting them a little every second.
class Whirlpool : Ability("whirlpool", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 5.0)
        val pull = context.param("pull", 0.25)
        var age = 0
        player.world.playSound(player.location, Sound.BLOCK_BUBBLE_COLUMN_WHIRLPOOL_INSIDE, 1.2f, 0.8f)
        context.services.vfx.particles.animate(context.ticks("duration", 3.0)) { _ ->
            if (!player.isOnline || player.isDead) return@animate
            val center = player.location
            if (age % 2 == 0) {
                Shapes.ring(center.clone().add(0.0, 0.2, 0.0), radius * (0.4 + 0.6 * ((age / 2) % 5) / 4.0), 24).forEach {
                    it.world.spawnParticle(Particle.SPLASH, it, 1, 0.0, 0.0, 0.0, 0.0)
                }
                Friends.foes(player, center, radius).forEach {
                    val inward = center.toVector().subtract(it.location.toVector()).setY(0)
                    if (inward.lengthSquared() < 0.5) return@forEach
                    val swirl = Vector(-inward.z, 0.0, inward.x).normalize().multiply(pull * 0.6)
                    it.velocity = inward.normalize().multiply(pull).add(swirl).setY(it.velocity.y)
                }
            }
            if (age++ % 20 == 0) Friends.foes(player, center, radius).forEach { context.services.damage.deal(player, it, context.param("damage", 1.5), ignoreInvulnerability = true) }
        }
        return CastResult.Ok
    }
}
