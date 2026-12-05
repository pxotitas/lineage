package lineage.px.classes.jungle_shaman

import lineage.px.classes.common.Charges
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound

// Swings forward on a vine in a high arc and lands without fall damage. Canopy Queen gives it two charges.
class VineSwing(private val owner: JungleShamanClass) : Ability("vine_swing", AbilitySlot.UTILITY) {
    override fun cooldownTicks(context: CastContext): Int =
        Charges.cooldown(context.player, id, if (context.has("canopy_queen")) 2 else 1, super.cooldownTicks(context))

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val direction = player.location.direction.setY(0).normalize()
        val anchor = player.location.add(direction.clone().multiply(3.0)).add(0.0, 5.0, 0.0)
        context.services.vfx.particles.dust(Shapes.line(player.location.add(0.0, 1.5, 0.0), anchor, 0.3), Color.fromRGB(60, 120, 40), 0.8f)
        player.velocity = direction.multiply(context.param("power", 1.8)).setY(context.param("lift", 0.55))
        owner.fallGrace(player, context.ticks("fall-grace", 4.0))
        player.world.playSound(player.location, Sound.BLOCK_VINE_STEP, 1.2f, 0.8f)
        return CastResult.Ok
    }
}
