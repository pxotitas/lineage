package lineage.px.classes.ringo

import lineage.px.core.ability.Ability
import lineage.px.core.combat.Duels
import lineage.px.core.lineage.LineageClass
import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import java.util.ArrayDeque
import java.util.UUID

// Ringo Roadagain. A six-shooter and Mandom, which turns the world back exactly six seconds.
class RingoClass : LineageClass("ringo") {
    override val icon: Material = Material.CLOCK

    class Snapshot(val at: Location, val health: Double)

    private val ammo = HashMap<UUID, Int>()
    private val reloadAt = HashMap<UUID, Int>()
    private val history = HashMap<UUID, ArrayDeque<Snapshot>>()
    private val recorded = HashMap<UUID, Int>()
    private val ambushBonus = HashSet<UUID>()

    override val abilities: List<Ability> = listOf(QuickDraw(this), PreciseShot(this), Ambush(this), Duel(), Mandom(this))

    override fun listeners(): List<Listener> = listOf(DuelListener())

    fun maxAmmo(player: Player): Int = passive(player, "bullets", 6.0).toInt() + if (has(player, "seventh_bullet")) 1 else 0

    fun ammo(player: Player): Int = ammo[player.uniqueId] ?: maxAmmo(player)

    // Spends a bullet; true when it was the last one in the cylinder with the Seventh Bullet (armour-piercing).
    fun shoot(player: Player): Boolean {
        val left = ammo(player) - 1
        ammo[player.uniqueId] = left
        reloadAt[player.uniqueId] = Bukkit.getCurrentTick() + (passive(player, "reload", 1.5) * 20).toInt()
        return has(player, "seventh_bullet") && left == 0
    }

    fun armAmbush(player: Player) = ambushBonus.add(player.uniqueId)

    fun takeAmbush(player: Player): Boolean = ambushBonus.remove(player.uniqueId)

    // Where something was six seconds ago (the oldest snapshot kept).
    fun past(entity: LivingEntity): Snapshot? = history[entity.uniqueId]?.peekFirst()

    override fun onTick(player: Player) {
        val now = Bukkit.getCurrentTick()
        if (ammo(player) < maxAmmo(player) && (reloadAt[player.uniqueId] ?: 0) <= now) {
            ammo[player.uniqueId] = ammo(player) + 1
            reloadAt[player.uniqueId] = now + (passive(player, "reload", 1.5) * 20).toInt()
        }
        if (player.ticksLived % 5 != 0) return
        val range = param(player, "mandom", "radius", 20.0) + 5
        (player.getNearbyEntities(range, range, range).filterIsInstance<LivingEntity>() + player).forEach { record(it) }
        if (player.ticksLived % 20 == 0) {
            past(player)?.let { player.spawnParticle(Particle.DUST, it.at.clone().add(0.0, 1.0, 0.0), 6, 0.2, 0.5, 0.2, 0.0, Particle.DustOptions(Color.fromRGB(200, 170, 255), 1f)) }
        }
        Duels.of(player)?.let { duel ->
            val other = Bukkit.getEntity(duel.other(player.uniqueId))
            if (other == null || other.world != player.world || other.location.distance(player.location) > passive(player, "duel-break", 30.0)) {
                Duels.end(duel)
                context.services.messages.actionBar(player, "classes.ringo.duel-broken")
            }
        }
    }

    // One snapshot per entity every 5 ticks, even with several Ringos around; stale histories are dropped.
    private fun record(entity: LivingEntity) {
        val now = Bukkit.getCurrentTick()
        if ((recorded[entity.uniqueId] ?: Int.MIN_VALUE) > now - 5) return
        recorded[entity.uniqueId] = now
        val queue = history.getOrPut(entity.uniqueId) { ArrayDeque() }
        queue.addLast(Snapshot(entity.location, entity.health))
        while (queue.size > HISTORY) queue.removeFirst()
        if (now % 200 == 0) {
            recorded.entries.removeIf { (id, tick) -> (tick < now - 200).also { stale -> if (stale) history.remove(id) } }
        }
    }

    override fun hud(player: Player): Component? =
        context.services.messages.text(player, "classes.ringo.hud", "ammo" to ammo(player).toString(), "max" to maxAmmo(player).toString())

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.ringo.shout.kill")
    }

    override fun onQuit(player: Player) {
        ammo.remove(player.uniqueId)
        reloadAt.remove(player.uniqueId)
        ambushBonus.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        const val HISTORY = 24
    }
}
