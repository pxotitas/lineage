package lineage.px.core.ability

abstract class Ability(val id: String, val slot: AbilitySlot) {
    open fun check(context: CastContext): CastResult = CastResult.Ok

    // Lets a second press act while the ability is still running (e.g. resuming time early).
    open fun ignoresCooldown(context: CastContext): Boolean = false

    abstract fun cast(context: CastContext): CastResult

    open fun cooldownTicks(context: CastContext): Int = (context.param("cooldown", 5.0) * 20).toInt()
}
