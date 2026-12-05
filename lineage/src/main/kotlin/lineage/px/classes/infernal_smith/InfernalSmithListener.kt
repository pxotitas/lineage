package lineage.px.classes.infernal_smith

import lineage.px.core.combat.Allies
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.PiglinAbstract
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

// Piglins leave the smith alone, and allies fighting next to her Bastion forge set their targets on fire.
class InfernalSmithListener(private val owner: InfernalSmithClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        if (event.entity !is PiglinAbstract) return
        val player = event.target as? Player ?: return
        if (owner.playing(player)) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    fun onHit(event: EntityDamageByEntityEvent) {
        val attacker = event.damager as? Player ?: return
        val target = event.entity as? LivingEntity ?: return
        val bastion = owner.bastions.values.firstOrNull {
            (it.owner == attacker || Allies.allied(it.owner, attacker)) && owner.near(it, attacker)
        } ?: return
        if (target is Player && (target == bastion.owner || Allies.allied(bastion.owner, target))) return
        val ticks = (owner.param(bastion.owner, "bastion_forge", "burn", 3.0) * 20).toInt()
        target.fireTicks = maxOf(target.fireTicks, ticks)
    }
}
