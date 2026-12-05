package lineage.px.classes.mariner

import lineage.px.classes.common.Charges
import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import java.util.UUID

// Launches forward spinning like Riptide, even on land, hurting whoever she goes through. Twice as far in water or rain.
// Neptune's Daughter gives it two charges and no fall damage after.
class RiptideSurge(private val owner: MarinerClass) : Ability("riptide_surge", AbilitySlot.UTILITY) {
    override fun cooldownTicks(context: CastContext): Int =
        Charges.cooldown(context.player, id, if (context.has("neptune")) 2 else 1, super.cooldownTicks(context))

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val wet = player.isInWaterOrRain
        val power = context.param("power", 1.6) * if (wet) 2 else 1
        val direction = player.location.direction
        player.velocity = direction.clone().multiply(power).setY(direction.y * power + context.param("lift", 0.3))
        val spin = context.paramInt("spin-ticks", 14)
        player.startRiptideAttack(spin, 0f, null)
        owner.fallGrace(player, if (context.has("neptune")) 80 else 30)
        val hit = HashSet<UUID>()
        context.services.vfx.particles.animate(spin) { _ ->
            if (!player.isOnline) return@animate
            player.world.spawnParticle(Particle.SPLASH, player.location.add(0.0, 1.0, 0.0), 8, 0.4, 0.4, 0.4, 0.0)
            Friends.foes(player, player.location, 1.6).filter { hit.add(it.uniqueId) }.forEach {
                context.services.damage.deal(player, it, context.param("damage", 4.0))
            }
        }
        player.world.playSound(player.location, if (wet) Sound.ITEM_TRIDENT_RIPTIDE_3 else Sound.ITEM_TRIDENT_RIPTIDE_1, 1f, 1f)
        return CastResult.Ok
    }
}
