package lineage.px.classes.sculk_warden

import lineage.px.core.combat.Allies
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.event.entity.EntityPotionEffectEvent
import org.bukkit.event.world.GenericGameEvent
import org.bukkit.potion.PotionEffectType

// Sculk ignores her, Darkness slides off, fighters nearby get heard, and deaths feed the Catalyst.
class SculkWardenListener(private val owner: SculkWardenClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onVibration(event: GenericGameEvent) {
        val player = event.entity as? Player ?: return
        if (owner.playing(player)) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true)
    fun onEffect(event: EntityPotionEffectEvent) {
        val player = event.entity as? Player ?: return
        if (event.newEffect?.type == PotionEffectType.DARKNESS && owner.playing(player)) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    fun onFight(event: EntityDamageByEntityEvent) {
        val attacker = event.damager as? Player ?: return
        owner.wardens().filter { it != attacker && !Allies.allied(it, attacker) && it.world == attacker.world }.forEach {
            val range = owner.passive(it, "listen-range", 16.0)
            if (it.location.distanceSquared(attacker.location) <= range * range) owner.hear(it, attacker, (owner.passive(it, "heard-seconds", 4.0) * 20).toInt())
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    fun onDeath(event: EntityDeathEvent) {
        val victim = event.entity
        owner.wardens().filter { it != victim && it.world == victim.world && owner.has(it, "catalyst") }.forEach {
            val range = owner.passive(it, "catalyst-range", 8.0)
            if (it.location.distanceSquared(victim.location) > range * range) return@forEach
            it.heal(owner.passive(it, "catalyst-heal", 3.0))
            val ticks = (owner.passive(it, "catalyst-seconds", 2.0) * 20).toInt()
            owner.abilities.forEach { ability -> owner.context.services.cooldowns.reduce(it.uniqueId, ability.id, ticks) }
            it.world.spawnParticle(org.bukkit.Particle.SCULK_SOUL, it.location.add(0.0, 1.2, 0.0), 10, 0.3, 0.5, 0.3, 0.03)
        }
    }
}
