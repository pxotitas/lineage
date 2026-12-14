package lineage.px.classes.bog_witch

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A quick swig: heals her and cleanses her and the allies around her.
class Elixir : Ability("elixir", AbilitySlot.UTILITY) {
    private val bad by lazy { listOf(
        PotionEffectType.POISON, PotionEffectType.WITHER, PotionEffectType.SLOWNESS, PotionEffectType.WEAKNESS, PotionEffectType.BLINDNESS,
        PotionEffectType.NAUSEA, PotionEffectType.MINING_FATIGUE, PotionEffectType.HUNGER, PotionEffectType.DARKNESS, PotionEffectType.UNLUCK,
    ) }

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        player.heal(context.param("heal", 6.0))
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, context.ticks("speed", 3.0), 0, true, false, true))
        val radius = context.param("radius", 4.0)
        (Friends.around(player, player.location, radius) + player).distinct().forEach { cleanse(context, it) }
        player.world.spawnParticle(Particle.HAPPY_VILLAGER, player.location.add(0.0, 1.0, 0.0), 30, radius / 2, 0.6, radius / 2, 0.0)
        player.world.playSound(player.location, Sound.ENTITY_GENERIC_DRINK, 1f, 0.8f)
        return CastResult.Ok
    }

    private fun cleanse(context: CastContext, player: Player) {
        bad.forEach { player.removePotionEffect(it) }
        context.services.status.clear(player)
    }
}
