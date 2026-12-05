package lineage.px.classes.necromancer

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.util.Vector

// A bone spear that pierces everyone in a line: damage and a slow. Ossuary: it bursts into three shards where it stops.
class BoneSpear(private val owner: NecromancerClass) : Ability("bone_spear", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val windup = context.ticks("windup", 0.3)
        context.services.vfx.particles.animate(windup) { _ ->
            player.world.spawnParticle(Particle.BLOCK, player.eyeLocation.add(player.location.direction.multiply(0.7)), 4, 0.15, 0.15, 0.15, Material.BONE_BLOCK.createBlockData())
        }
        player.world.playSound(player.location, Sound.ENTITY_SKELETON_AMBIENT, 1f, 0.7f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            val hit = Hitscan.line(player, context.param("range", 20.0), context.param("width", 0.4))
            val foes = Friends.foes(player, player.location, context.param("range", 20.0) + 2).toSet()
            Hitscan.draw(context.services.vfx.particles, player, hit.end, Color.fromRGB(235, 230, 210), 1.1f, 0.3)
            hit.targets.filter { it in foes }.forEach {
                context.services.damage.deal(player, it, context.param("damage", 6.0))
                context.services.status.apply(it, StatusType.SLOW, context.ticks("slow", 1.5), player, 0.3)
            }
            player.world.playSound(player.location, Sound.ENTITY_SKELETON_SHOOT, 1f, 0.6f)
            if (owner.has(player, "ossuary")) shards(context, hit.end)
        }, windup.toLong())
        return CastResult.Ok
    }

    private fun shards(context: CastContext, at: org.bukkit.Location) {
        val player = context.player
        val back = player.location.direction.setY(0).normalize().multiply(-1)
        val from = at.clone().add(back.clone().multiply(0.5))
        for (angle in listOf(-50.0, 0.0, 50.0)) {
            val direction = back.clone().rotateAroundY(Math.toRadians(angle)).add(Vector(0.0, 0.05, 0.0)).normalize().multiply(0.8)
            context.services.shots.fire(player, from, direction, Material.BONE, 10, 0.4, 0.5f) { target ->
                if (target in Friends.foes(player, target.location, 0.5)) context.services.damage.deal(player, target, context.param("shard-damage", 3.0))
            }
        }
        at.world.playSound(at, Sound.BLOCK_BONE_BLOCK_BREAK, 1f, 0.8f)
    }
}
