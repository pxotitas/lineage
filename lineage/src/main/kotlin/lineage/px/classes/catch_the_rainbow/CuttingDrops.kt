package lineage.px.classes.catch_the_rainbow

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Sound

// A line of frozen drops slices the target open.
class CuttingDrops(private val owner: CatchTheRainbowClass) : Ability("cutting_drops", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 12.0), 0.7) ?: return CastResult.Fail("cast.no-target")
        val power = owner.power(player)
        owner.drops(Shapes.line(player.eyeLocation, target.location.add(0.0, target.height / 2, 0.0), 0.3))
        context.services.damage.deal(player, target, context.param("damage", 2.0) * power, DamageKind.MAGIC)
        context.services.bleed.apply(player, target, context.param("bleed", 1.0) * power, context.paramInt("bleed-hits", 3))
        target.world.playSound(target.location, Sound.BLOCK_GLASS_HIT, 1f, 1.8f)
        return CastResult.Ok
    }
}
