package lineage.px.classes.catch_the_rainbow

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Sound

// Blackmore runs up frozen drops like stairs: a few hops through the air, one after another.
class RainStairs(private val owner: CatchTheRainbowClass) : Ability("rain_stairs", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val steps = context.paramInt("steps", 3)
        val height = context.param("height", 0.9)
        val push = context.param("push", 1.2)
        var step = 0
        context.services.vfx.particles.animate(steps * 8) { _ ->
            if (!player.isOnline || step++ % 8 != 0) return@animate
            val forward = player.location.direction.setY(0).normalize().multiply(push * 0.6)
            player.velocity = forward.setY(height)
            player.fallDistance = 0f
            owner.drops(Shapes.ring(player.location.clone().add(0.0, -0.1, 0.0), 0.6, 12))
            player.world.playSound(player.location, Sound.BLOCK_GLASS_STEP, 1f, 1.6f)
        }
        return CastResult.Ok
    }
}
