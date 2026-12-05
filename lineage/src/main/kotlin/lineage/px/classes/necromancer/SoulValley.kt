package lineage.px.classes.necromancer

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound

// Blue soul fire covers the aimed spot: damage every second and no healing inside.
// Anyone who dies in it rises as her wither skeleton for a while.
class SoulValley(private val owner: NecromancerClass) : Ability("soul_valley", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Props.ground(Zones.aimed(context, context.param("range", 20.0)).add(0.0, 0.5, 0.0)) ?: return CastResult.Fail("cast.no-target")
        val radius = context.param("radius", 7.0)
        val windup = context.ticks("windup", 1.0)
        val ticks = context.ticks("duration", 8.0)
        context.services.messages.actionBar(player, "classes.necromancer.shout.soul_valley")
        center.world.playSound(center, Sound.PARTICLE_SOUL_ESCAPE, 1.5f, 0.6f)
        context.services.vfx.particles.animate(windup) { progress ->
            center.world.spawnParticle(Particle.SOUL_FIRE_FLAME, center.clone().add(0.0, progress * 1.5, 0.0), 10, radius / 2, 0.1, radius / 2, 0.01)
        }
        context.services.vfx.telegraph.circle(center, radius, windup, Color.fromRGB(80, 200, 230)) {
            if (!player.isOnline) return@circle
            owner.valleys[player.uniqueId] = NecromancerClass.Valley(player, center, radius, Bukkit.getCurrentTick() + ticks)
            center.world.playSound(center, Sound.ENTITY_WITHER_AMBIENT, 0.8f, 0.6f)
            Zones.run(context, { center }, radius, ticks, context.ticks("interval", 1.0).coerceAtLeast(1),
                draw = { at, r ->
                    context.services.vfx.particles.dust(Shapes.ring(at.clone().add(0.0, 0.1, 0.0), r, 40), Color.fromRGB(80, 200, 230), 1.2f)
                    at.world.spawnParticle(Particle.SOUL_FIRE_FLAME, at.clone().add(0.0, 0.2, 0.0), 10, r / 2, 0.05, r / 2, 0.01)
                }) { _, at ->
                Friends.foes(player, at, radius).forEach {
                    context.services.status.apply(it, StatusType.ANTI_HEAL, context.ticks("interval", 1.0) + 10, player)
                    context.services.damage.deal(player, it, context.param("damage", 3.0), ignoreInvulnerability = true)
                }
            }
        }
        return CastResult.Ok
    }
}
