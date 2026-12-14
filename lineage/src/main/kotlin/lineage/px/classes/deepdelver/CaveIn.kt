package lineage.px.classes.deepdelver

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.block.BlockFace
import org.bukkit.block.data.type.PointedDripstone
import org.bukkit.util.Transformation
import org.joml.Quaternionf
import org.joml.Vector3f
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

// Stalactites rain on the aimed spot after a short warning: heavy damage, slow and a Crack.
class CaveIn(private val owner: DeepdelverClass) : Ability("cave_in", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Props.ground(Zones.aimed(context, context.param("range", 14.0)).add(0.0, 0.5, 0.0)) ?: return CastResult.Fail("cast.no-target")
        val radius = context.param("radius", 3.0)
        context.services.vfx.particles.animate(context.paramInt("windup-ticks", 12)) { _ ->
            center.world.spawnParticle(Particle.BLOCK, center.clone().add(0.0, 3.0, 0.0), 6, radius / 2, 0.3, radius / 2, Material.DEEPSLATE.createBlockData())
        }
        center.world.playSound(center, Sound.BLOCK_POINTED_DRIPSTONE_LAND, 1f, 0.6f)
        context.services.vfx.telegraph.circle(center, radius, context.paramInt("windup-ticks", 12), Color.fromRGB(120, 120, 130)) {
            if (player.isOnline) drop(context, center, radius)
        }
        return CastResult.Ok
    }

    private fun drop(context: CastContext, center: Location, radius: Double) {
        val player = context.player
        val plugin = context.services.plugin
        val data = Material.POINTED_DRIPSTONE.createBlockData() as PointedDripstone
        data.verticalDirection = BlockFace.DOWN
        repeat(7) {
            val angle = Random.nextDouble(0.0, Math.PI * 2)
            val distance = Random.nextDouble() * radius
            val at = center.clone().add(cos(angle) * distance, 4.0, sin(angle) * distance)
            val spike = Props.block(plugin, at, data, 14, 0.6f, 1.2f)
            plugin.server.scheduler.runTaskLater(plugin, Runnable {
                if (!spike.isValid) return@Runnable
                spike.interpolationDelay = 0
                spike.interpolationDuration = 4
                spike.transformation = Transformation(Vector3f(-0.3f, -4f, -0.3f), Quaternionf(), Vector3f(0.6f, 1.2f, 0.6f), Quaternionf())
            }, 1L)
        }
        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            if (!player.isOnline) return@Runnable
            Friends.foes(player, center, radius).forEach {
                context.services.damage.deal(player, it, context.param("damage", 9.0), ignoreInvulnerability = true)
                context.services.status.apply(it, StatusType.SLOW, context.ticks("slow", 2.0), player, 0.4)
                owner.crack(player, it, context.paramInt("cracks", 1))
            }
            center.world.spawnParticle(Particle.BLOCK, center.clone().add(0.0, 0.3, 0.0), 40, radius / 2, 0.2, radius / 2, Material.DEEPSLATE.createBlockData())
            center.world.playSound(center, Sound.BLOCK_DEEPSLATE_BREAK, 1.2f, 0.5f)
        }, 5L)
    }
}
