package lineage.px.classes.echoes

import lineage.px.classes.common.Traps
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// Act 2 writes a sound word on the ground; whoever steps on it feels it. Reliable Koichi: allies who step on it are healed instead.
abstract class SoundTrap(id: String, slot: AbilitySlot, private val word: String) : Ability(id, slot) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.stands.show(player, EchoesClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        val at = Zones.aimed(context, context.param("range", 10.0)).add(0.0, 0.2, 0.0)
        val heal = if (context.has("reliable_koichi")) { ally: LivingEntity ->
            ally.heal(context.param("ally-heal", 4.0))
            ally.world.spawnParticle(Particle.HEART, ally.location.add(0.0, 2.0, 0.0), 3, 0.3, 0.2, 0.3, 0.0)
        } else null
        var age = 0
        Traps.place(context, at, context.param("radius", 1.5), context.ticks("lifetime", 20.0),
            { if (age++ % 5 == 0) it.world.spawnParticle(Particle.NOTE, it, 1, 0.4, 0.0, 0.4, 0.4) }, heal) { targets, where ->
            where.world.playSound(where, Sound.BLOCK_NOTE_BLOCK_PLING, 1.5f, 1f)
            targets.forEach { trigger(context, it, where) }
        }
        context.services.messages.actionBar(player, "classes.echoes.shout.$word")
        return CastResult.Ok
    }

    abstract fun trigger(context: CastContext, target: LivingEntity, at: Location)
}
