package lineage.px.classes.d4c

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Sound

// Valentine brings another himself from a parallel world. It stands where he is while he keeps moving; he can swap back later.
class OtherSelf(private val owner: D4cClass) : Ability("other_self", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val max = context.paramInt("max-copies", 1)
        while (owner.copies.of(player).size >= max) owner.copies.of(player).firstOrNull()?.let { owner.copies.remove(player, it) } ?: break
        val copy = owner.copies.spawn(player, player.location)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable { owner.copies.remove(player, copy) }, context.ticks("lifetime", 30.0).toLong())
        player.world.playSound(player.location, Sound.ENTITY_ILLUSIONER_PREPARE_MIRROR, 1f, 1f)
        return CastResult.Ok
    }
}
