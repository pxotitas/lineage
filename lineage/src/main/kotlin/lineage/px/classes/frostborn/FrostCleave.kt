package lineage.px.classes.frostborn

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound

// A wide axe swing that leaves a trail of frost. Every enemy it catches gets Chill.
class FrostCleave(private val owner: FrostbornClass) : Ability("frost_cleave", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 3.5)
        val degrees = context.param("degrees", 100.0)
        val origin = player.location.add(0.0, 1.0, 0.0)
        context.services.vfx.particles.dust(Shapes.arc(origin, player.location.direction.setY(0).normalize(), range, degrees, 24), Color.fromRGB(170, 220, 255), 1.1f)
        Targeting.cone(player, range, degrees).forEach {
            context.services.damage.deal(player, it, context.param("damage", 5.0))
            owner.chill(player, it, context.paramInt("chill", 1))
        }
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1f, 0.7f)
        player.world.playSound(player.location, Sound.BLOCK_POWDER_SNOW_BREAK, 1f, 0.8f)
        return CastResult.Ok
    }
}
