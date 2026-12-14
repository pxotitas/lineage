package lineage.px.classes.deepdelver

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound

// A heavy pick swing in front of her: damage and two Cracks.
class PickStrike(private val owner: DeepdelverClass) : Ability("pick_strike", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val windup = context.paramInt("windup-ticks", 5)
        context.services.vfx.particles.animate(windup) { _ ->
            player.world.spawnParticle(Particle.BLOCK, player.eyeLocation.add(player.location.direction.multiply(0.8)), 3, 0.15, 0.15, 0.15, Material.STONE.createBlockData())
        }
        player.world.playSound(player.location, Sound.BLOCK_DEEPSLATE_BREAK, 0.8f, 1.2f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            val range = context.param("range", 3.0)
            val degrees = context.param("degrees", 60.0)
            context.services.vfx.particles.dust(Shapes.arc(player.location.add(0.0, 1.0, 0.0), player.location.direction.setY(0).normalize(), range, degrees, 16), Color.fromRGB(150, 150, 160), 1.2f)
            Targeting.cone(player, range, degrees).forEach {
                context.services.damage.deal(player, it, context.param("damage", 6.0))
                owner.crack(player, it, context.paramInt("cracks", 2))
            }
            player.world.playSound(player.location, Sound.BLOCK_ANVIL_LAND, 0.5f, 1.6f)
        }, windup.toLong())
        return CastResult.Ok
    }
}
