package lineage.px.classes.jungle_shaman

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// The jaguar spirit takes over: Speed II, Jump Boost II, and darts fly every half second.
class JaguarSpirit(private val owner: JungleShamanClass) : Ability("jaguar_spirit", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 8.0)
        owner.prowl(player, ticks)
        context.services.cooldowns.start(player.uniqueId, "poison_dart", 0)
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, ticks, 1, true, false, true))
        player.addPotionEffect(PotionEffect(PotionEffectType.JUMP_BOOST, ticks, 1, true, false, true))
        context.services.messages.actionBar(player, "classes.jungle_shaman.shout.jaguar_spirit")
        player.world.spawnParticle(Particle.HAPPY_VILLAGER, player.location.add(0.0, 1.0, 0.0), 30, 0.6, 0.8, 0.6, 0.0)
        player.world.playSound(player.location, Sound.ENTITY_RAVAGER_ROAR, 0.8f, 1.6f)
        return CastResult.Ok
    }
}
