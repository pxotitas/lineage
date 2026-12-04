package lineage.px.classes.gold_experience

import lineage.px.core.Services
import lineage.px.core.combat.Allies
import lineage.px.core.combat.DamageKind
import lineage.px.core.lineage.Summons
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.EntityType
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import java.util.UUID

// Creatures Gold Experience brings to life. They can't be hurt: whoever hits one takes the damage instead.
class LifeCreatures(private val services: () -> Services) : Listener {
    private class Life(val owner: UUID, val reflect: Double, val lifesteal: Double)

    private val alive = HashMap<UUID, Life>()

    fun spawn(owner: Player, at: Location, type: EntityType, ticks: Int, reflect: Double, lifesteal: Double): LivingEntity? {
        val entity = at.world.spawnEntity(at, type) as? LivingEntity ?: return null
        Summons.mark(entity)
        entity.isPersistent = false
        entity.removeWhenFarAway = true
        alive[entity.uniqueId] = Life(owner.uniqueId, reflect, lifesteal)
        at.world.spawnParticle(Particle.HAPPY_VILLAGER, at.clone().add(0.0, 0.5, 0.0), 15, 0.4, 0.4, 0.4, 0.0)
        at.world.playSound(at, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 1f, 1.6f)
        services().plugin.server.scheduler.runTaskLater(services().plugin, Runnable {
            alive.remove(entity.uniqueId)
            if (entity.isValid) {
                entity.world.spawnParticle(Particle.FALLING_SPORE_BLOSSOM, entity.location, 10, 0.3, 0.3, 0.3, 0.0)
                entity.remove()
            }
        }, ticks.toLong())
        return entity
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onHurt(event: EntityDamageEvent) {
        if (event.entity.uniqueId !in alive) return
        event.isCancelled = true
        if (event !is EntityDamageByEntityEvent) return
        val life = alive[event.entity.uniqueId] ?: return
        val owner = Bukkit.getPlayer(life.owner) ?: return
        val attacker = event.damager as? LivingEntity ?: ((event.damager as? Projectile)?.shooter as? LivingEntity) ?: return
        if (attacker == owner || Allies.allied(owner, attacker)) return
        val amount = event.damage * life.reflect
        if (services().damage.deal(owner, attacker, amount, DamageKind.MAGIC, ignoreInvulnerability = true) && life.lifesteal > 0) {
            owner.heal(amount * life.lifesteal)
        }
        attacker.world.spawnParticle(Particle.CRIT, attacker.location.add(0.0, attacker.height / 2, 0.0), 10, 0.3, 0.4, 0.3, 0.1)
    }
}
