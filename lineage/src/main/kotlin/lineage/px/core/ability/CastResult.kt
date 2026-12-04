package lineage.px.core.ability

sealed interface CastResult {
    data object Ok : CastResult

    data object Silent : CastResult

    data class Fail(val messageKey: String) : CastResult

    data class Cooldown(val ticks: Int) : CastResult
}
