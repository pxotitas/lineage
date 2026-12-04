package lineage.px.core.vfx

import org.bukkit.Location
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.plugin.Plugin

// Rigs that follow an entity (at its feet, or at its eyes turning with the head) and loose rigs with a lifetime.
class Rigs(private val plugin: Plugin) {
    private class Attachment(val anchor: Entity, val head: Boolean)

    private val attached = HashMap<Rig, Attachment>()

    init {
        plugin.server.scheduler.runTaskTimer(plugin, Runnable { tick() }, 1L, 1L)
    }

    fun attach(spec: RigSpec, anchor: Entity, head: Boolean = false): Rig {
        val rig = Rig(plugin, spec, where(anchor, head), anchor as? Player)
        attached[rig] = Attachment(anchor, head)
        return rig
    }

    fun spawn(spec: RigSpec, at: Location, ttlTicks: Long): Rig {
        val rig = Rig(plugin, spec, at, null)
        plugin.server.scheduler.runTaskLater(plugin, Runnable { rig.remove() }, ttlTicks)
        return rig
    }

    fun detach(rig: Rig) {
        attached.remove(rig)
        rig.remove()
    }

    fun clear() {
        attached.keys.forEach { it.remove() }
        attached.clear()
    }

    private fun tick() {
        attached.entries.removeIf { (rig, attachment) ->
            val anchor = attachment.anchor
            if (!anchor.isValid || !rig.valid) {
                rig.remove()
                return@removeIf true
            }
            val at = where(anchor, attachment.head)
            rig.place(at, at.yaw, if (attachment.head) at.pitch else 0f)
            false
        }
    }

    private fun where(anchor: Entity, head: Boolean): Location =
        if (head && anchor is LivingEntity) anchor.eyeLocation else anchor.location
}
