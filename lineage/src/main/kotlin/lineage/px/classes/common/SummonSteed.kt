package lineage.px.classes.common

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.mount.MountService
import lineage.px.core.mount.MountSpec
import lineage.px.core.mount.MountStats
import org.bukkit.Sound

// Calls the class's horse (or sends it away). Numbers: speed, jump, health, respawn (seconds after it dies).
class SummonSteed(id: String, private val spec: MountSpec, slot: AbilitySlot = AbilitySlot.UTILITY) : Ability(id, slot) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val stats = MountStats(context.param("speed", 0.3), context.param("jump", 0.8), context.param("health", 30.0), context.param("respawn", 60.0))
        return when (val result = context.services.mounts.summon(player, spec, stats)) {
            MountService.Summon.Spawned -> {
                player.world.playSound(player.location, Sound.ENTITY_HORSE_AMBIENT, 1f, 1f)
                CastResult.Ok
            }
            MountService.Summon.Dismissed -> CastResult.Cooldown(20)
            is MountService.Summon.Locked -> {
                context.services.messages.actionBar(player, "mount.locked", "seconds" to ((result.ticks + 19) / 20).toString())
                CastResult.Silent
            }
        }
    }
}
