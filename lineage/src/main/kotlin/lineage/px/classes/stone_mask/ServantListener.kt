package lineage.px.classes.stone_mask

import lineage.px.core.combat.Allies
import org.bukkit.Bukkit
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

class ServantListener(private val servants: Servants) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        val zombie = event.entity as? LivingEntity ?: return
        val master = servants.masterOf(zombie)?.let(Bukkit::getPlayer) ?: return
        val target = event.target ?: return
        if (target == master || Allies.allied(master, target) || servants.masterOf(target) == master.uniqueId) event.isCancelled = true
    }

    // Whatever the master hits (or whatever hits the master) becomes the servants' target.
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    fun onHit(event: EntityDamageByEntityEvent) {
        val attacker = event.damageSource.causingEntity ?: ((event.damager as? Projectile)?.shooter as? org.bukkit.entity.Entity) ?: event.damager
        val victim = event.entity as? LivingEntity ?: return
        if (attacker is Player) servants.command(attacker, victim)
        if (victim is Player && attacker is LivingEntity) servants.command(victim, attacker)
    }
}
