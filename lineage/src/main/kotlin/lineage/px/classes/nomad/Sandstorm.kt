package lineage.px.classes.nomad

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
import java.util.function.Consumer

// A sandstorm that walks with her: enemies inside go blind and slow, and she runs faster.
class Sandstorm(private val owner: NomadClass) : Ability("sandstorm", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 6.0)
        val ticks = context.ticks("duration", 4.0)
        owner.startStorm(player, ticks)
        var elapsed = 0
        context.services.plugin.server.scheduler.runTaskTimer(context.services.plugin, Consumer { task ->
            if (elapsed >= ticks || !player.isOnline || player.isDead) {
                task.cancel()
                return@Consumer
            }
            elapsed += 5
            val center = player.location
            repeat(18) {
                val angle = Math.random() * Math.PI * 2
                val r = Math.sqrt(Math.random()) * radius
                center.world.spawnParticle(Particle.FALLING_DUST, center.clone().add(Math.cos(angle) * r, Math.random() * 2.5, Math.sin(angle) * r), 1, 0.0, 0.0, 0.0, 0.0, Material.SAND.createBlockData())
            }
            Friends.foes(player, center, radius).forEach {
                it.addPotionEffect(PotionEffect(PotionEffectType.BLINDNESS, 30, 0, true, false, true))
                context.services.status.apply(it, StatusType.SLOW, 15, player, context.param("slow", 0.4))
            }
            player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 15, 0, true, false, false))
        }, 0L, 5L)
        player.world.playSound(player.location, Sound.ITEM_ELYTRA_FLYING, 1f, 0.5f)
        return CastResult.Ok
    }
}
