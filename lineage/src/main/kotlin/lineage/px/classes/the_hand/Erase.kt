package lineage.px.classes.the_hand

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound

// A short swipe of the right hand: whatever it crosses is scraped out of space.
class Erase(private val owner: TheHandClass) : Ability("erase", AbilitySlot.PRIMARY_1) {
    override fun check(context: CastContext): CastResult =
        if (owner.handFree(context.player)) CastResult.Ok else CastResult.Fail("classes.the_hand.hand-busy")

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 3.5)
        context.services.stands.show(player, TheHandClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        context.services.vfx.particles.draw(Shapes.arc(player.eyeLocation, player.eyeLocation.direction, range, 100.0, 16), Particle.REVERSE_PORTAL)
        Targeting.cone(player, range, 100.0).forEach { owner.erase(context, it, context.param("damage", 6.0)) }
        player.world.playSound(player.location, Sound.ENTITY_ENDERMAN_TELEPORT, 0.8f, 0.6f)
        return CastResult.Ok
    }
}
