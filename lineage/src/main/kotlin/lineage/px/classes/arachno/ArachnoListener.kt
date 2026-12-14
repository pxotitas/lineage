package lineage.px.classes.arachno

import org.bukkit.entity.Player
import org.bukkit.entity.Spider
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityPotionEffectEvent
import org.bukkit.event.entity.EntityTargetLivingEntityEvent
import org.bukkit.potion.PotionEffectType

// Spiders leave her alone and poison cannot take hold.
class ArachnoListener(private val owner: ArachnoClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        if (event.entity !is Spider) return
        val player = event.target as? Player ?: return
        if (owner.playing(player)) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true)
    fun onEffect(event: EntityPotionEffectEvent) {
        val player = event.entity as? Player ?: return
        if (event.newEffect?.type == PotionEffectType.POISON && owner.playing(player)) event.isCancelled = true
    }
}
