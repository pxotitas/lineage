package lineage.px.classes.apiarist

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// Calls a few bees that fight at her side for a while.
class Swarm(private val owner: ApiaristClass) : Ability("swarm", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = (owner.beeSeconds(player) * 20).toInt()
        repeat(context.paramInt("bees", 3)) {
            Bees.spawn(player, player.location.add(Math.random() - 0.5, 1.8, Math.random() - 0.5), ticks, owner.sting(player))
        }
        player.world.spawnParticle(Particle.WAX_ON, player.location.add(0.0, 1.5, 0.0), 15, 0.6, 0.4, 0.6, 0.0)
        player.world.playSound(player.location, Sound.BLOCK_BEEHIVE_EXIT, 1.2f, 1f)
        return CastResult.Ok
    }
}
