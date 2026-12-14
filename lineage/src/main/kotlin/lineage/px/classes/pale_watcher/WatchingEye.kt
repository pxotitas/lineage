package lineage.px.classes.pale_watcher

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.entity.Player

// Marks one target: it glows and takes extra damage from her. Hold Gaze roots it as it is marked.
class WatchingEye(private val owner: PaleWatcherClass) : Ability("watching_eye", AbilitySlot.PRIMARY_2) {
    override fun check(context: CastContext): CastResult = if (owner.inForm(context.player)) CastResult.Fail("cast.blocked") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 20.0), 0.8)
            ?.takeIf { player.hasLineOfSight(it) && !(it is Player && Allies.allied(player, it)) }
            ?: return CastResult.Fail("cast.no-target")
        owner.mark(player, target, context.ticks("seconds", 8.0))
        if (owner.has(player, "hold")) context.services.status.apply(target, StatusType.ROOT, context.ticks("hold-seconds", 1.5), player)
        return CastResult.Ok
    }
}
