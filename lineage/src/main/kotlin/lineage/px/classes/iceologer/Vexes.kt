package lineage.px.classes.iceologer

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import org.bukkit.Particle
import org.bukkit.Sound

// Calls vexes that chase whoever she is looking at. Vex Queen calls four and heals her on their hits.
class Vexes(private val owner: IceologerClass) : Ability("vexes", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 24.0))
        val count = context.paramInt("count", 2) + if (context.has("vex_queen")) 2 else 0
        repeat(count) {
            Conclave.vex(player, player.location.add(Math.random() - 0.5, 1.6, Math.random() - 0.5), context.ticks("duration", 10.0), owner.vexDamage(player), target)
        }
        player.world.spawnParticle(Particle.ENCHANT, player.location.add(0.0, 1.5, 0.0), 30, 0.5, 0.6, 0.5, 0.5)
        player.world.playSound(player.location, Sound.ENTITY_EVOKER_PREPARE_SUMMON, 1f, 1f)
        return CastResult.Ok
    }
}
