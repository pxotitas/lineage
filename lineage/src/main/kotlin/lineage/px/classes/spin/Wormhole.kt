package lineage.px.classes.spin

import lineage.px.classes.common.Blink
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// Act 3: Johnny shoots a hole in himself and comes out further ahead (horse and all).
class Wormhole(private val owner: SpinClass) : Ability("wormhole", AbilitySlot.PRIMARY_3) {
    override fun check(context: CastContext): CastResult =
        if (owner.act(context.player) < 3) CastResult.Fail("classes.spin.need-act") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val spot = Blink.ahead(player, context.param("range", 10.0)) ?: return CastResult.Fail("classes.spin.no-room")
        player.world.spawnParticle(Particle.PORTAL, player.location.add(0.0, 1.0, 0.0), 40, 0.3, 0.6, 0.3, 0.5)
        val horse = context.services.mounts.mount(player)?.takeIf { player.vehicle == it }
        if (horse != null) {
            horse.eject()
            horse.teleport(spot)
            player.teleport(spot)
            horse.addPassenger(player)
        } else {
            player.teleport(spot)
        }
        player.world.playSound(spot, Sound.ENTITY_SHULKER_TELEPORT, 1f, 1.2f)
        return CastResult.Ok
    }
}
