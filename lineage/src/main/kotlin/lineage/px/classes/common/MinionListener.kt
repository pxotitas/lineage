package lineage.px.classes.common

import lineage.px.core.combat.Allies
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityCombustByEntityEvent
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

object MinionListener : Listener {
    private fun friendly(master: Player, other: Entity): Boolean =
        other == master || (other is Player && Allies.allied(master, other)) || (other is LivingEntity && Minions.masterOf(other) == master)

    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        val mob = event.entity as? LivingEntity ?: return
        val master = Minions.masterOf(mob) ?: return
        val target = event.target ?: return
        if (friendly(master, target)) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onFriendlyFire(event: EntityDamageByEntityEvent) {
        val source = (event.damager as? Projectile)?.shooter as? LivingEntity ?: event.damager as? LivingEntity ?: return
        val master = Minions.masterOf(source) ?: return
        if (friendly(master, event.entity)) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true)
    fun onCombust(event: EntityCombustByEntityEvent) {
        val source = (event.combuster as? Projectile)?.shooter as? LivingEntity ?: event.combuster as? LivingEntity ?: return
        val master = Minions.masterOf(source) ?: return
        if (friendly(master, event.entity)) event.isCancelled = true
    }

    // Whatever the master hits, or whatever hits the master, becomes the minions' target.
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    fun onHit(event: EntityDamageByEntityEvent) {
        val attacker = event.damageSource.causingEntity ?: ((event.damager as? Projectile)?.shooter as? Entity) ?: event.damager
        val victim = event.entity as? LivingEntity ?: return
        if (attacker is Player) Minions.command(attacker, victim)
        if (victim is Player && attacker is LivingEntity && Minions.masterOf(attacker) != victim) Minions.command(victim, attacker)
    }
}
