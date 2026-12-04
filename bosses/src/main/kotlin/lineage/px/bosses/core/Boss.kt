package lineage.px.bosses.core

import net.kyori.adventure.bossbar.BossBar
import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.GameMode
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.attribute.Attribute
import org.bukkit.damage.DamageSource
import org.bukkit.damage.DamageType
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Mannequin
import org.bukkit.entity.Player
import org.bukkit.util.Vector
import java.util.UUID
import kotlin.random.Random

// A boss fight in progress: the Mannequin body, its Stand, the bar, the target and who did how much damage.
class Boss(val def: BossDef, val entry: BossSettings.Entry, val body: Mannequin, val home: Location, val ctx: BossContext) {
    var stand: BossStand? = def.stand?.let { BossStand.spawn(it, body.location) }
        private set
    val bar: BossBar = BossBar.bossBar(Component.text(ctx.lang.raw(Lang.FALLBACK, "bosses.${def.id}.name") ?: def.id), 1f, def.color, BossBar.Overlay.NOTCHED_10)
    val damage = HashMap<UUID, Double>()
    val flags = HashMap<String, Any>()
    var phase = 0
        private set
    var target: Player? = null
    private val moves = def.moves()
    private val cooldowns = HashMap<String, Int>()
    private var busyUntil = 0
    private var meleeReady = 0
    private var lonely = 0
    private var age = 0
    private val viewers = HashSet<UUID>()

    val now: Int get() = Bukkit.getCurrentTick()
    val busy: Boolean get() = now < busyUntil
    val health: Double get() = body.health
    val maxHealth: Double get() = body.getAttribute(Attribute.MAX_HEALTH)?.value ?: entry.health
    val fraction: Double get() = (health / maxHealth).coerceIn(0.0, 1.0)

    fun busy(ticks: Int) {
        busyUntil = maxOf(busyUntil, now + ticks)
        body.velocity = body.velocity.setX(0).setZ(0)
    }

    fun ready(move: String): Boolean = now >= (cooldowns[move] ?: 0)

    fun cooldown(move: String, ticks: Int) {
        cooldowns[move] = now + ticks
    }

    fun nearby(radius: Double): List<Player> = around(body.location, radius)

    fun around(at: Location, radius: Double): List<Player> = at.world.getNearbyPlayers(at, radius).filter(::fair)

    fun fair(player: Player): Boolean = player.isValid && !player.isDead && player.gameMode in FIGHTERS && player.world == body.world

    fun hit(target: LivingEntity, amount: Double, type: DamageType = DamageType.MOB_ATTACK): Boolean {
        if (target.isDead) return false
        val source = DamageSource.builder(type).withCausingEntity(body).withDirectEntity(body).build()
        val before = target.health
        target.damage(amount * ctx.settings.damageMultiplier, source)
        return target.health < before || target.isDead
    }

    fun status(target: LivingEntity, status: String, ticks: Int, magnitude: Double = 0.0) =
        ctx.api.applyStatus(target, status, ticks, body, magnitude)

    fun swapStand(model: String) {
        stand?.close()
        stand = BossStand.spawn(model, body.location)
    }

    val alive: Boolean get() = body.isValid && !body.isDead

    // Telegraphs that only land if the boss is still standing when they finish.
    fun circle(center: Location, radius: Double, ticks: Int, color: Color, onDone: () -> Unit) =
        ctx.api.telegraphCircle(center, radius, ticks, color) { if (alive) onDone() }

    fun line(from: Location, direction: Vector, length: Double, ticks: Int, color: Color, onDone: () -> Unit) =
        ctx.api.telegraphLine(from, direction, length, ticks, color) { if (alive) onDone() }

    fun cone(origin: Location, direction: Vector, length: Double, degrees: Double, ticks: Int, color: Color, onDone: () -> Unit) =
        ctx.api.telegraphCone(origin, direction, length, degrees, ticks, color) { if (alive) onDone() }

    fun later(ticks: Int, action: () -> Unit) = ctx.later(ticks.toLong()) { if (alive) action() }

