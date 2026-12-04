package lineage.px.classes.hamon

import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.entity.Player

// Joseph's clackers: two spinning balls charged with the Ripple. A raised shield stops them.
class Clackers(owner: HamonClass) : HamonTechnique(owner, "clackers", AbilitySlot.PRIMARY_3) {
    override fun technique(context: CastContext): CastResult {
        val player = context.player
        listOf(0.06, -0.06).forEach { angle ->
            val direction = player.eyeLocation.direction.rotateAroundY(angle)
            val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.5)),
                direction.multiply(context.param("speed", 1.3)), Material.IRON_NUGGET, 25, 0.4, 0.5f) { target ->
                if (target is Player && target.isBlocking) return@fire
                owner.ripple(context, target, context.param("damage", 3.0))
            }
            shot.trail = { context.services.vfx.particles.dust(listOf(it), Color.fromRGB(255, 220, 60), 0.6f) }
        }
        player.world.playSound(player.location, Sound.BLOCK_WOODEN_BUTTON_CLICK_ON, 1f, 1.6f)
        return CastResult.Ok
    }
}
