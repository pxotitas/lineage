package lineage.px.classes.weather_report

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A wall of wind in front of Wes. Frog Rain (keystone) drops poison frogs on whoever it hits.
class Gust(private val owner: WeatherReportClass) : Ability("gust", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 7.0)
        val direction = player.location.direction.setY(0).normalize()
        val targets = owner.foes(player, Targeting.cone(player, range, context.param("degrees", 70.0)))
        targets.forEach { target ->
            context.services.damage.deal(player, target, context.param("damage", 2.0), DamageKind.MAGIC)
            target.velocity = direction.clone().multiply(context.param("push", 1.6)).setY(context.param("lift", 0.4))
            if (context.paramInt("frogs", 0) > 0) frogs(context, target)
        }
        context.services.vfx.particles.dust(Shapes.cone(player.eyeLocation, player.location.direction, range, context.param("degrees", 70.0), 50), Color.fromRGB(220, 235, 255), 1.2f)
        player.world.spawnParticle(Particle.GUST, player.eyeLocation.add(direction.multiply(2.0)), 3, 0.5, 0.3, 0.5, 0.0)
        player.world.playSound(player.location, Sound.ENTITY_BREEZE_WIND_BURST, 1f, 0.9f)
        return CastResult.Ok
    }

    private fun frogs(context: CastContext, target: LivingEntity) {
        val world = target.world
        world.spawnParticle(Particle.ITEM_SLIME, target.location.add(0.0, 3.0, 0.0), 6 * context.paramInt("frogs", 4), 0.6, 0.3, 0.6, 0.0)
        world.playSound(target.location, Sound.ENTITY_FROG_LONG_JUMP, 1f, 1.2f)
        target.addPotionEffect(PotionEffect(PotionEffectType.POISON, 20 * context.paramInt("frogs", 4) / 2, 0, false, true, true))
    }
}
