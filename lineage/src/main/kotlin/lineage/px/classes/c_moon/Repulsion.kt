package lineage.px.classes.c_moon

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound

// Gravity flips outward for an instant: everyone near Pucci is thrown away from him.
class Repulsion : Ability("repulsion", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 5.0)
        val push = context.param("push", 1.6)
        context.services.stands.show(player, CMoonClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        Targeting.radius(player.location, radius, player).forEach { target ->
            val away = target.location.toVector().subtract(player.location.toVector()).setY(0)
            val direction = if (away.lengthSquared() < 1.0E-4) player.location.direction.setY(0) else away
            target.velocity = direction.normalize().multiply(push).setY(0.45)
            context.services.damage.deal(player, target, context.param("damage", 3.0))
        }
        for (ring in 1..3) context.services.vfx.particles.dust(Shapes.ring(player.location.add(0.0, 0.3, 0.0), radius * ring / 3, 24 * ring), Color.fromRGB(90, 180, 70), 1.3f)
        player.world.playSound(player.location, Sound.ENTITY_BREEZE_WIND_BURST, 1f, 0.7f)
        return CastResult.Ok
    }
}
