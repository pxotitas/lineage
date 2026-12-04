package lineage.px.classes.dinosaur

import org.bukkit.Bukkit
import org.bukkit.Particle
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDeathEvent

// An infected creature that dies before the infection fades rises again as one of Diego's raptors.
class InfectionListener(private val owner: DinosaurClass) : Listener {
    @EventHandler
    fun onDeath(event: EntityDeathEvent) {
        val (ownerId, until) = owner.infected.remove(event.entity.uniqueId) ?: return
        if (until < Bukkit.getCurrentTick()) return
        val player = Bukkit.getPlayer(ownerId) ?: return
        if (Raptors.of(player).size >= owner.passive(player, "max-raptors", 4.0).toInt()) return
        val at = event.entity.location
        at.world.spawnParticle(Particle.BLOCK, at.clone().add(0.0, 0.5, 0.0), 20, 0.3, 0.3, 0.3, 0.0, org.bukkit.Material.MOSS_BLOCK.createBlockData())
        Raptors.spawn(owner.context.services.plugin, player, at, owner.param(player, "raptor_pack", "lifetime", 20.0), owner.param(player, "raptor_pack", "raptor-damage", 3.0))
    }
}
