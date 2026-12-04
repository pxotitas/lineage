package lineage.px.classes.d4c

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Monster
import org.bukkit.entity.Player

// "Dirty Deeds Done Dirt Cheap!" A crowd of Valentines from other worlds rush the nearest enemies.
// Two of the same thing meeting tears both apart: each copy bursts when it reaches its target.
// Copies only chase players who aren't allies and hostile monsters, never animals or villagers.
class ParallelArmy(private val owner: D4cClass) : Ability("parallel_army", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 16.0)
        val targets = Targeting.radius(player.location, range, player)
            .filter { (it is Player && !Allies.allied(player, it)) || it is Monster }
        if (targets.isEmpty()) return CastResult.Fail("cast.no-target")
        context.services.stands.show(player, D4cClass.STAND, 40, StandFollower.Anchor.SHOULDER, "summon")
        val count = context.paramInt("count", 4)
        repeat(count) { i ->
            val target = targets[i % targets.size]
            val angle = Math.PI * 2 * i / count
            val copy = owner.copies.spawn(player, player.location.add(Math.cos(angle) * 1.5, 0.0, Math.sin(angle) * 1.5))
            rush(context, copy, target)
        }
        player.world.playSound(player.location, Sound.ENTITY_EVOKER_PREPARE_SUMMON, 1f, 1f)
        context.services.messages.actionBar(player, "classes.d4c.shout.army")
        return CastResult.Ok
    }

    private fun rush(context: CastContext, copy: org.bukkit.entity.Mannequin, target: LivingEntity) {
        val player = context.player
        var done = false
        context.services.vfx.particles.animate(context.ticks("lifetime", 6.0)) { progress ->
            if (done) return@animate
            if (!copy.isValid || !target.isValid || target.isDead || copy.world != target.world) {
                done = true
                owner.copies.remove(player, copy)
                return@animate
            }
            val delta = target.location.toVector().subtract(copy.location.toVector())
            if (delta.lengthSquared() < 2.0) {
                done = true
                context.services.damage.deal(player, target, context.param("damage", 6.0), ignoreInvulnerability = true)
                copy.world.spawnParticle(Particle.CLOUD, copy.location.add(0.0, 1.0, 0.0), 25, 0.3, 0.6, 0.3, 0.05)
                owner.copies.remove(player, copy)
                return@animate
            }
            copy.velocity = delta.setY(0).normalize().multiply(context.param("speed", 0.45)).setY(copy.velocity.y)
            copy.setRotation(Math.toDegrees(Math.atan2(-delta.x, delta.z)).toFloat(), 0f)
            if (progress >= 1.0) owner.copies.remove(player, copy)
        }
    }
}
