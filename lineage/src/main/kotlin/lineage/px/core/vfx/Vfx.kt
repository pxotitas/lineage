package lineage.px.core.vfx

import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.plugin.Plugin
import org.bukkit.scheduler.BukkitTask

// Particles with a per-tick budget, so a crowded fight can't flood clients.
class Vfx(private val plugin: Plugin, private val budgetPerTick: () -> Int) {
    private var tick = -1
    private var spent = 0

    fun draw(points: Collection<Location>, particle: Particle, data: Any? = null, spread: Double = 0.0, speed: Double = 0.0) {
        if (!take(points.size)) return
        points.forEach { it.world.spawnParticle(particle, it, 1, spread, spread, spread, speed, data) }
    }

    fun dust(points: Collection<Location>, color: Color, size: Float = 1f) =
        draw(points, Particle.DUST, Particle.DustOptions(color, size))

    fun burst(at: Location, particle: Particle, count: Int, spread: Double, speed: Double = 0.0, data: Any? = null) {
        if (!take(count)) return
        at.world.spawnParticle(particle, at, count, spread, spread, spread, speed, data)
    }

    // Runs `frame` once per tick for `ticks` ticks with progress from 0 to 1.
    fun animate(ticks: Int, frame: (Double) -> Unit): BukkitTask {
        var age = 0
        lateinit var task: BukkitTask
        task = plugin.server.scheduler.runTaskTimer(plugin, Runnable {
            if (age >= ticks) {
                task.cancel()
                return@Runnable
            }
            frame(if (ticks <= 1) 1.0 else age.toDouble() / (ticks - 1))
            age++
        }, 0L, 1L)
        return task
    }

    private fun take(amount: Int): Boolean {
        val now = Bukkit.getCurrentTick()
        if (now != tick) {
            tick = now
            spent = 0
        }
        if (spent + amount > budgetPerTick()) return false
        spent += amount
        return true
    }
}
