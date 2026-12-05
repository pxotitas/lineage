package lineage.px.classes.druid

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Particle
import org.bukkit.Sound

// A burst of flowers: the druid and allies around heal and shake off slows. Rose with Thorns also cuts the enemies in it.
class Bloom : Ability("bloom", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 6.0)
        Friends.around(player, player.location, radius).forEach {
            it.heal(context.param("heal", 6.0))
            context.services.status.clear(it, StatusType.SLOW)
            it.world.spawnParticle(Particle.HAPPY_VILLAGER, it.location.add(0.0, 1.0, 0.0), 10, 0.4, 0.5, 0.4, 0.0)
        }
        if (context.has("rose_thorns")) Friends.foes(player, player.location, radius).forEach { context.services.damage.deal(player, it, context.param("thorns-damage", 3.0)) }
        player.world.spawnParticle(Particle.CHERRY_LEAVES, player.location.add(0.0, 1.0, 0.0), 40, radius / 2, 0.8, radius / 2, 0.0)
        player.world.playSound(player.location, Sound.BLOCK_AZALEA_LEAVES_PLACE, 1.2f, 1.2f)
        return CastResult.Ok
    }
}
