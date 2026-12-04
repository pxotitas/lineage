package lineage.px.core.model

import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerChangedWorldEvent
import org.bukkit.event.player.PlayerQuitEvent
import org.bukkit.plugin.Plugin
import java.util.UUID

// A Stand model floating by its user: over the shoulder while idle, in front while attacking.
// `ticks` null keeps it out until dismissed (summoned Stands); otherwise it fades after that long.
class StandFollower(plugin: Plugin) : Listener {
    enum class Anchor { SHOULDER, FRONT }

    private class Shown(val model: String, var handle: Models.Handle, var anchor: Anchor, var until: Int?)

    private val shown = HashMap<UUID, Shown>()

    init {
        plugin.server.scheduler.runTaskTimer(plugin, Runnable { tick() }, 1L, 1L)
    }

    fun show(player: Player, model: String, ticks: Int?, anchor: Anchor = Anchor.SHOULDER, animation: String? = null, loop: Boolean = false): Boolean {
        val now = Bukkit.getCurrentTick()
        var current = shown[player.uniqueId]
        if (current != null && current.model != model) {
            current.handle.close()
            shown.remove(player.uniqueId)
            current = null
        }
        if (current == null) {
            val handle = Models.spawn(model, anchor(player, anchor)) ?: return false
            current = Shown(model, handle, anchor, null)
            shown[player.uniqueId] = current
        }
        current.anchor = anchor
        current.until = when {
            ticks == null -> null
            current.until == null && current.anchor == Anchor.SHOULDER && ticks < Int.MAX_VALUE -> now + ticks
            else -> maxOf(current.until ?: 0, now + ticks)
        }
        animation?.let { current.handle.animate(it, loop) }
        return true
    }

    fun summon(player: Player, model: String): Boolean = show(player, model, null, Anchor.SHOULDER, "summon")

    fun play(player: Player, animation: String): Boolean = shown[player.uniqueId]?.handle?.animate(animation) ?: false

    fun summoned(player: Player): String? = shown[player.uniqueId]?.takeIf { it.until == null }?.model

    fun dismiss(player: Player) {
        shown.remove(player.uniqueId)?.handle?.close()
    }

    fun dismissAll() {
        shown.values.forEach { it.handle.close() }
        shown.clear()
    }

    @EventHandler
    fun onWorldChange(event: PlayerChangedWorldEvent) {
        val current = shown[event.player.uniqueId] ?: return
        current.handle.close()
        Models.spawn(current.model, anchor(event.player, current.anchor))?.let { current.handle = it } ?: shown.remove(event.player.uniqueId)
    }

    @EventHandler
    fun onQuit(event: PlayerQuitEvent) = dismiss(event.player)

    private fun tick() {
        val now = Bukkit.getCurrentTick()
        shown.entries.removeIf { (id, current) ->
            val player = Bukkit.getPlayer(id)
            if (player == null || player.isDead || (current.until ?: Int.MAX_VALUE) <= now) {
                current.handle.close()
                return@removeIf true
            }
            current.handle.move(anchor(player, current.anchor))
            false
        }
    }

    private fun anchor(player: Player, anchor: Anchor): Location {
        val base = player.location
        val forward = base.direction.setY(0).let { if (it.lengthSquared() < 1.0E-4) it.setZ(1) else it.normalize() }
        return when (anchor) {
            Anchor.SHOULDER -> base.clone().add(forward.clone().multiply(-0.6)).add(forward.clone().rotateAroundY(Math.PI / 2).multiply(0.7)).add(0.0, 0.4, 0.0)
            Anchor.FRONT -> base.clone().add(forward.clone().multiply(1.1))
        }.apply { yaw = base.yaw; pitch = 0f }
    }
}
