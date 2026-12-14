package lineage.px.classes.bard

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.function.Consumer

// A stage that follows her. Allies are lifted, enemies are worn down and take a little damage every second.
class Symphony(private val owner: BardClass) : Ability("symphony", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 10.0)
        val ticks = context.ticks("duration", 10.0)
        var elapsed = 0
        context.services.plugin.server.scheduler.runTaskTimer(context.services.plugin, Consumer { task ->
            if (elapsed >= ticks || !player.isOnline || player.isDead) {
                task.cancel()
                return@Consumer
            }
            elapsed += 20
            val center = player.location
            owner.crew(player, center, radius).forEach {
                it.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, 40, 0, true, false, true))
                it.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 40, 1, true, false, true))
                it.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 40, 0, true, false, true))
            }
            owner.foes(player, center, radius).forEach {
                it.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 40, 0, true, false, true))
                context.services.status.apply(it, StatusType.SLOW, 30, player, context.param("slow", 0.3))
                context.services.damage.deal(player, it, context.param("damage", 2.0))
            }
            context.services.vfx.particles.dust(Shapes.ring(center.clone().add(0.0, 0.2, 0.0), radius, 50), Color.fromRGB(255, 150, 220), 1.4f)
            center.world.spawnParticle(Particle.NOTE, center.clone().add(0.0, 2.0, 0.0), 30, radius / 3, 0.8, radius / 3, 1.0)
            center.world.playSound(center, Sound.BLOCK_NOTE_BLOCK_PLING, 1.3f, 1.0f + (elapsed % 3) * 0.25f)
        }, 0L, 20L)
        context.services.messages.actionBar(player, "classes.bard.shout.symphony")
        return CastResult.Ok
    }
}
