package lineage.px.bosses.valentine

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossBody
import lineage.px.bosses.core.Steering
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.attribute.Attribute
import org.bukkit.entity.Mannequin
import org.bukkit.persistence.PersistentDataType

// Valentines from other dimensions: weak copies that run at the nearest player and break apart on touch.
class Clones {
    private class Clone(val body: Mannequin, val until: Int)

    private val clones = mutableListOf<Clone>()

    fun spawn(boss: Boss, at: Location) {
        val spot = Steering.ground(at)
        val body = spot.world.spawn(spot, Mannequin::class.java) {
            it.persistentDataContainer.set(BossBody.KEY, PersistentDataType.STRING, "valentine_clone")
            it.isPersistent = false
            it.profile = boss.body.profile
            it.customName(boss.body.customName())
            it.isCustomNameVisible = true
            it.description = boss.body.description
            it.equipment.setChestplate(boss.body.equipment.chestplate)
            it.getAttribute(Attribute.MAX_HEALTH)?.baseValue = 30.0
            it.health = 30.0
        }
        boss.ctx.api.excludeFromXp(body)
        clones += Clone(body, boss.now + 200)
        spot.world.spawnParticle(Particle.PORTAL, spot.clone().add(0.0, 1.0, 0.0), 60, 0.4, 0.8, 0.4, 0.5)
    }

    fun tick(boss: Boss) {
        clones.removeIf { clone ->
            val body = clone.body
            if (!body.isValid || body.isDead) return@removeIf true
            if (boss.now >= clone.until) return@removeIf vanish(body).let { true }
            val target = boss.around(body.location, 24.0).minByOrNull { it.location.distanceSquared(body.location) } ?: return@removeIf false
            Steering.face(body, target.eyeLocation)
            Steering.walk(body, target.location, 0.32, 0.6)
            if (target.location.distance(body.location) > 1.4) return@removeIf false
            boss.hit(target, 6.0)
            body.world.playSound(body.location, Sound.BLOCK_GLASS_BREAK, 1.2f, 0.6f)
            vanish(body)
            true
        }
    }

    fun clear() {
        clones.forEach { vanish(it.body) }
        clones.clear()
    }

    private fun vanish(body: Mannequin) {
        if (!body.isValid) return
        body.world.spawnParticle(Particle.BLOCK, body.location.add(0.0, 1.0, 0.0), 40, 0.3, 0.6, 0.3, Material.SPONGE.createBlockData())
        body.remove()
    }
}
