package lineage.px.classes.deepdelver

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A pulse through the ground: everyone standing on it glows for a few seconds, walls or not. Anyone in the air is missed.
// Deep Echo also cracks them and makes them take more damage from her while they glow.
class SeismicSense(private val owner: DeepdelverClass) : Ability("seismic_sense", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 24.0)
        val glow = context.ticks("seconds", 5.0)
        val echo = owner.has(player, "deep_echo")
        Friends.foes(player, player.location, radius).filter { it.isOnGround }.forEach {
            it.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, glow, 0))
            if (echo) {
                owner.crack(player, it, 1)
                owner.echo(player, it, glow)
            }
        }
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, context.ticks("speed", 4.0), 0, true, false, true))
        val origin = player.location.add(0.0, 0.2, 0.0)
        context.services.vfx.particles.animate(10) { progress ->
            context.services.vfx.particles.dust(Shapes.ring(origin, radius * progress, 48), Color.fromRGB(110, 110, 125), 1.2f)
        }
        player.world.playSound(player.location, Sound.BLOCK_SCULK_SENSOR_CLICKING, 1.2f, 0.6f)
        return CastResult.Ok
    }
}
