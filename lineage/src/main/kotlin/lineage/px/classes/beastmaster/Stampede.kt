package lineage.px.classes.beastmaster

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import lineage.px.core.lineage.Summons
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Sound
import org.bukkit.entity.AbstractHorse
import org.bukkit.entity.Camel
import org.bukkit.entity.Horse
import org.bukkit.entity.Mob
import java.util.UUID

// The lane is drawn on the ground first, then a herd of horses and camels runs down it, trampling and throwing up everyone in the way.
class Stampede : Ability("stampede", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val origin = player.location.apply { pitch = 0f }
        val direction = origin.direction.setY(0).normalize()
        val side = direction.clone().rotateAroundY(Math.PI / 2)
        val length = context.param("length", 20.0)
        val width = context.param("width", 3.0)
        val windup = context.ticks("windup", 1.0).coerceAtLeast(1)
        context.services.messages.actionBar(player, "classes.beastmaster.shout.stampede")
        player.world.playSound(player.location, Sound.ENTITY_HORSE_GALLOP, 1.5f, 0.6f)
        var age = 0
        context.services.vfx.particles.animate(windup) { _ ->
            if (age++ % 2 == 0) listOf(-0.5, 0.5).forEach { offset ->
                val from = origin.clone().add(side.clone().multiply(width * offset)).add(0.0, 0.1, 0.0)
                context.services.vfx.particles.dust(Shapes.line(from, from.clone().add(direction.clone().multiply(length)), 0.7), Color.fromRGB(200, 150, 90), 0.8f)
            }
            if (age == windup) run(context, origin, direction, side, length, width)
        }
        return CastResult.Ok
    }

    private fun run(context: CastContext, origin: Location, direction: org.bukkit.util.Vector, side: org.bukkit.util.Vector, length: Double, width: Double) {
        val player = context.player
        val lanes = listOf(-width / 3, 0.0, width / 3)
        val herd: List<Mob> = lanes.mapIndexed { i, offset ->
            val at = origin.clone().add(side.clone().multiply(offset))
            val type: Class<out AbstractHorse> = if (i == 1) Camel::class.java else Horse::class.java
            at.world.spawn(at, type) {
                it.isPersistent = false
                it.isInvulnerable = true
                it.setAI(false)
                it.isSilent = true
                Summons.mark(it)
            }
        }
        val hit = HashSet<UUID>()
        val ticks = context.paramInt("run-ticks", 20).coerceAtLeast(1)
        context.services.vfx.particles.animate(ticks) { progress ->
            val front = origin.clone().add(direction.clone().multiply(length * progress))
            herd.forEachIndexed { i, mob -> mob.teleport(front.clone().add(side.clone().multiply(lanes[i])).setDirection(direction)) }
            Targeting.radius(front, width / 2 + 0.8, player).filter { it !in herd && !Allies.allied(player, it) && hit.add(it.uniqueId) }.forEach {
                context.services.damage.deal(player, it, context.param("damage", 8.0), ignoreInvulnerability = true)
                it.velocity = direction.clone().multiply(0.6).setY(context.param("launch", 0.9))
            }
            front.world.spawnParticle(org.bukkit.Particle.DUST_PLUME, front, 6, width / 2, 0.1, 0.5, 0.02)
            if (progress >= 1.0) herd.forEach { it.remove() }
        }
        player.world.playSound(origin, Sound.ENTITY_HORSE_ANGRY, 1.5f, 0.8f)
    }
}
