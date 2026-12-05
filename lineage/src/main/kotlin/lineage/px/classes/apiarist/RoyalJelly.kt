package lineage.px.classes.apiarist

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A splash of royal jelly: allies regenerate and are cleansed, enemies get stuck in the honey. Sweet Cure also heals.
class RoyalJelly : Ability("royal_jelly", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 5.0)
        Friends.around(player, player.location, radius).forEach {
            context.services.status.clear(it)
            it.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, context.ticks("regen", 6.0), 0, true, true, true))
            if (context.has("sweet_cure")) it.heal(context.param("cure", 4.0))
        }
        val stuck = context.ticks("sticky", 3.0)
        Friends.foes(player, player.location, radius).forEach {
            context.services.status.apply(it, StatusType.SLOW, stuck, player, context.param("slow", 0.35))
            context.services.status.apply(it, StatusType.HEAVY, stuck, player)
            it.world.spawnParticle(Particle.DRIPPING_HONEY, it.location.add(0.0, 1.5, 0.0), 8, 0.3, 0.3, 0.3, 0.0)
        }
        player.world.spawnParticle(Particle.FALLING_HONEY, player.location.add(0.0, 2.0, 0.0), 40, radius / 2, 0.4, radius / 2, 0.0)
        player.world.playSound(player.location, Sound.BLOCK_HONEY_BLOCK_SLIDE, 1.2f, 0.9f)
        return CastResult.Ok
    }
}
