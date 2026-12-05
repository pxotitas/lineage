package lineage.px.core.timestop

import lineage.px.core.status.StatusManager
import lineage.px.core.status.StatusType
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.damage.DamageSource
import org.bukkit.damage.DamageType
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.plugin.Plugin
import org.bukkit.util.Vector
import java.util.UUID

// Stopped time. Everything inside a zone freezes in place; hits on frozen targets are stored and land when time resumes.
class TimeStopEngine(private val plugin: Plugin, private val status: StatusManager) {
    private val zones = ArrayList<TimeStopZone>()
    private val savedVelocity = HashMap<UUID, Vector>()
    private var nextId = 0

    // How many ticks a player can still move inside someone else's stopped time (other time stoppers); wired by the plugin.
    var resistance: (Player) -> Int = { 0 }

    init {
        plugin.server.scheduler.runTaskTimer(plugin, Runnable { tick() }, 1L, 1L)
    }

    fun start(owner: Player, radius: Double, ticks: Int): TimeStopZone {
        zones.find { it.owner == owner }?.let(::end)
        val zone = TimeStopZone(nextId++, owner, radius, Bukkit.getCurrentTick() + ticks)
        zones += zone
        return zone
    }

    fun zoneOf(owner: Player): TimeStopZone? = zones.firstOrNull { it.owner == owner }

    fun active(): List<TimeStopZone> = zones

    fun frozenAt(at: Location): Boolean = zones.any { it.contains(at) }

    fun isFrozen(entity: Entity): Boolean = zones.any { entity.uniqueId in it.frozen }

    fun stop(owner: Player) {
        zoneOf(owner)?.let(::end)
    }

    // A hit on a frozen target waits for time to resume.
    fun store(target: Entity, source: UUID, amount: Double): Boolean {
        val zone = zones.firstOrNull { target.uniqueId in it.frozen } ?: return false
        zone.pending.getOrPut(target.uniqueId) { mutableListOf() } += source to amount
        return true
    }

    fun clear() = zones.toList().forEach(::end)

    // Lets go of an entity that is leaving the world (quit, chunk unload) so it isn't saved floating.
    fun release(entity: Entity) {
        if (zones.count { it.frozen.remove(entity.uniqueId) } == 0) return
        entity.setGravity(true)
        savedVelocity.remove(entity.uniqueId)
        if (entity is LivingEntity) status.clear(entity, StatusType.TIME_STOP)
    }

    private fun tick() {
        val now = Bukkit.getCurrentTick()
        zones.toList().forEach { zone ->
            if (!zone.owner.isOnline || zone.owner.isDead || zone.until <= now) {
                end(zone)
                return@forEach
            }
            val reach = zone.radius
            zone.owner.getNearbyEntities(reach, reach, reach).forEach { entity ->
                if (!zone.contains(entity.location) || entity == zone.owner || entity == zone.owner.vehicle) return@forEach
                if (entity is Player && resists(zone, entity)) return@forEach
                freeze(zone, entity)
            }
        }
    }

    private fun resists(zone: TimeStopZone, player: Player): Boolean {
        val left = zone.resisting.getOrPut(player.uniqueId) { resistance(player) }
        if (left <= 0) return false
        zone.resisting[player.uniqueId] = left - 1
        return true
    }

    private fun freeze(zone: TimeStopZone, entity: Entity) {
        if (zone.frozen.add(entity.uniqueId)) {
            savedVelocity[entity.uniqueId] = entity.velocity.clone()
            entity.setGravity(false)
        }
        entity.velocity = Vector()
        if (entity is LivingEntity) status.apply(entity, StatusType.TIME_STOP, 3, zone.owner)
        if (entity is Projectile) entity.velocity = Vector()
    }

    private fun end(zone: TimeStopZone) {
        zones.remove(zone)
        zone.frozen.forEach { id ->
            val entity = Bukkit.getEntity(id) ?: return@forEach
            if (zones.any { id in it.frozen }) return@forEach
            entity.setGravity(true)
            savedVelocity.remove(id)?.let { entity.velocity = it }
            if (entity is LivingEntity) status.clear(entity, StatusType.TIME_STOP)
        }
        zone.pending.forEach { (id, hits) ->
            val target = Bukkit.getEntity(id) as? LivingEntity ?: return@forEach
            hits.forEach { (sourceId, amount) ->
                val source = Bukkit.getEntity(sourceId)
                val damage = DamageSource.builder(DamageType.PLAYER_ATTACK).apply { if (source != null) withCausingEntity(source).withDirectEntity(source) }.build()
                target.noDamageTicks = 0
                target.damage(amount, damage)
            }
        }
    }
}
