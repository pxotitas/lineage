package lineage.px.classes.herobrine

import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDeathEvent

// Fear's Debt: when a Haunted target dies, the Apparition is ready again and he mends a little.
class HerobrineListener(private val owner: HerobrineClass) : Listener {
    @EventHandler(priority = EventPriority.MONITOR)
    fun onDeath(event: EntityDeathEvent) {
        val victim = event.entity
        owner.playing().filter { owner.has(it, "fear_debt") && owner.isHaunted(it, victim) }.forEach {
            owner.context.services.cooldowns.start(it.uniqueId, "apparition", 0)
            it.heal(owner.param(it, "apparition", "debt-heal", 3.0))
            it.world.spawnParticle(org.bukkit.Particle.SOUL, it.location.add(0.0, 1.0, 0.0), 12, 0.3, 0.6, 0.3, 0.02)
        }
    }
}
