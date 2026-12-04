package lineage.px.bosses.core

import kr.toxicity.model.api.BetterModel
import kr.toxicity.model.api.animation.AnimationIterator
import kr.toxicity.model.api.animation.AnimationModifier
import kr.toxicity.model.api.bukkit.platform.BukkitAdapter
import kr.toxicity.model.api.tracker.DummyTracker
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.LivingEntity
import org.bukkit.util.Vector

// The boss's Stand, floating over its shoulder or stepping in front to strike. Nothing happens without BetterModel.
class BossStand private constructor(private val tracker: DummyTracker) {
    private var frontUntil = 0

    fun follow(owner: LivingEntity) {
        val base = owner.location
        val direction = base.direction.setY(0).normalize()
        val side = direction.clone().crossProduct(Vector(0, 1, 0)).normalize()
        val at = if (Bukkit.getCurrentTick() < frontUntil) base.clone().add(direction.multiply(1.2)).add(0.0, 0.1, 0.0)
        else base.clone().add(direction.multiply(-0.7)).add(side.multiply(-0.6)).add(0.0, 0.5, 0.0)
        tracker.location(BukkitAdapter.adapt(at.setDirection(base.direction)))
    }

    fun place(at: Location) = tracker.location(BukkitAdapter.adapt(at))

    fun front(ticks: Int, animation: String? = null, loop: Boolean = false) {
        frontUntil = Bukkit.getCurrentTick() + ticks
        animation?.let { animate(it, loop) }
    }

    fun animate(name: String, loop: Boolean = false): Boolean =
        tracker.animate(name, AnimationModifier.builder().type(if (loop) AnimationIterator.Type.LOOP else AnimationIterator.Type.PLAY_ONCE).build())

    fun stop(name: String) {
        tracker.stopAnimation(name)
    }

    fun close() = tracker.close()

    companion object {
        fun spawn(model: String, at: Location): BossStand? {
            if (!Bukkit.getPluginManager().isPluginEnabled("BetterModel")) return null
            val renderer = BetterModel.modelOrNull(model) ?: return null
            return BossStand(renderer.create(BukkitAdapter.adapt(at)))
        }
    }
}
