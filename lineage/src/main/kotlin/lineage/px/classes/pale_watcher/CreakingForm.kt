package lineage.px.classes.pale_watcher

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// For a few seconds she is a statue in the dark: invisible and hard to hurt, but she cannot act.
class CreakingForm(private val owner: PaleWatcherClass) : Ability("creaking_form", AbilitySlot.UTILITY) {
    override fun check(context: CastContext): CastResult = if (owner.inForm(context.player)) CastResult.Fail("cast.blocked") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.enterForm(player, context.ticks("seconds", 4.0))
        player.world.spawnParticle(Particle.CLOUD, player.location.add(0.0, 1.0, 0.0), 15, 0.3, 0.6, 0.3, 0.02)
        player.world.playSound(player.location, Sound.ENTITY_CREAKING_FREEZE, 1f, 0.8f)
        return CastResult.Ok
    }
}
