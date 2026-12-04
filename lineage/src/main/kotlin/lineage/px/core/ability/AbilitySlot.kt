package lineage.px.core.ability

enum class AbilitySlot(val key: String) {
    PRIMARY_1("primary_1"),
    PRIMARY_2("primary_2"),
    PRIMARY_3("primary_3"),
    UTILITY("utility"),
    ULTIMATE("ultimate"),
    FORM("form");

    companion object {
        fun byKey(key: String): AbilitySlot? = entries.firstOrNull { it.key == key }
    }
}
