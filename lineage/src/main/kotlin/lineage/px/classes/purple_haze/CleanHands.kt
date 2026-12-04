package lineage.px.classes.purple_haze

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Purple Haze wipes its hands clean: Fugo is cured of his own virus and toughens up for a while.
class CleanHands(private val owner: PurpleHazeClass) : Ability("clean_hands", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.virus.cure(player)
        player.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, context.ticks("duration", 5.0), context.paramInt("level", 0), true, true, true))
        player.world.spawnParticle(Particle.HAPPY_VILLAGER, player.location.add(0.0, 1.0, 0.0), 10, 0.4, 0.5, 0.4, 0.0)
        player.world.playSound(player.location, Sound.ITEM_BUCKET_EMPTY, 1f, 1.4f)
        return CastResult.Ok
    }
}
