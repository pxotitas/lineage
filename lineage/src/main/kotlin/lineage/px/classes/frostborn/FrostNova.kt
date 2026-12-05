package lineage.px.classes.frostborn

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound

// A ring of frost bursts out of her: damage, slow and Chill on everyone around.
class FrostNova(private val owner: FrostbornClass) : Ability("frost_nova", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = player.location
        val radius = context.param("radius", 5.0)
        context.services.vfx.telegraph.circle(center, radius, context.paramInt("windup-ticks", 10), Color.fromRGB(120, 190, 255)) {
            if (!player.isOnline) return@circle
            Friends.foes(player, center, radius).forEach {
                context.services.damage.deal(player, it, context.param("damage", 5.0))
                context.services.status.apply(it, StatusType.SLOW, context.ticks("slow-duration", 2.0), player, context.param("slow", 0.35))
                owner.chill(player, it)
            }
            context.services.vfx.particles.animate(8) { progress ->
                Shapes.ring(center.clone().add(0.0, 0.3, 0.0), radius * progress, 40).forEach { center.world.spawnParticle(Particle.SNOWFLAKE, it, 1, 0.0, 0.0, 0.0, 0.0) }
            }
            center.world.playSound(center, Sound.BLOCK_GLASS_BREAK, 1.3f, 1.4f)
            center.world.playSound(center, Sound.ENTITY_PLAYER_HURT_FREEZE, 1f, 0.8f)
        }
        return CastResult.Ok
    }
}
