package lineage.px.classes.sculk_warden

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// She grows, hardens and hits like the real warden: more armour, Strength I, no knockback, Darkness on her blows,
// and the Sonic Shriek comes back in seconds.
class Awakening(private val owner: SculkWardenClass) : Ability("awakening", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.awaken(player, context.ticks("duration", 10.0))
        context.services.cooldowns.start(player.uniqueId, "sonic_shriek", 0)
        context.services.messages.actionBar(player, "classes.sculk_warden.shout.awakening")
        player.world.spawnParticle(Particle.SCULK_SOUL, player.location.add(0.0, 1.0, 0.0), 40, 0.5, 0.9, 0.5, 0.05)
        player.world.playSound(player.location, Sound.ENTITY_WARDEN_ROAR, 1.5f, 0.9f)
        return CastResult.Ok
    }
}
