package lineage.px.classes.nomad

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.function.Consumer

// A shimmering false oasis. Whoever stands in it is weakened and slowed.
class Mirage(private val owner: NomadClass) : Ability("mirage", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Zones.aimed(context, context.param("range", 18.0))
        val radius = context.param("radius", 5.0)
        val ticks = context.ticks("duration", 4.0)
        context.services.vfx.particles.animate(ticks) {
            context.services.vfx.particles.dust(Shapes.ring(center.clone().add(0.0, 0.2, 0.0), radius, 40), Color.fromRGB(240, 200, 110), 1.2f)
            center.world.spawnParticle(Particle.CAMPFIRE_COSY_SMOKE, center.clone().add(0.0, 0.3, 0.0), 2, radius / 2, 0.1, radius / 2, 0.01)
            center.world.spawnParticle(Particle.HAPPY_VILLAGER, center.clone().add(0.0, 0.5, 0.0), 1, 0.4, 0.2, 0.4, 0.0)
        }
        var elapsed = 0
        context.services.plugin.server.scheduler.runTaskTimer(context.services.plugin, Consumer { task ->
            if (elapsed >= ticks || !player.isOnline) {
                task.cancel()
                return@Consumer
            }
            elapsed += 10
            Friends.foes(player, center, radius).forEach {
                it.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 30, 0, true, false, true))
                context.services.status.apply(it, StatusType.SLOW, 15, player, context.param("slow", 0.4))
            }
        }, 0L, 10L)
        player.world.playSound(center, Sound.BLOCK_SAND_PLACE, 1f, 0.6f)
        return CastResult.Ok
    }
}
