package lineage.px.classes.killer_queen

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Sound
import org.bukkit.attribute.Attribute
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.scheduler.BukkitTask
import java.util.UUID

// Bites the Dust: for a while, whoever hurts Kira is marked. When it ends (or he presses again), time loops back:
// Kira returns to where he stood with the health he had, and every marked enemy explodes.
// Another One Bites the Dust (keystone): they explode twice.
class BitesTheDust(private val owner: KillerQueenClass) : Ability("bites_the_dust", AbilitySlot.ULTIMATE) {
    class Loop(val at: Location, val health: Double, val marked: MutableSet<UUID>, val context: CastContext) {
        var task: BukkitTask? = null
    }

    override fun ignoresCooldown(context: CastContext): Boolean = context.player.uniqueId in owner.dusted

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.dusted[player.uniqueId]?.let {
            release(player, it)
            return CastResult.Silent
        }
        val loop = Loop(player.location, player.health, HashSet(), context)
        owner.dusted[player.uniqueId] = loop
        loop.task = context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (owner.dusted[player.uniqueId] === loop) release(player, loop)
        }, context.ticks("duration", 10.0).toLong())
        context.services.stands.show(player, KillerQueenClass.STAND, 40, StandFollower.Anchor.SHOULDER, "summon")
        player.world.playSound(player.location, Sound.BLOCK_BELL_USE, 1f, 0.5f)
        context.services.messages.actionBar(player, "classes.killer_queen.shout.bites")
        return CastResult.Ok
    }

    private fun release(player: Player, loop: Loop) {
        owner.dusted.remove(player.uniqueId)
        loop.task?.cancel()
        if (!player.isOnline || player.isDead) return
        val context = loop.context
        if (loop.at.world == player.world) player.teleport(loop.at)
        player.health = loop.health.coerceIn(1.0, player.getAttribute(Attribute.MAX_HEALTH)?.value ?: 20.0)
        val radius = context.param("radius", 3.0)
        val damage = context.param("damage", 8.0)
        val targets = loop.marked.mapNotNull { Bukkit.getEntity(it) as? LivingEntity }.filter { it.isValid && !it.isDead }
        targets.forEach { owner.explode(player, it.location.add(0.0, 1.0, 0.0), radius, damage) }
        if (context.has("another_one")) {
            context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
                targets.filter { it.isValid && !it.isDead }.forEach { owner.explode(player, it.location.add(0.0, 1.0, 0.0), radius, damage / 2) }
            }, 20L)
        }
        player.world.playSound(player.location, Sound.BLOCK_BELL_RESONATE, 1f, 1.5f)
        context.services.messages.actionBar(player, "classes.killer_queen.shout.loop")
    }
}
