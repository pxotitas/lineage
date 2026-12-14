package lineage.px.bosses.diego

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Lang
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Sound
import org.bukkit.attribute.Attribute
import org.bukkit.entity.Entity
import org.bukkit.entity.Player
import org.bukkit.entity.Husk

// Three raptors for twelve seconds: they bite for 3 and die like any mob.
class Brood : Move("brood", 400, range = 20.0, phase = 1) {
    override fun use(boss: Boss, target: Player) {
        boss.busy(24)
        boss.shout("brood", 24.0)
        boss.body.world.playSound(boss.body.location, Sound.ENTITY_RAVAGER_ROAR, 1.2f, 1.2f)
        val spawned = List(3) { i ->
            val angle = Math.PI * 2 * i / 3
            val at = Steering.ground(boss.body.location.add(Math.cos(angle) * 2.0, 0.0, Math.sin(angle) * 2.0))
            at.world.spawn(at, Husk::class.java) { raptor ->
                raptor.isPersistent = false
                raptor.setCanPickupItems(false)
                raptor.lootTable = null
                raptor.customName(boss.ctx.lang.render(Lang.FALLBACK, "bosses.diego.raptor"))
                raptor.isCustomNameVisible = true
                raptor.getAttribute(Attribute.ATTACK_DAMAGE)?.baseValue = 3.0
                raptor.getAttribute(Attribute.MOVEMENT_SPEED)?.baseValue = 0.34
                raptor.getAttribute(Attribute.MAX_HEALTH)?.baseValue = 14.0
                raptor.health = 14.0
                raptor.target = target
            }.also { boss.ctx.api.excludeFromXp(it) }
        }
        @Suppress("UNCHECKED_CAST")
        val all = boss.flags.getOrPut(KEY) { ArrayList<Entity>() } as MutableList<Entity>
        all += spawned
        boss.later(240) { clear(boss) }
    }

    companion object {
        const val KEY = "raptors"

        fun clear(boss: Boss) {
            (boss.flags.remove(KEY) as? List<*>)?.forEach { (it as? Entity)?.remove() }
        }
    }
}
