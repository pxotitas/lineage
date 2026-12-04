package lineage.px.core.combat

import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.plugin.Plugin
import org.bukkit.scheduler.BukkitTask

// Damage over time: `hits` ticks of `perHit` damage, one every `interval` server ticks.
class Bleed(private val plugin: Plugin, private val damage: AbilityDamage) {
    fun apply(source: Player, target: LivingEntity, perHit: Double, hits: Int, interval: Long = 20L): BukkitTask {
        var left = hits
        lateinit var task: BukkitTask
        task = plugin.server.scheduler.runTaskTimer(plugin, Runnable {
            if (left-- <= 0 || target.isDead || !target.isValid || !source.isOnline) {
                task.cancel()
                return@Runnable
            }
            damage.deal(source, target, perHit, DamageKind.MAGIC, ignoreInvulnerability = true)
        }, interval, interval)
        return task
    }
}
