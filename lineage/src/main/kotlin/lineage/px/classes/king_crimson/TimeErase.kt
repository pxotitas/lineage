package lineage.px.classes.king_crimson

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Bukkit
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Mob
import org.bukkit.entity.Player
import org.bukkit.plugin.Plugin

// "King Crimson!" Time is erased: Diavolo vanishes and nothing can touch him; the world keeps moving on its own.
// When time returns, his next hits are stronger for a moment.
class TimeErase(private val owner: KingCrimsonClass) : Ability("time_erase", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 4.0)
        val now = Bukkit.getCurrentTick()
        owner.erasedUntil[player.uniqueId] = now + ticks
        context.services.stands.show(player, KingCrimsonClass.STAND, ticks, StandFollower.Anchor.SHOULDER, "time_stop")
        player.world.getNearbyEntities(player.location, 24.0, 24.0, 24.0).filterIsInstance<Mob>().filter { it.target == player }.forEach { it.target = null }
        Bukkit.getOnlinePlayers().filter { it != player }.forEach { it.hideEntity(context.services.plugin, player) }
        player.world.spawnParticle(Particle.DUST, player.location.add(0.0, 1.0, 0.0), 60, 1.5, 1.0, 1.5, 0.0, Particle.DustOptions(org.bukkit.Color.fromRGB(180, 30, 60), 1.4f))
        player.world.playSound(player.location, Sound.ENTITY_ELDER_GUARDIAN_CURSE, 0.8f, 0.5f)
        context.services.messages.actionBar(player, "classes.king_crimson.shout.erase")
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline) return@Runnable
            reveal(context.services.plugin, player)
            owner.eraseBonusUntil[player.uniqueId] = Bukkit.getCurrentTick() + context.ticks("bonus-window", 2.0)
            player.world.playSound(player.location, Sound.BLOCK_GLASS_BREAK, 1f, 0.5f)
        }, ticks.toLong())
        return CastResult.Ok
    }

    companion object {
        fun reveal(plugin: Plugin, player: Player) {
            Bukkit.getOnlinePlayers().filter { it != player }.forEach { it.showEntity(plugin, player) }
        }
    }
}