    fun teleport(to: Location) {
        body.teleport(to.clone().setDirection(body.location.direction))
        stand?.follow(body)
    }

    fun face(at: Location) = Steering.face(body, at)

    fun heal(amount: Double) {
        body.health = (body.health + amount).coerceAtMost(maxHealth)
    }

    fun shout(key: String, radius: Double = 48.0) {
        nearby(radius).forEach { ctx.lang.send(it, "bosses.${def.id}.shout.$key") }
    }

    fun title(key: String, radius: Double = 48.0) {
        nearby(radius).forEach { it.sendActionBar(ctx.lang.text(it, "bosses.${def.id}.shout.$key")) }
    }

    fun random(players: List<Player>): Player? = players.randomOrNull()

    fun tick(): Boolean {
        if (!body.isValid) return false
        age++
        stand?.follow(body)
        updateBar()
        if (ctx.api.isControlled(body)) return true
        updateTarget()
        if (!leash()) return false
        updatePhase()
        def.onTick(this)
        val target = target ?: return true
        if (busy) return true
        face(target.eyeLocation)
        Steering.walk(body, target.location, def.speed(this), def.reach * 0.8)
        val distance = body.location.distance(target.location)
        if (distance <= def.reach && now >= meleeReady) {
            meleeReady = now + def.meleeCooldown
            body.swingMainHand()
            hit(target, def.melee)
        }
        if (age % 10 == 0) pick(target, distance)
        return true
    }

    private fun pick(target: Player, distance: Double) {
        val options = moves.filter { phase >= it.phase && distance <= it.range && ready(it.id) }
        if (options.isEmpty()) return
        var roll = Random.nextInt(options.sumOf { it.weight })
        val move = options.first { roll -= it.weight; roll < 0 }
        cooldown(move.id, (move.cooldown * def.cooldownScale(this)).toInt())
        move.use(this, target)
    }

    private fun updateTarget() {
        val current = target
        if (current != null && fair(current) && current.location.distance(body.location) < AGGRO * 1.5) return
        target = nearby(AGGRO).minByOrNull { it.location.distanceSquared(body.location) }
    }

    private fun leash(): Boolean {
        val settings = ctx.settings
        if (body.world != home.world || body.location.distance(home) > settings.arenaRadius) {
            teleport(home)
            target = null
        }
        if (target != null) {
            lonely = 0
            return true
        }
        lonely++
        if (lonely == settings.resetSeconds * 20 && damage.isNotEmpty()) {
            body.health = maxHealth
            damage.clear()
            body.world.spawnParticle(Particle.HEART, body.location.add(0.0, 2.0, 0.0), 6, 0.4, 0.3, 0.4)
        }
        return lonely < settings.despawnMinutes * 1200
    }

    private fun updatePhase() {
        val next = def.phases.count { fraction <= it }
        if (next <= phase) return
        phase = next
        busy(20)
        body.world.playSound(body.location, Sound.ENTITY_WITHER_SPAWN, 0.8f, 1.3f)
        def.onPhase(this, phase)
    }

    private fun updateBar() {
        bar.progress(fraction.toFloat())
        if (age % 20 != 0) return
        val inside = body.world.getNearbyPlayers(body.location, BAR_RANGE).map { it.uniqueId }.toSet()
        (viewers - inside).forEach { Bukkit.getPlayer(it)?.hideBossBar(bar) }
        (inside - viewers).forEach { Bukkit.getPlayer(it)?.showBossBar(bar) }
        viewers.clear()
        viewers += inside
    }

    fun close() {
        runCatching { def.onRemove(this) }
        viewers.forEach { Bukkit.getPlayer(it)?.hideBossBar(bar) }
        viewers.clear()
        stand?.close()
        if (body.isValid) body.remove()
    }

    companion object {
        const val AGGRO = 24.0
        const val BAR_RANGE = 48.0
        private val FIGHTERS = setOf(GameMode.SURVIVAL, GameMode.ADVENTURE)
    }
}
