package lineage.px.classes.iceologer

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.CastContext
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// A giant block of ice over a target: it follows for a while, stops, then crashes down. Used by Ice Chunk and Avalanche.
object Chunks {
    fun drop(context: CastContext, target: LivingEntity) {
        val player = context.player
        val follow = context.ticks("follow", 1.0)
        val pause = context.paramInt("pause-ticks", 6)
        val fall = 5
        val size = context.param("size", 2.4).toFloat()
        val height = context.param("height", 5.0)
        val radius = context.param("radius", 2.0)
        var ground = target.location
        val ice = Props.block(context.services.plugin, target.location.add(-size / 2.0, height, -size / 2.0), Material.PACKED_ICE.createBlockData(), follow + pause + fall + 2, size, size)
        var age = 0
        target.world.playSound(target.location, Sound.BLOCK_GLASS_PLACE, 1.2f, 0.5f)
        context.services.vfx.particles.animate(follow + pause + fall) { _ ->
            if (!ice.isValid) return@animate
            age++
            if (age <= follow && target.isValid && !target.isDead) ground = Props.ground(target.location.add(0.0, 1.0, 0.0)) ?: target.location
            val drop = if (age <= follow + pause) 0.0 else height * (age - follow - pause) / fall
            ice.teleport(ground.clone().add(-size / 2.0, height - drop, -size / 2.0))
            if (age % 2 == 0) context.services.vfx.particles.dust(Shapes.ring(ground.clone().add(0.0, 0.1, 0.0), radius, 16), Color.fromRGB(150, 200, 255), 0.8f)
            if (age == follow + pause + fall) land(context, ground.clone(), radius)
        }
    }

    private fun land(context: CastContext, at: org.bukkit.Location, radius: Double) {
        val player = context.player
        if (!player.isOnline) return
        Friends.foes(player, at, radius).forEach {
            context.services.damage.deal(player, it, context.param("damage", 8.0))
            context.services.status.apply(it, StatusType.STUN, context.ticks("stun", 0.5), player)
        }
        at.world.spawnParticle(Particle.BLOCK, at.clone().add(0.0, 0.5, 0.0), 50, radius / 2, 0.4, radius / 2, 0.0, Material.PACKED_ICE.createBlockData())
        at.world.playSound(at, Sound.BLOCK_GLASS_BREAK, 1.6f, 0.5f)
        if (!context.has("glacier")) return
        val slick = context.param("glacier-radius", 3.0)
        Zones.run(context, { at }, slick, context.ticks("glacier-duration", 3.0), 10, draw = { c, r ->
            c.world.spawnParticle(Particle.SNOWFLAKE, c.clone().add(0.0, 0.2, 0.0), 8, r / 2, 0.05, r / 2, 0.0)
        }) { _, c ->
            Friends.foes(player, c, slick).forEach { context.services.status.apply(it, StatusType.SLOW, 15, player, 0.4) }
        }
    }
}
