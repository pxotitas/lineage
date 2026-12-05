package lineage.px.classes.samurai

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// A drawn stance: the first hit taken inside the window is cancelled and answered with a stunning cut.
class IaiCounter(private val owner: SamuraiClass) : Ability("iai_counter", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("window", 1.0)
        owner.guard(player, ticks)
        context.services.vfx.particles.animate(ticks) { _ ->
            if (player.isOnline) player.world.spawnParticle(Particle.END_ROD, player.location.add(0.0, 1.0, 0.0).add(player.location.direction.setY(0).normalize().multiply(0.6)), 1, 0.05, 0.3, 0.05, 0.0)
        }
        player.world.playSound(player.location, Sound.ITEM_ARMOR_EQUIP_NETHERITE, 1f, 1.5f)
        return CastResult.Ok
    }
}
