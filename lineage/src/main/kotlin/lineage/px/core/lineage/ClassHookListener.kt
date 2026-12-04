package lineage.px.core.lineage

import lineage.px.core.combat.AbilityDamage
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.event.entity.EntityRegainHealthEvent
import org.bukkit.event.entity.PlayerDeathEvent
import org.bukkit.event.player.PlayerItemConsumeEvent
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent
import org.bukkit.plugin.Plugin

// Routes server events to the hooks of whichever class the player has.
class ClassHookListener(plugin: Plugin, private val service: ClassService) : Listener {
    init {
        plugin.server.scheduler.runTaskTimer(plugin, Runnable {
            plugin.server.onlinePlayers.forEach { player -> if (!player.isDead) service.current(player)?.onTick(player) }
        }, 1L, 1L)
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onAttack(event: EntityDamageByEntityEvent) {
        if (AbilityDamage.dealing) return
        val player = event.damager as? Player ?: ((event.damager as? Projectile)?.shooter as? Player) ?: return
        service.current(player)?.onAttack(player, event)
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onDamaged(event: EntityDamageEvent) {
        val player = event.entity as? Player ?: return
        service.current(player)?.onDamaged(player, event)
    }

    @EventHandler
    fun onKill(event: EntityDeathEvent) {
        val killer = event.entity.killer ?: return
        service.current(killer)?.onKill(killer, event.entity as LivingEntity)
    }

    @EventHandler
    fun onDeath(event: PlayerDeathEvent) {
        service.current(event.player)?.onDeath(event.player)
    }

    @EventHandler(ignoreCancelled = true)
    fun onConsume(event: PlayerItemConsumeEvent) {
        service.current(event.player)?.onConsume(event.player, event)
    }

    @EventHandler(ignoreCancelled = true)
    fun onHeal(event: EntityRegainHealthEvent) {
        val player = event.entity as? Player ?: return
        service.current(player)?.onHeal(player, event)
    }

    @EventHandler(priority = EventPriority.MONITOR)
    fun onJoin(event: PlayerJoinEvent) {
        service.current(event.player)?.onSelect(event.player)
    }

    @EventHandler(priority = EventPriority.LOW)
    fun onQuit(event: PlayerQuitEvent) {
        service.current(event.player)?.onQuit(event.player)
    }
}
