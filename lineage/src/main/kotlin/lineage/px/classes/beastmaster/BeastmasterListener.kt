package lineage.px.classes.beastmaster

import lineage.px.classes.common.Pack
import lineage.px.core.lineage.Summons
import org.bukkit.Particle
import org.bukkit.entity.AbstractHorse
import org.bukkit.entity.Wolf
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.event.player.PlayerInteractEntityEvent

// Tamer (wild horses tame on the first touch), Wolfpack (bites heal her) and Savanna Queen (prey deaths).
class BeastmasterListener(private val owner: BeastmasterClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTouch(event: PlayerInteractEntityEvent) {
        val horse = event.rightClicked as? AbstractHorse ?: return
        if (horse.isTamed || Summons.isSummon(horse) || !owner.playing(event.player)) return
        horse.isTamed = true
        horse.owner = event.player
        horse.world.spawnParticle(Particle.HEART, horse.location.add(0.0, horse.height, 0.0), 5, 0.4, 0.3, 0.4, 0.0)
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    fun onBite(event: EntityDamageByEntityEvent) {
        val wolf = event.damager as? Wolf ?: return
        val player = Pack.ownerOf(wolf) ?: return
        if (owner.playing(player) && owner.has(player, "wolfpack")) player.heal(owner.param(player, "call_herd", "bite-heal", 1.0))
    }

    @EventHandler
    fun onDeath(event: EntityDeathEvent) = owner.preyDied(event.entity)
}
