package lineage.px.classes.iceologer

import lineage.px.core.combat.Allies
import net.kyori.adventure.text.Component
import org.bukkit.entity.AbstractVillager
import org.bukkit.entity.EvokerFangs
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Raider
import org.bukkit.entity.Vex
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityTargetLivingEntityEvent
import org.bukkit.event.player.PlayerInteractEntityEvent

// Illagers ignore her, her vexes fight for her, her fangs are only for show, and villagers turn her away.
class IceologerListener(private val owner: IceologerClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        val target = event.target ?: return
        val mob = event.entity
        if ((mob is Raider || mob is Vex) && target is Player && owner.playing(target)) {
            event.isCancelled = true
            return
        }
        val keeper = Conclave.ownerOf(mob) ?: return
        if (target == keeper || Allies.allied(keeper, target) || Conclave.ownerOf(target) == keeper) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGH)
    fun onHit(event: EntityDamageByEntityEvent) {
        val damager = event.damager
        if (damager is EvokerFangs && Conclave.isFang(damager)) {
            event.isCancelled = true
            return
        }
        val keeper = Conclave.ownerOf(damager) ?: return
        val target = event.entity as? LivingEntity ?: return
        event.damage = owner.vexDamage(keeper) * owner.damageMultiplier(keeper, target)
        if (owner.has(keeper, "vex_queen")) keeper.heal(owner.param(keeper, "vexes", "queen-heal", 1.0))
    }

    @EventHandler(ignoreCancelled = true)
    fun onTrade(event: PlayerInteractEntityEvent) {
        if (event.rightClicked !is AbstractVillager || !owner.playing(event.player)) return
        event.isCancelled = true
        event.player.sendActionBar(Component.translatable("entity.minecraft.villager.no"))
    }
}
