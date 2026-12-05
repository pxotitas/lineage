package lineage.px.classes.apiarist

import lineage.px.core.combat.Allies
import org.bukkit.entity.Bee
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

// Bees leave the apiarist and her allies alone; her own bees sting for her and never die from it.
class ApiaristListener(private val owner: ApiaristClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        if (event.entity !is Bee) return
        val target = event.target ?: return
        val keeper = Bees.ownerOf(event.entity)
        if (target is Player && owner.playing(target)) event.isCancelled = true
        else if (keeper != null && (Allies.allied(keeper, target) || Bees.ownerOf(target) == keeper)) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGH)
    fun onSting(event: EntityDamageByEntityEvent) {
        val bee = event.damager as? Bee ?: return
        val keeper = Bees.ownerOf(bee) ?: return
        val target = event.entity as? LivingEntity ?: return
        event.damage = owner.sting(keeper) * owner.damageMultiplier(keeper, target)
        bee.setHasStung(false)
    }
}
