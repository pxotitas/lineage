package lineage.px.classes.purple_haze

import lineage.px.core.Services
import lineage.px.core.combat.DamageKind
import lineage.px.core.status.StatusType
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.scheduler.BukkitTask
import java.util.UUID

// Virus charges on any living thing. Each second they eat health; every few seconds one charge fades.
// The virus hurts Fugo too: there is no owner check on who can catch it.
class Virus(private val services: Services) {
    class Infection(var charges: Int, var source: UUID, var perCharge: Double, var fadeAt: Int, var antiHeal: Boolean)

    private val infected = HashMap<UUID, Infection>()
    private var task: BukkitTask? = null

    fun charges(entity: LivingEntity): Int = infected[entity.uniqueId]?.charges ?: 0

    fun infect(source: Player, target: LivingEntity, amount: Int, perCharge: Double, max: Int, antiHeal: Boolean) {
        val now = Bukkit.getCurrentTick()
        val infection = infected.getOrPut(target.uniqueId) { Infection(0, source.uniqueId, perCharge, now + FADE, antiHeal) }
        infection.charges = (infection.charges + amount).coerceAtMost(max)
        infection.source = source.uniqueId
        infection.perCharge = perCharge
        infection.antiHeal = infection.antiHeal || antiHeal
        if (task == null) task = Bukkit.getScheduler().runTaskTimer(services.plugin, Runnable { tick() }, 20L, 20L)
    }

    fun cure(target: LivingEntity) {
        infected.remove(target.uniqueId)
    }

    private fun tick() {
        val now = Bukkit.getCurrentTick()
        infected.entries.removeIf { (id, infection) ->
            val target = Bukkit.getEntity(id) as? LivingEntity
            if (target == null || target.isDead || !target.isValid) return@removeIf true
            val damage = infection.charges * infection.perCharge
            val source = Bukkit.getPlayer(infection.source)
            if (source == null || source == target) target.damage(damage) else services.damage.deal(source, target, damage, DamageKind.MAGIC, ignoreInvulnerability = true)
            if (infection.antiHeal) services.status.apply(target, StatusType.ANTI_HEAL, 25, source)
            target.world.spawnParticle(Particle.DUST, target.location.add(0.0, target.height / 2, 0.0), 4 + infection.charges, 0.3, 0.4, 0.3, 0.0,
                Particle.DustOptions(Color.fromRGB(150, 60, 200), 1.0f))
            if (now >= infection.fadeAt) {
                infection.charges--
                infection.fadeAt = now + FADE
            }
            infection.charges <= 0
        }
        if (infected.isEmpty()) {
            task?.cancel()
            task = null
        }
    }

    private companion object {
        const val FADE = 50
    }
}
