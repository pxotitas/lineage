package lineage.px.core.projectile

import lineage.px.core.model.ModelProp
import org.bukkit.Location
import org.bukkit.entity.ItemDisplay
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.util.Vector

// A server-side projectile drawn with an item display. Unlike vanilla arrows it obeys time stop rules exactly.
class Shot(
    val owner: Player,
    var location: Location,
    var velocity: Vector,
    val display: ItemDisplay?,
    val maxAge: Int,
    val radius: Double,
    val onHit: (LivingEntity) -> Unit,
) {
    var age = 0
    var homing: LivingEntity? = null
    var homingStrength = 0.0
    var dead = false
    var trail: ((Location) -> Unit)? = null

    // Drawn with a model instead of the item display when the model is loaded.
    var prop: ModelProp? = null

    // Called with the impact point and the face's normal when the shot hits a block, or with no normal when it expires.
    var onEnd: ((Location, Vector?) -> Unit)? = null

    // How far a shot travels inside stopped time before it hangs in the air, like DIO's knives.
    var stopAfterTicksInStoppedTime = 2
    var ticksInStoppedTime = 0
}
