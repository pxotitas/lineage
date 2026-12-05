package lineage.px.classes.druid

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Bear form: more armour, harder hits and Speed I for a while. Ancient Bear doubles it and heals on every hit.
class WildShape(private val owner: DruidClass) : Ability("wild_shape", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 8.0) * if (context.has("ancient_bear")) 2 else 1
        owner.shift(player, ticks)
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, ticks, 0, true, false, true))
        context.services.vfx.particles.animate(ticks) { _ ->
            if (player.isOnline && player.ticksLived % 10 == 0) {
                player.world.spawnParticle(Particle.DUST, player.location.add(0.0, 1.0, 0.0), 6, 0.4, 0.6, 0.4, 0.0, Particle.DustOptions(Color.fromRGB(110, 75, 45), 1.2f))
            }
        }
        player.world.playSound(player.location, Sound.ENTITY_POLAR_BEAR_WARNING, 1f, 0.8f)
        return CastResult.Ok
    }
}
