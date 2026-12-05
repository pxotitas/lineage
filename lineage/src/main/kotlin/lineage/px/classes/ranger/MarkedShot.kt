package lineage.px.classes.ranger

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A drawn shot that pierces everyone on the line and marks them: they glow and take more damage from the ranger.
// Hawk Eye also lights up every enemy near the first target.
class MarkedShot(private val owner: RangerClass) : Ability("marked_shot", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val windup = context.paramInt("windup-ticks", 8).coerceAtLeast(1)
        player.world.playSound(player.location, Sound.ITEM_CROSSBOW_LOADING_MIDDLE, 1f, 1.2f)
        var age = 0
        context.services.vfx.particles.animate(windup) { _ ->
            if (!player.isOnline || player.isDead) return@animate
            player.world.spawnParticle(Particle.ENCHANTED_HIT, player.eyeLocation.add(player.eyeLocation.direction.multiply(1.2)), 2, 0.05, 0.05, 0.05, 0.0)
            if (++age == windup) fire(context)
        }
        return CastResult.Ok
    }

    private fun fire(context: CastContext) {
        val player = context.player
        val line = Hitscan.line(player, context.param("range", 40.0), 0.3)
        Hitscan.draw(context.services.vfx.particles, player, line.end, Color.fromRGB(240, 220, 120), 0.6f, 0.5)
        val ticks = context.ticks("mark", 6.0)
        line.targets.forEach { target ->
            context.services.damage.deal(player, target, context.param("damage", 6.0), DamageKind.PROJECTILE)
            owner.mark(player, target, ticks)
            target.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, ticks, 0, true, false, false))
        }
        line.targets.firstOrNull()?.takeIf { context.has("hawk_eye") }?.let { first ->
            Targeting.radius(first.location, context.param("hawk-radius", 10.0), player).filter { !Allies.allied(player, it) }.forEach {
                it.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, ticks, 0, true, false, false))
            }
        }
        player.world.playSound(player.location, Sound.ENTITY_ARROW_SHOOT, 1f, 1.6f)
    }
}
