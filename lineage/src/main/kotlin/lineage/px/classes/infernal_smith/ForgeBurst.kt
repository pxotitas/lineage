package lineage.px.classes.infernal_smith

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound

// Bursts into flame around her: damage, fire and a toss upward. Living Ember leaves the ground smouldering.
class ForgeBurst(private val owner: InfernalSmithClass) : Ability("forge_burst", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 4.0)
        val windup = context.paramInt("windup-ticks", 8)
        context.services.vfx.particles.animate(windup) { _ ->
            player.world.spawnParticle(Particle.SMALL_FLAME, player.location.add(0.0, 0.3, 0.0), 10, radius / 3, 0.1, radius / 3, 0.04)
        }
        player.world.playSound(player.location, Sound.BLOCK_BLASTFURNACE_FIRE_CRACKLE, 1.2f, 0.9f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            val center = player.location
            Friends.foes(player, center, radius).forEach {
                context.services.damage.deal(player, it, context.param("damage", 5.0))
                it.fireTicks = maxOf(it.fireTicks, context.ticks("burn", 3.0))
                it.velocity = it.velocity.setY(context.param("lift", 0.6))
            }
            context.services.vfx.particles.animate(6) { progress ->
                Shapes.ring(center.clone().add(0.0, 0.4, 0.0), radius * progress, 28).forEach { it.world.spawnParticle(Particle.FLAME, it, 1, 0.0, 0.1, 0.0, 0.02) }
            }
            center.world.spawnParticle(Particle.EXPLOSION, center.clone().add(0.0, 1.0, 0.0), 1)
            center.world.playSound(center, Sound.ENTITY_GENERIC_EXPLODE, 0.7f, 1.3f)
            if (owner.has(player, "living_ember")) ember(context, center, radius)
        }, windup.toLong())
        owner.heat(player, owner.passive(player, "ability-heat", 20.0).toInt())
        return CastResult.Ok
    }

    private fun ember(context: CastContext, center: org.bukkit.Location, radius: Double) {
        val player = context.player
        Zones.run(context, { center }, radius, context.ticks("ember-seconds", 3.0), 10,
            draw = { at, r -> at.world.spawnParticle(Particle.LAVA, at, 2, r / 2, 0.05, r / 2, 0.0) }) { _, _ ->
            Friends.foes(player, center, radius).forEach {
                context.services.damage.deal(player, it, context.param("ember-damage", 1.0), ignoreInvulnerability = true)
                it.fireTicks = maxOf(it.fireTicks, 40)
            }
        }
    }
}
