package lineage.px.core.tree

sealed interface Modifier {
    // `add` per rank on an ability number, and/or `percent` per rank applied after the adds.
    data class AbilityParam(val ability: String, val param: String, val add: Double, val percent: Double) : Modifier

    data class Stat(val kind: StatKind, val add: Double) : Modifier

    companion object {
        fun parse(map: Map<*, *>, problems: MutableList<String>, where: String): Modifier? {
            val stat = map["stat"]?.toString()
            if (stat != null) {
                val kind = StatKind.byKey(stat) ?: run { problems += "$where: unknown stat $stat"; return null }
                return Stat(kind, (map["add"] as? Number)?.toDouble() ?: 0.0)
            }
            val ability = map["ability"]?.toString() ?: run { problems += "$where: modifier without ability or stat"; return null }
            val param = map["param"]?.toString() ?: run { problems += "$where: modifier without param"; return null }
            val add = (map["add"] as? Number)?.toDouble() ?: 0.0
            val percent = (map["percent"] as? Number)?.toDouble() ?: 0.0
            if (add == 0.0 && percent == 0.0) problems += "$where: modifier on $ability.$param changes nothing"
            return AbilityParam(ability, param, add, percent)
        }
    }
}
