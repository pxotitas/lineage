package lineage.px.classes.echoes

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound

// A wave of noise in front of Koichi that shoves everything back.
class Echo : Ability("echo", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 6.0)
        context.services.vfx.particles.draw(Shapes.cone(player.eyeLocation, player.eyeLocation.direction, range, 60.0, 30), Particle.NOTE, spread = 0.3)
        Targeting.cone(player, range, 60.0).forEach {
            context.services.damage.deal(player, it, context.param("damage", 3.0), DamageKind.MAGIC)
            it.velocity = it.velocity.add(it.location.toVector().subtract(player.location.toVector()).setY(0).normalize()
                .multiply(context.param("knockback", 1.0)).setY(0.3))
        }
        player.world.playSound(player.location, Sound.BLOCK_NOTE_BLOCK_BASS, 1.5f, 0.6f)
        return CastResult.Ok
    }
}
