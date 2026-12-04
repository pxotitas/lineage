package lineage.px.core.lineage

import lineage.px.core.Services
import lineage.px.core.data.PlayerDataStore
import lineage.px.core.tree.TreeService

class ClassContext(val services: Services, val tree: TreeService, val params: ParamStore, val data: PlayerDataStore)
