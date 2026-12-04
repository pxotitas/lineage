package lineage.px.classes.the_hand

import lineage.px.classes.common.Blink
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// Okuyasu erases the space in front of himself and is suddenly further ahead.
class SpaceSkip : Ability("space_skip", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val spot = Blink.ahead(player, context.param("range", 8.0)) ?: return CastResult.Fail("classes.the_hand.no-room")
        player.world.spawnParticle(Particle.REVERSE_PORTAL, player.location.add(0.0, 1.0, 0.0), 30, 0.3, 0.6, 0.3, 0.05)
        player.teleport(spot)
        player.world.spawnParticle(Particle.REVERSE_PORTAL, spot.clone().add(0.0, 1.0, 0.0), 30, 0.3, 0.6, 0.3, 0.05)
        player.world.playSound(spot, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 0.8f)
        return CastResult.Ok
    }
}
