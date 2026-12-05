package lineage.px.classes.stormcaller

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A wind at everyone's back: she and her allies get Speed II and Jump Boost II.
// Hurricane also blows enemies away and gives allies Slow Falling.
class Tailwind(private val owner: StormcallerClass) : Ability("tailwind", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 6.0)
        val ticks = context.ticks("duration", 6.0)
        val hurricane = context.has("hurricane")
        Friends.around(player, player.location, radius).forEach {
            it.addPotionEffect(PotionEffect(PotionEffectType.SPEED, ticks, 1, true, true, true))
            it.addPotionEffect(PotionEffect(PotionEffectType.JUMP_BOOST, ticks, 1, true, true, true))
            if (hurricane) it.addPotionEffect(PotionEffect(PotionEffectType.SLOW_FALLING, ticks, 0, true, true, true))
            it.world.spawnParticle(Particle.CLOUD, it.location.add(0.0, 0.5, 0.0), 8, 0.4, 0.2, 0.4, 0.05)
        }
        if (hurricane) Friends.foes(player, player.location, radius).forEach {
            val away = it.location.toVector().subtract(player.location.toVector()).setY(0)
            if (away.lengthSquared() > 0.01) it.velocity = away.normalize().multiply(context.param("gust", 1.2)).setY(0.35)
        }
        player.world.spawnParticle(Particle.GUST, player.location.add(0.0, 1.0, 0.0), 3, radius / 3, 0.4, radius / 3, 0.0)
        player.world.playSound(player.location, Sound.ENTITY_BREEZE_WIND_BURST, 1f, 1f)
        owner.charge(player)
        return CastResult.Ok
    }
}
