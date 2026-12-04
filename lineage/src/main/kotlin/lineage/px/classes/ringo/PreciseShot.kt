package lineage.px.classes.ringo

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// Ringo takes half a second to aim, then fires for the head. Strafing ruins it.
class PreciseShot(private val owner: RingoClass) : Ability("precise_shot", AbilitySlot.PRIMARY_2) {
    override fun check(context: CastContext): CastResult =
        if (owner.ammo(context.player) <= 0) CastResult.Fail("classes.ringo.reloading") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val windup = context.paramInt("windup-ticks", 10).coerceAtLeast(1)
        player.world.playSound(player.location, Sound.BLOCK_TRIPWIRE_CLICK_ON, 1f, 1.5f)
        var age = 0
        context.services.vfx.particles.animate(windup) { _ ->
            if (!player.isOnline || player.isDead) return@animate
            player.world.spawnParticle(Particle.END_ROD, player.eyeLocation.add(player.eyeLocation.direction.multiply(1.2)), 1, 0.0, 0.0, 0.0, 0.0)
            if (++age == windup) Revolver.fire(owner, context, context.param("damage", 9.0), context.param("range", 40.0))
        }
        return CastResult.Ok
    }
}
