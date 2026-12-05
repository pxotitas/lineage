package lineage.px.classes.jungle_shaman

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A blowgun dart that poisons. On a target that is already poisoned it bursts the poison for extra damage instead.
class PoisonDart(private val owner: JungleShamanClass) : Ability("poison_dart", AbilitySlot.PRIMARY_1) {
    override fun cooldownTicks(context: CastContext): Int =
        if (owner.prowling(context.player)) context.ticks("jaguar-cooldown", 0.5) else super.cooldownTicks(context)

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val direction = player.eyeLocation.direction
        val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.6)), direction.clone().multiply(context.param("speed", 2.6)),
            Material.ARROW, context.paramInt("range-ticks", 14), 0.35, 0.35f) { target ->
            if (target.hasPotionEffect(PotionEffectType.POISON)) {
                target.removePotionEffect(PotionEffectType.POISON)
                context.services.damage.deal(player, target, context.param("damage", 3.0) + context.param("burst", 4.0))
                target.world.spawnParticle(Particle.ITEM_SLIME, target.location.add(0.0, 1.0, 0.0), 20, 0.3, 0.4, 0.3, 0.1)
                target.world.playSound(target.location, Sound.ENTITY_SLIME_SQUISH, 1f, 0.7f)
            } else {
                context.services.damage.deal(player, target, context.param("damage", 3.0))
                target.addPotionEffect(PotionEffect(PotionEffectType.POISON, context.ticks("poison", 3.0), 0, false, true, true))
                if (context.has("curare")) context.services.status.apply(target, StatusType.SLOW, context.ticks("poison", 3.0), player, context.param("curare-slow", 0.25))
            }
        }
        shot.trail = { context.services.vfx.particles.dust(listOf(it), Color.fromRGB(80, 200, 60), 0.6f) }
        player.world.playSound(player.location, Sound.ENTITY_LLAMA_SPIT, 0.8f, 1.6f)
        return CastResult.Ok
    }
}
