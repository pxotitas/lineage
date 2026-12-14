package lineage.px.classes.arachno

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A nest of silk on the ground, made of particles only: enemies inside crawl, she moves faster.
class WebField : Ability("web_field", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = player.location
        val radius = context.param("radius", 5.0)
        val ticks = context.ticks("duration", 6.0)
        var elapsed = 0
        context.services.plugin.server.scheduler.runTaskTimer(context.services.plugin, java.util.function.Consumer { task ->
            if (elapsed >= ticks || !player.isOnline) {
                task.cancel()
                return@Consumer
            }
            repeat(14) {
                val angle = Math.random() * Math.PI * 2
                val r = Math.sqrt(Math.random()) * radius
                center.world.spawnParticle(Particle.BLOCK, center.clone().add(Math.cos(angle) * r, 0.15, Math.sin(angle) * r), 1, 0.0, 0.0, 0.0, Material.COBWEB.createBlockData())
            }
            Friends.foes(player, center, radius).forEach {
                context.services.status.apply(it, StatusType.SLOW, 15, player, context.param("slow", 0.6))
            }
            if (player.location.world == center.world && player.location.distanceSquared(center) <= radius * radius) {
                player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 15, 0, true, false, false))
            }
            elapsed += 5
        }, 0L, 5L)
        player.world.playSound(center, Sound.ENTITY_SPIDER_AMBIENT, 1f, 0.7f)
        return CastResult.Ok
    }
}
