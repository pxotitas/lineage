package lineage.px.classes.gold_experience_requiem

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound

// For a heartbeat GER stands ready: the next hit Giorno takes is undone and sent back, stronger.
class RequiemCounter(private val owner: GoldExperienceRequiemClass) : Ability("requiem_counter", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.guard(player, context.ticks("window", 1.0), context.param("reflect", 1.5))
        context.services.stands.show(player, GoldExperienceRequiemClass.STAND, context.ticks("window", 1.0) + 5, StandFollower.Anchor.FRONT)
        player.world.spawnParticle(Particle.END_ROD, player.location.add(0.0, 1.0, 0.0), 20, 0.4, 0.6, 0.4, 0.02)
        player.world.playSound(player.location, Sound.ITEM_SHIELD_BLOCK, 1f, 1.4f)
        return CastResult.Ok
    }
}
