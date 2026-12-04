package lineage.px.core.model

import org.bukkit.Location

// A BetterModel model loose in the world (projectiles, rocks). Callers fall back to a vanilla display when spawn returns null.
class ModelProp private constructor(private val handle: Models.Handle) {
    fun move(to: Location) = handle.move(to)

    fun animate(name: String, loop: Boolean = false) = handle.animate(name, loop)

    fun remove() = handle.close()

    companion object {
        fun spawn(model: String, at: Location): ModelProp? = Models.spawn(model, at)?.let(::ModelProp)
    }
}
