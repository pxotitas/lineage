package lineage.px.classes.sculk_warden

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Sculk tendrils spread over the ground around her and drag every enemy in reach to her feet, weakened.
class SculkGrasp : Ability("sculk_grasp", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 6.0)
        val windup = context.paramInt("windup-ticks", 8)
        context.services.vfx.particles.animate(windup) { progress ->
            Shapes.ring(player.location.add(0.0, 0.1, 0.0), radius * progress, 36).forEach {
                it.world.spawnParticle(Particle.BLOCK, it, 2, 0.15, 0.02, 0.15, Material.SCULK.createBlockData())
            }
        }
        player.world.playSound(player.location, Sound.BLOCK_SCULK_SPREAD, 1.2f, 0.7f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            val center = player.location
            Friends.foes(player, center, radius).forEach {
                val pull = center.toVector().subtract(it.location.toVector()).setY(0)
                if (pull.lengthSquared() > 0.25) it.velocity = pull.normalize().multiply(context.param("pull", 1.0)).setY(0.25)
                context.services.damage.deal(player, it, context.param("damage", 3.0))
                it.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, context.ticks("weakness", 3.0), 0))
                it.world.spawnParticle(Particle.SCULK_SOUL, it.location.add(0.0, 0.5, 0.0), 8, 0.3, 0.3, 0.3, 0.03)
            }
            center.world.playSound(center, Sound.BLOCK_SCULK_CATALYST_BLOOM, 1.2f, 0.8f)
        }, windup.toLong())
        return CastResult.Ok
    }
}
