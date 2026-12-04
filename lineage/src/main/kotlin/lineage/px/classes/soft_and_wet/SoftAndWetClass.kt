package lineage.px.classes.soft_and_wet

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.lineage.LineageClass
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import org.bukkit.util.Vector

// Josuke (Gappy). Soft & Wet's slow bubbles steal one thing from whatever they pop on. Under water they fly faster.
class SoftAndWetClass : LineageClass("soft_and_wet") {
    override val icon: Material = Material.HEART_OF_THE_SEA

    enum class Steal { FRICTION, SIGHT, SOUND }

    override val abilities: List<Ability> = listOf(
        StealBubble("steal_friction", AbilitySlot.PRIMARY_1, Steal.FRICTION, this),
        StealBubble("steal_sight", AbilitySlot.PRIMARY_2, Steal.SIGHT, this),
        StealBubble("steal_sound", AbilitySlot.PRIMARY_3, Steal.SOUND, this),
        BubbleFloat(),
        GoBeyond(),
    )

    fun bubbleSpeed(player: Player, base: Double): Double = if (player.isInWater) base * passive(player, "water-speed", 2.0) else base

    fun steal(context: CastContext, target: LivingEntity, what: Steal, direction: Vector) {
        val player = context.player
        val ticks = context.ticks("duration", 2.0)
        when (what) {
            Steal.FRICTION -> {
                val slide = direction.clone().setY(0).normalize().multiply(context.param("slide", 0.45))
                context.services.vfx.particles.animate(ticks) { _ ->
                    if (target.isValid && !target.isDead) target.velocity = Vector(slide.x, target.velocity.y, slide.z)
                }
            }
            Steal.SIGHT -> target.addPotionEffect(PotionEffect(PotionEffectType.BLINDNESS, ticks, 0, true, false, false))
            Steal.SOUND -> context.services.status.apply(target, StatusType.SILENCE, ticks, player)
        }
        if (has(player, "plunder")) player.heal(passive(player, "plunder-heal", 1.5))
        target.world.spawnParticle(Particle.BUBBLE_POP, target.location.add(0.0, target.height / 2, 0.0), 20, 0.3, 0.4, 0.3, 0.1)
        target.world.playSound(target.location, Sound.BLOCK_BUBBLE_COLUMN_BUBBLE_POP, 1.5f, 1f)
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.soft_and_wet.shout.kill")
    }

    companion object {
        const val STAND = "stand_soft_and_wet"
        const val STAND_BEYOND = "stand_soft_and_wet_go_beyond"
    }
}
