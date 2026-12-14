package lineage.px.classes.nomad

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound

// For a few seconds the road never ends: full Miles that are not spent, Speed II, and arrows that pierce.
class Horizon(private val owner: NomadClass) : Ability("horizon", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.startHorizon(player, context.ticks("duration", 10.0))
        player.world.spawnParticle(Particle.FALLING_DUST, player.location.add(0.0, 1.0, 0.0), 60, 1.0, 1.0, 1.0, 0.0, Material.RED_SAND.createBlockData())
        player.world.playSound(player.location, Sound.ENTITY_BREEZE_CHARGE, 1.5f, 0.7f)
        context.services.messages.actionBar(player, "classes.nomad.shout.horizon")
        return CastResult.Ok
    }
}
