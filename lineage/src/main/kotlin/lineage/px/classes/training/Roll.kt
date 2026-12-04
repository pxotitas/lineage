package lineage.px.classes.training

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Sound

class Roll : Ability("roll", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        player.velocity = player.location.direction.setY(0).normalize().multiply(context.param("strength", 1.0)).setY(0.25)
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0.6f, 1.6f)
        return CastResult.Ok
    }
}
