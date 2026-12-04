package lineage.px.classes.gold_experience_requiem

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.model.StandFollower
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A pebble given life mid-throw: it lands as a scorpion and stings whoever it hits.
class Scorpion : Ability("scorpion", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.stands.show(player, GoldExperienceRequiemClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        val direction = player.eyeLocation.direction
        context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.6)), direction.multiply(context.param("speed", 1.4)),
            Material.SPIDER_EYE, context.ticks("flight", 1.5), 0.4, 0.6f) { target ->
            context.services.damage.deal(player, target, context.param("damage", 5.0), DamageKind.PROJECTILE)
            target.addPotionEffect(PotionEffect(PotionEffectType.POISON, context.ticks("poison", 4.0), context.paramInt("poison-level", 1), false, true, true))
            target.world.spawnParticle(Particle.ITEM_SLIME, target.location.add(0.0, target.height / 2, 0.0), 12, 0.3, 0.3, 0.3, 0.05)
            target.world.playSound(target.location, Sound.ENTITY_SPIDER_HURT, 1f, 1.6f)
        }
        player.world.playSound(player.location, Sound.ENTITY_SNOWBALL_THROW, 1f, 0.8f)
        return CastResult.Ok
    }
}
