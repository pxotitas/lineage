package lineage.px.classes.crazy_diamond

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.Sound

// What happened to Angelo: the target is "fixed" into a rock. Stone closes around them, holds them and crushes.
class AngeloRock : Ability("angelo_rock", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 12.0), 0.8) ?: return CastResult.Fail("cast.no-target")
        context.services.stands.show(player, CrazyDiamondClass.STAND, 30, StandFollower.Anchor.FRONT, "barrage")
        val close = context.ticks("close", 0.5)
        val root = context.ticks("root", 3.0)
        context.services.status.apply(target, StatusType.ROOT, close + root, player)
        val rock = context.services.vfx.displays.block(target.location, Material.STONE.createBlockData(), 0.2f, (close + root).toLong())
        context.services.vfx.displays.scaleTo(rock, (target.height + 0.4).toFloat(), close)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!target.isValid) return@Runnable
            context.services.damage.deal(player, target, context.param("damage", 4.0))
            context.services.bleed.apply(player, target, context.param("crush", 1.0), root / 20, 20L)
            target.world.playSound(target.location, Sound.BLOCK_STONE_PLACE, 1.5f, 0.5f)
        }, close.toLong())
        return CastResult.Ok
    }
}
