package lineage.px.classes.deepdelver

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound

// Slams the ground around her. Each Crack on a target adds damage; three make the stun much longer.
// Fault Line also splits the ground in a line ahead of her.
class Tremor(private val owner: DeepdelverClass) : Ability("tremor", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 4.0)
        val windup = context.paramInt("windup-ticks", 8)
        context.services.vfx.particles.animate(windup) { _ ->
            player.world.spawnParticle(Particle.BLOCK, player.location.add(0.0, 0.2, 0.0), 8, radius / 3, 0.05, radius / 3, Material.DEEPSLATE.createBlockData())
        }
        player.world.playSound(player.location, Sound.ENTITY_RAVAGER_STEP, 1f, 0.5f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            val center = player.location
            owner.quake(player, center, radius, 1.0)
            if (owner.has(player, "fault_line")) owner.fault(player, center, center.direction.setY(0).normalize())
        }, windup.toLong())
        return CastResult.Ok
    }
}
