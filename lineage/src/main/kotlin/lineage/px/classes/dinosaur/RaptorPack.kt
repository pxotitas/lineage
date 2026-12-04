package lineage.px.classes.dinosaur

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Sound

// Diego calls raptors from the infected: a small pack that fights by his side for a while.
class RaptorPack : Ability("raptor_pack", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val count = context.paramInt("count", 2)
        repeat(count) { i ->
            val angle = Math.PI * 2 * i / count
            Raptors.spawn(context.services.plugin, player, player.location.add(Math.cos(angle) * 1.5, 0.0, Math.sin(angle) * 1.5),
                context.param("lifetime", 20.0), context.param("raptor-damage", 3.0))
        }
        player.world.playSound(player.location, Sound.ENTITY_WOLF_GROWL, 1f, 0.6f)
        context.services.messages.actionBar(player, "classes.dinosaur.shout.pack")
        return CastResult.Ok
    }
}
