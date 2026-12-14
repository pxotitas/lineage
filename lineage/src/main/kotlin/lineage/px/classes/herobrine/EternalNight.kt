package lineage.px.classes.herobrine

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Night falls for everyone near him, on their screens only. They are Haunted and in the dark; he is fast and strong.
class EternalNight(private val owner: HerobrineClass) : Ability("eternal_night", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.unvanish(player)
        val ticks = context.ticks("duration", 12.0)
        val victims = owner.foesAround(player, context.param("radius", 24.0))
        val seers = victims.filterIsInstance<Player>()
        victims.forEach {
            it.addPotionEffect(PotionEffect(PotionEffectType.DARKNESS, ticks, 0, true, false, true))
            owner.haunt(player, it, ticks)
        }
        seers.forEach { it.setPlayerTime(18000, false) }
        owner.startNight(player, ticks)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable { seers.forEach { if (it.isOnline) it.resetPlayerTime() } }, ticks.toLong())
        player.world.spawnParticle(Particle.SMOKE, player.location.add(0.0, 1.0, 0.0), 80, 2.0, 1.0, 2.0, 0.03)
        player.world.playSound(player.location, Sound.AMBIENT_CAVE, 2f, 0.5f)
        context.services.messages.actionBar(player, "classes.herobrine.shout.eternal_night")
        return CastResult.Ok
    }
}
