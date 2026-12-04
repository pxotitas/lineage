package lineage.px.core.mount

import org.bukkit.entity.Horse

// A class's horse: its look and base numbers. MountStats carries the tree-adjusted numbers for one summon.
class MountSpec(val id: String, val color: Horse.Color, val style: Horse.Style, val nameKey: String)

class MountStats(val speed: Double, val jump: Double, val health: Double, val respawnSeconds: Double)
