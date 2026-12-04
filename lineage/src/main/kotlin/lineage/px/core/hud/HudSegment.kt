package lineage.px.core.hud

import net.kyori.adventure.text.Component
import org.bukkit.entity.Player

// Something that adds a piece to the action bar (combat tag, class meters).
fun interface HudSegment {
    fun render(player: Player): Component?
}
