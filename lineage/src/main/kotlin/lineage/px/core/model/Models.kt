package lineage.px.core.model

import kr.toxicity.model.api.BetterModel
import kr.toxicity.model.api.animation.AnimationIterator
import kr.toxicity.model.api.animation.AnimationModifier
import kr.toxicity.model.api.bukkit.platform.BukkitAdapter
import kr.toxicity.model.api.tracker.DummyTracker
import org.bukkit.Bukkit
import org.bukkit.Location

// The only file that touches BetterModel's API. Everything else asks for a Handle and works without the plugin.
object Models {
    class Handle internal constructor(private val tracker: DummyTracker) {
        fun move(to: Location) = tracker.location(BukkitAdapter.adapt(to))

        fun animate(name: String, loop: Boolean = false): Boolean =
            tracker.animate(name, AnimationModifier.builder().type(if (loop) AnimationIterator.Type.LOOP else AnimationIterator.Type.PLAY_ONCE).build())

        fun stop(name: String) {
            tracker.stopAnimation(name)
        }

        fun close() = tracker.close()
    }

    val available: Boolean get() = Bukkit.getPluginManager().isPluginEnabled("BetterModel")

    fun exists(name: String): Boolean = available && BetterModel.modelOrNull(name) != null

    fun spawn(name: String, at: Location): Handle? {
        if (!available) return null
        val renderer = BetterModel.modelOrNull(name) ?: return null
        return Handle(renderer.create(BukkitAdapter.adapt(at)))
    }
}
