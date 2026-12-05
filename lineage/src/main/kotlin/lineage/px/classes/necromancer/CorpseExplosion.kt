package lineage.px.classes.necromancer

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Minions
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Blows up the servant closest to where she aims: damage around it and Weakness. With no servant, the blast
// comes from her at half damage.
class CorpseExplosion : Ability("corpse_explosion", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val aim = Zones.aimed(context, context.param("range", 20.0))
        val servant = Minions.of(player).filter { it.world == player.world }.minByOrNull { it.location.distanceSquared(aim) }
        val windup = context.ticks("windup", 0.5)
        if (servant != null) {
            servant.isGlowing = true
            servant.setAI(false)
        }
        context.services.vfx.particles.animate(windup) { _ ->
            val at = servant?.location ?: player.location
            at.world.spawnParticle(Particle.SOUL_FIRE_FLAME, at.clone().add(0.0, 1.0, 0.0), 4, 0.3, 0.5, 0.3, 0.02)
        }
        (servant?.location ?: player.location).let { it.world.playSound(it, Sound.ENTITY_CREEPER_PRIMED, 1f, 0.6f) }
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline) return@Runnable
            if (servant != null && servant.isValid) {
                val at = servant.location
                Minions.remove(servant)
                blast(context, at, 1.0)
            } else if (servant == null && !player.isDead) {
                blast(context, player.location, context.param("self-scale", 0.5))
            }
        }, windup.toLong())
        return CastResult.Ok
    }

    private fun blast(context: CastContext, at: Location, scale: Double) {
        val player = context.player
        val radius = context.param("radius", 4.0)
        Friends.foes(player, at, radius).forEach {
            context.services.damage.deal(player, it, context.param("damage", 8.0) * scale)
            it.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, context.ticks("weakness", 4.0), 0))
        }
        at.world.spawnParticle(Particle.EXPLOSION, at.clone().add(0.0, 1.0, 0.0), 2, 0.5, 0.5, 0.5, 0.0)
        at.world.spawnParticle(Particle.SOUL, at.clone().add(0.0, 1.0, 0.0), 20, radius / 3, 0.5, radius / 3, 0.05)
        at.world.playSound(at, Sound.ENTITY_GENERIC_EXPLODE, 0.8f, 0.9f)
    }
}
