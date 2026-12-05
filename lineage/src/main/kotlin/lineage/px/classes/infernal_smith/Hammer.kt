package lineage.px.classes.infernal_smith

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
import org.bukkit.entity.Player

// A heavy swing in front of her: damage, Dented (takes more damage from her) and shields knocked down for a moment.
class Hammer(private val owner: InfernalSmithClass) : Ability("hammer", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val windup = context.paramInt("windup-ticks", 6)
        context.services.vfx.particles.animate(windup) { _ ->
            player.world.spawnParticle(Particle.ELECTRIC_SPARK, player.eyeLocation.add(player.location.direction.multiply(0.8)), 3, 0.15, 0.15, 0.15, 0.02)
        }
        player.world.playSound(player.location, Sound.BLOCK_ANVIL_PLACE, 0.4f, 1.8f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            val range = context.param("range", 3.0)
            val degrees = context.param("degrees", 70.0)
            val origin = player.location.add(0.0, 1.0, 0.0)
            context.services.vfx.particles.dust(Shapes.arc(origin, player.location.direction.setY(0).normalize(), range, degrees, 18), Color.fromRGB(255, 140, 40), 1.2f)
            Targeting.cone(player, range, degrees).forEach {
                context.services.damage.deal(player, it, context.param("damage", 6.0))
                owner.dent(player, it, context.ticks("dent", 4.0))
                if (it is Player) {
                    it.setCooldown(Material.SHIELD, context.ticks("shield-break", 2.0))
                    if (it.isBlocking) it.clearActiveItem()
                }
                it.world.spawnParticle(Particle.CRIT, it.location.add(0.0, 1.0, 0.0), 10, 0.3, 0.4, 0.3, 0.2)
            }
            player.world.playSound(player.location, Sound.BLOCK_ANVIL_LAND, 0.8f, 1.2f)
        }, windup.toLong())
        owner.heat(player, owner.passive(player, "ability-heat", 20.0).toInt())
        return CastResult.Ok
    }
}
