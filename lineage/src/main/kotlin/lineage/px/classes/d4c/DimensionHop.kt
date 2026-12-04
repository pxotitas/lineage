package lineage.px.classes.d4c

import lineage.px.classes.common.Blink
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Particle
import org.bukkit.Sound

// "Dojyaaan~" Valentine slips into the next dimension over and steps out a little further on, shaking off what held him.
class DimensionHop : Ability("dimension_hop", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val spot = Blink.ahead(player, context.param("range", 7.0)) ?: return CastResult.Fail("classes.d4c.no-room")
        listOf(StatusType.ROOT, StatusType.SLOW, StatusType.GRAB, StatusType.HEAVY).forEach { context.services.status.clear(player, it) }
        player.world.spawnParticle(Particle.CLOUD, player.location.add(0.0, 1.0, 0.0), 20, 0.3, 0.6, 0.3, 0.02)
        player.teleport(spot)
        player.noDamageTicks = context.ticks("grace", 0.5)
        player.world.playSound(spot, Sound.ENTITY_ILLUSIONER_MIRROR_MOVE, 1f, 1.2f)
        context.services.messages.actionBar(player, "classes.d4c.shout.dojyaaan")
        return CastResult.Ok
    }
}
