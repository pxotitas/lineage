package lineage.px.bosses.core

import org.bukkit.GameMode
import org.bukkit.Location
import org.bukkit.World
import org.bukkit.entity.Player
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

// Every few minutes each boss gets a roll near a player standing in its biome, at its time of day.
class NaturalSpawner(private val ctx: BossContext, private val manager: BossManager) {
    init {
        val period = ctx.settings.checkMinutes.coerceAtLeast(1) * 1200L
        ctx.plugin.server.scheduler.runTaskTimer(ctx.plugin, Runnable { check() }, period, period)
    }

    private fun check() {
        val settings = ctx.settings
        for (def in manager.defs.values.shuffled()) {
            if (manager.alive.size >= settings.maxAlive) return
            if (manager.alive.any { it.def == def }) continue
            val entry = settings.bosses[def.id]?.takeIf { it.enabled } ?: continue
            val player = ctx.plugin.server.onlinePlayers.filter { fits(it, entry) }.shuffled().firstOrNull() ?: continue
            if (Random.nextDouble() > entry.chance) continue
            val boss = manager.spawn(def, around(player.location, settings.minDistance, settings.maxDistance)) ?: continue
            boss.nearby(200.0).forEach {
                ctx.lang.send(it, "bosses.spawned", "boss" to ctx.lang.text(it, "bosses.${def.id}.name"), "player" to player.name)
            }
        }
    }

    private fun fits(player: Player, entry: BossSettings.Entry): Boolean {
        if (player.gameMode != GameMode.SURVIVAL || player.world.environment != World.Environment.NORMAL) return false
        val biome = player.location.block.biome.key().value()
        if (entry.biomes.isNotEmpty() && biome !in entry.biomes) return false
        val night = player.world.time in 13000..23000
        return when (entry.time) {
            "night" -> night
            "day" -> !night
            "rain" -> player.world.hasStorm()
            else -> true
        }
    }

    private fun around(at: Location, min: Double, max: Double): Location {
        val angle = Random.nextDouble(0.0, Math.PI * 2)
        val distance = Random.nextDouble(min, max)
        return at.clone().add(cos(angle) * distance, 0.0, sin(angle) * distance)
    }
}
