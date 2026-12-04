package lineage.px.classes.d4c

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Sound
import org.bukkit.attribute.Attribute

// The other self takes over: Valentine appears where his copy stood, healed, and the copy is used up.
class ParallelSwap(private val owner: D4cClass) : Ability("parallel_swap", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val copy = owner.copies.latest(player) ?: return CastResult.Fail("classes.d4c.no-copy")
        if (copy.world != player.world) return CastResult.Fail("classes.d4c.no-copy")
        player.teleport(copy.location.setDirection(player.location.direction))
        owner.copies.remove(player, copy)
        val max = player.getAttribute(Attribute.MAX_HEALTH)?.value ?: 20.0
        player.heal(max * context.param("heal", 0.3))
        player.world.playSound(player.location, Sound.ENTITY_ILLUSIONER_MIRROR_MOVE, 1f, 0.8f)
        context.services.messages.actionBar(player, "classes.d4c.shout.swap")
        return CastResult.Ok
    }
}
