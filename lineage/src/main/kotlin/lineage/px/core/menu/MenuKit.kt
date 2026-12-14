package lineage.px.core.menu

import lineage.px.core.binds.CombatMode
import lineage.px.core.data.PlayerDataStore
import lineage.px.core.lineage.ClassRegistry
import lineage.px.core.lineage.ClassService
import lineage.px.core.lineage.ClassSwitcher
import lineage.px.core.locale.Messages
import lineage.px.core.tree.TreeService

// Everything the menus need, so each menu only takes this and the viewer.
class MenuKit(
    val messages: Messages,
    val data: PlayerDataStore,
    val registry: ClassRegistry,
    val classes: ClassService,
    val switcher: ClassSwitcher,
    val tree: TreeService,
    val combat: CombatMode,
    val needed: (Int) -> Int,
)
