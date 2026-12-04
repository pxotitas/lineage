package lineage.px.classes.echoes

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.Sound

// "ACT 3 FREEZE!" on everything around Koichi. Earlier Acts can only manage the slow part.
class FreezeField(private val owner: EchoesClass) : Ability("freeze_field", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 3.0)
        val radius = context.param("radius", 7.0)
        val full = owner.act(player) == 3
        context.services.stands.show(player, EchoesClass.STAND, 30, StandFollower.Anchor.FRONT, "time_stop")
        context.services.vfx.displays.shockwave(player.location, Material.STONE.createBlockData(), radius.toFloat(), 12)
        Targeting.radius(player.location, radius, player).filterNot { Allies.allied(player, it) }.forEach {
            context.services.damage.deal(player, it, context.param("damage", 4.0), DamageKind.MAGIC)
            context.services.status.apply(it, StatusType.SLOW, ticks, player, context.param("slow", 0.6))
            if (full) context.services.status.apply(it, StatusType.HEAVY, ticks, player)
        }
        player.world.playSound(player.location, Sound.BLOCK_ANVIL_LAND, 1f, 0.5f)
        context.services.messages.actionBar(player, if (full) "classes.echoes.shout.freeze-field" else "classes.echoes.shout.freeze")
        return CastResult.Ok
    }
}
