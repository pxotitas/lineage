package lineage.px.classes.gold_experience_requiem

import lineage.px.core.Services
import lineage.px.core.status.StatusType
import org.bukkit.Bukkit
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.entity.EntityRegainHealthEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Who is caught in Return to Zero. They can't heal, and the first time they should die they don't:
// they are stuck crawling and blind for a while, then die for real.
class ZeroLoop(private val services: () -> Services) : Listener {
    private class Caught(val source: UUID, val until: Int, val loopTicks: Int)

    private val caught = HashMap<UUID, Caught>()
    private val looping = HashSet<UUID>()

    fun catch(target: LivingEntity, source: UUID, ticks: Int, loopTicks: Int) {
        caught[target.uniqueId] = Caught(source, Bukkit.getCurrentTick() + ticks, loopTicks)
    }

    private fun active(id: UUID): Caught? {
        val entry = caught[id] ?: return null
        if (entry.until > Bukkit.getCurrentTick()) return entry
        caught.remove(id)
        return null
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    fun onHeal(event: EntityRegainHealthEvent) {
        if (active(event.entity.uniqueId) != null) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    fun onLethal(event: EntityDamageEvent) {
        val target = event.entity as? LivingEntity ?: return
        if (target.uniqueId in looping) {
            event.isCancelled = true
            return
        }
        val entry = active(target.uniqueId) ?: return
        if (target.health - event.finalDamage > 0) return
        event.isCancelled = true
        caught.remove(target.uniqueId)
        looping += target.uniqueId
        target.health = 1.0
        val ticks = entry.loopTicks
        services().status.apply(target, StatusType.SLOW, ticks, Bukkit.getEntity(entry.source), 0.85)
        target.addPotionEffect(PotionEffect(PotionEffectType.BLINDNESS, ticks, 0, false, false, false))
        target.world.playSound(target.location, Sound.BLOCK_BELL_RESONATE, 1f, 0.5f)
        services().vfx.particles.animate(ticks) { _ ->
            if (target.isValid) target.world.spawnParticle(Particle.SCULK_SOUL, target.location.add(0.0, 1.0, 0.0), 1, 0.3, 0.4, 0.3, 0.01)
        }
        services().plugin.server.scheduler.runTaskLater(services().plugin, Runnable {
            looping -= target.uniqueId
            if (target.isValid && !target.isDead) target.health = 0.0
        }, ticks.toLong())
    }
}
