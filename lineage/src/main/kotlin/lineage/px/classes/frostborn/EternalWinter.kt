package lineage.px.classes.frostborn

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A blizzard follows her: enemies inside gain Chill every second, she gets Resistance I,
// and her axe shatters frozen enemies for bonus damage.
class EternalWinter(private val owner: FrostbornClass) : Ability("eternal_winter", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 10.0)
        val radius = context.param("radius", 6.0)
        owner.winter(player, ticks)
        player.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, ticks, 0, true, false, true))
        context.services.messages.actionBar(player, "classes.frostborn.shout.eternal_winter")
        player.world.playSound(player.location, Sound.ITEM_ELYTRA_FLYING, 0.8f, 0.5f)
        Zones.run(context, { player.location }, radius, ticks, 20, draw = { at, r ->
            at.world.spawnParticle(Particle.SNOWFLAKE, at.clone().add(0.0, 1.5, 0.0), 30, r / 2, 1.0, r / 2, 0.02)
            at.world.spawnParticle(Particle.WHITE_ASH, at.clone().add(0.0, 2.0, 0.0), 10, r / 2, 0.8, r / 2, 0.0)
        }) { _, at ->
            Friends.foes(player, at, radius).forEach { owner.chill(player, it) }
        }
        return CastResult.Ok
    }
}
