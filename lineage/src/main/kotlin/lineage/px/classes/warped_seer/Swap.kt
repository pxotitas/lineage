package lineage.px.classes.warped_seer

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Trades places with the aimed target after a short shimmer. Treacherous Swap blinds it and empowers her next hit.
class Swap(private val owner: WarpedSeerClass) : Ability("swap", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 20.0), 0.8)?.takeIf { player.hasLineOfSight(it) }
            ?: return CastResult.Fail("cast.no-target")
        val windup = context.ticks("windup", 0.3)
        context.services.vfx.particles.animate(windup) { _ ->
            player.world.spawnParticle(Particle.PORTAL, player.location.add(0.0, 1.0, 0.0), 8, 0.3, 0.6, 0.3, 0.3)
            target.world.spawnParticle(Particle.PORTAL, target.location.add(0.0, 1.0, 0.0), 8, 0.3, 0.6, 0.3, 0.3)
        }
        player.world.playSound(player.location, Sound.BLOCK_PORTAL_TRIGGER, 0.4f, 2f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead || !target.isValid || target.isDead || target.world != player.world) return@Runnable
            val mine = player.location
            val theirs = target.location
            player.teleport(theirs.clone().setDirection(mine.toVector().subtract(theirs.toVector())))
            target.teleport(mine.clone().setDirection(theirs.toVector().subtract(mine.toVector())))
            player.fallDistance = 0f
            mine.world.playSound(mine, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f)
            theirs.world.playSound(theirs, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 0.8f)
            if (owner.has(player, "treacherous_swap")) {
                target.addPotionEffect(PotionEffect(PotionEffectType.BLINDNESS, context.ticks("betray-blind", 1.5), 0))
                owner.betray(player, context.ticks("betray-window", 4.0))
            }
        }, windup.toLong())
        return CastResult.Ok
    }
}
