package lineage.px.classes.pale_watcher

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// Pale roots surface under the target and, a moment later, bind it.
class RootSnare(private val owner: PaleWatcherClass) : Ability("root_snare", AbilitySlot.PRIMARY_3) {
    override fun check(context: CastContext): CastResult = if (owner.inForm(context.player)) CastResult.Fail("cast.blocked") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 16.0), 0.8)
            ?.takeIf { player.hasLineOfSight(it) && !(it is Player && Allies.allied(player, it)) }
            ?: return CastResult.Fail("cast.no-target")
        val windup = context.paramInt("windup-ticks", 8)
        context.services.vfx.particles.animate(windup) { progress ->
            val at = target.location.add(0.0, 0.1, 0.0)
            at.world.spawnParticle(Particle.DUST, at, 6, 0.4 * (1 - progress) + 0.1, 0.05, 0.4 * (1 - progress) + 0.1, Particle.DustOptions(Color.fromRGB(170, 165, 155), 1.3f))
        }
        player.world.playSound(target.location, Sound.ENTITY_CREAKING_ACTIVATE, 1f, 0.8f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!target.isValid || !player.isOnline) return@Runnable
            context.services.status.apply(target, StatusType.ROOT, context.ticks("root", 2.0), player)
            context.services.damage.deal(player, target, context.param("damage", 3.0))
            target.world.spawnParticle(Particle.DUST, target.location.add(0.0, 0.8, 0.0), 20, 0.3, 0.7, 0.3, Particle.DustOptions(Color.fromRGB(150, 145, 135), 1.5f))
            target.world.playSound(target.location, Sound.BLOCK_ROOTS_BREAK, 1f, 0.7f)
        }, windup.toLong())
        return CastResult.Ok
    }
}
