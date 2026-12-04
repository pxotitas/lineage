package lineage.px.classes.gyro

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult

// Gyro's steel ball. With a full Golden Rotation, it's the golden ball.
class SteelBall(private val owner: GyroClass) : Ability("steel_ball", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val golden = context.services.rotation.spend(context.player)
        SpinBall.throwBall(context, context.param("damage", 4.5), golden)
        if (golden) context.services.messages.actionBar(context.player, "classes.gyro.shout.golden")
        return CastResult.Ok
    }
}
