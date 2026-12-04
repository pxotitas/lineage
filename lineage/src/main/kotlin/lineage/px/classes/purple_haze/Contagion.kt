package lineage.px.classes.purple_haze

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import org.bukkit.Particle
import org.bukkit.Sound

// Everyone already carrying the virus coughs it onto their neighbours.
class Contagion(private val owner: PurpleHazeClass) : Ability("contagion", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val carriers = Targeting.radius(player.location, context.param("range", 14.0), null).filter { owner.virus.charges(it) > 0 }
        if (carriers.isEmpty()) return CastResult.Fail("classes.purple_haze.no-carriers")
        carriers.forEach { carrier ->
            carrier.world.spawnParticle(Particle.BUBBLE_POP, carrier.location.add(0.0, 1.0, 0.0), 12, 0.4, 0.5, 0.4, 0.05)
            Targeting.radius(carrier.location, context.param("spread", 4.0), carrier).forEach { owner.infect(context, it, context.paramInt("charges", 1)) }
        }
        player.world.playSound(player.location, Sound.ENTITY_SLIME_SQUISH, 1f, 0.6f)
        return CastResult.Ok
    }
}
