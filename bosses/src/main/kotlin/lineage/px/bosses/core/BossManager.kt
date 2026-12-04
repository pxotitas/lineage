package lineage.px.bosses.core

import org.bukkit.Location
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.event.world.EntitiesLoadEvent
import java.util.UUID

// Every boss alive: spawning, the per-tick brain, damage bookkeeping and the death payout.
class BossManager(private val ctx: BossContext, val defs: Map<String, BossDef>) : Listener {
    private val bosses = HashMap<UUID, Boss>()
    private val rewards = Rewards(ctx)

    val alive: Collection<Boss> get() = bosses.values

    init {
        ctx.plugin.server.scheduler.runTaskTimer(ctx.plugin, Runnable { tick() }, 1L, 1L)
    }

    fun of(id: UUID): Boss? = bosses[id]

    fun spawn(def: BossDef, at: Location): Boss? {
        val entry = ctx.settings.bosses[def.id] ?: return null
        val spot = Steering.ground(at)
        val players = spot.world.getNearbyPlayers(spot, 32.0).size.coerceAtLeast(1)
        val health = entry.health * (1 + ctx.settings.healthPerExtraPlayer * (players - 1))
        val name = ctx.lang.render(Lang.FALLBACK, "bosses.${def.id}.name")
        val title = ctx.lang.render(Lang.FALLBACK, "bosses.${def.id}.title")
        val body = BossBody.spawn(spot, def, entry, name, title, health)
        ctx.api.excludeFromXp(body)
        val boss = Boss(def, entry, body, spot, ctx)
        bosses[body.uniqueId] = boss
        def.onSpawn(boss)
        return boss
    }

    fun remove(boss: Boss) {
        bosses.remove(boss.body.uniqueId)
        boss.close()
    }

    fun clear() = bosses.values.toList().forEach(::remove)

    private fun tick() {
        bosses.values.toList().forEach { boss ->
            val alive = runCatching { boss.tick() }.onFailure { ctx.plugin.logger.warning("boss ${boss.def.id}: ${it.message}") }.getOrDefault(true)
            if (!alive) remove(boss)
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onHurt(event: EntityDamageEvent) {
        val boss = bosses[event.entity.uniqueId] ?: return
        val attacker = attacker(event)
        boss.def.onHurt(boss, event, attacker)
        if (event.isCancelled) return
        if (boss.health - event.finalDamage <= 0 && boss.def.onLethal(boss, event)) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    fun onDealt(event: EntityDamageEvent) {
        val boss = bosses[event.entity.uniqueId] ?: return
        val attacker = attacker(event) ?: return
        boss.damage.merge(attacker.uniqueId, event.finalDamage.coerceAtMost(boss.health), Double::plus)
        if (boss.target == null) boss.target = attacker
    }

    @EventHandler
    fun onDeath(event: EntityDeathEvent) {
        val boss = bosses[event.entity.uniqueId] ?: return
        event.drops.clear()
        event.droppedExp = 0
        boss.def.onDeath(boss)
        boss.nearby(Boss.BAR_RANGE * 2).forEach { ctx.lang.send(it, "bosses.defeated", "boss" to ctx.lang.plain(it, "bosses.${boss.def.id}.name")) }
        rewards.give(boss)
        remove(boss)
    }

    @EventHandler
    fun onLoad(event: EntitiesLoadEvent) {
        event.entities.filter { BossBody.idOf(it) != null && it.uniqueId !in bosses }.forEach { it.remove() }
    }

    private fun attacker(event: EntityDamageEvent): Player? {
        val source = event.damageSource.causingEntity ?: event.damageSource.directEntity
        return source as? Player ?: (source as? Projectile)?.shooter as? Player
    }
}
