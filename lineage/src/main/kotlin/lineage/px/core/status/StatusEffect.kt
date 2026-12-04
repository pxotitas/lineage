package lineage.px.core.status

import java.util.UUID

class StatusEffect(val type: StatusType, val until: Int, val magnitude: Double, val source: UUID?)
