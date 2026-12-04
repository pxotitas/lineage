package lineage.px.classes.weather_report

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Air so rich in oxygen it poisons: steady damage, nausea, and no breath underwater.
class PureOxygen(private val owner: WeatherReportClass) : Ability("pure_oxygen", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val at = Zones.aimed(context, context.param("range", 10.0))
        val nausea = context.ticks("nausea", 4.0)
        Zones.run(context, { at }, context.param("radius", 4.0), context.ticks("duration", 5.0),
            draw = { center, r -> center.world.spawnParticle(Particle.WHITE_ASH, center.clone().add(0.0, 1.0, 0.0), 30, r / 2, 0.8, r / 2, 0.0) },
        ) { inside, _ ->
            owner.foes(player, inside).forEach {
                context.services.damage.deal(player, it, context.param("damage", 1.0), DamageKind.MAGIC)
                it.addPotionEffect(PotionEffect(PotionEffectType.NAUSEA, nausea, 0, false, true, true))
                it.remainingAir = (it.remainingAir - 60).coerceAtLeast(0)
            }
        }
        at.world.playSound(at, Sound.BLOCK_FIRE_EXTINGUISH, 1f, 0.6f)
        return CastResult.Ok
    }
}
