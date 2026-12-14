package lineage.px.classes.sculk_warden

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

// A sonic pulse: every enemy around is Heard and outlined for a few seconds. She gets a short burst of speed.
class Echolocate(private val owner: SculkWardenClass) : Ability("echolocate", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 20.0)
        val ticks = context.ticks("seconds", 6.0)
        Friends.foes(player, player.location, radius).forEach {
            owner.hear(player, it, ticks)
            it.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, ticks, 0))
        }
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, context.ticks("speed", 4.0), 0, true, false, true))
        val origin = player.location.add(0.0, 0.2, 0.0)
        context.services.vfx.particles.animate(10) { progress ->
            context.services.vfx.particles.dust(Shapes.ring(origin, radius * progress, 48), Color.fromRGB(30, 110, 130), 1.2f)
        }
        player.world.playSound(player.location, Sound.ENTITY_WARDEN_LISTENING_ANGRY, 1f, 1.2f)
        return CastResult.Ok
    }
}
