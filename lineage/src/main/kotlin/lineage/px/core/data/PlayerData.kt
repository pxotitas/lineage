package lineage.px.core.data

import lineage.px.core.binds.BindAction
import lineage.px.core.binds.Trigger

class PlayerData(
    var lineageId: String? = null,
    var level: Int = 1,
    var xp: Int = 0,
    var prestige: Int = 0,
    val ranks: MutableMap<String, Int> = HashMap(),
    val binds: MutableMap<BindAction, Trigger> = HashMap(),
    var locale: String? = null,
    val unlocks: MutableSet<String> = HashSet(),
    val snapshots: MutableMap<String, ClassSnapshot> = HashMap(),
    var combatMode: Boolean = false,
) {
    fun trigger(action: BindAction): Trigger = binds[action] ?: action.defaultTrigger

    fun action(trigger: Trigger): BindAction? = BindAction.entries.firstOrNull { trigger(it) == trigger }
}
