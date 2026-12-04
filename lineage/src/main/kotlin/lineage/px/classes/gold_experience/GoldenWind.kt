package lineage.px.classes.gold_experience

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.entity.Player

// Life bursts out of the ground where Giorno aims: vines and leaves hold every enemy inside and the thorns keep biting.
// I Have a Dream (keystone): they hold longer and Giorno and his allies inside are healed.
class GoldenWind(private val stand: String) : Ability("golden_wind", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Zones.aimed(context, context.param("range", 16.0))
        val radius = context.param("radius", 5.0)
        val root = context.ticks("root", 3.0)
        context.services.stands.show(player, stand, 30, StandFollower.Anchor.FRONT, "barrage")
        context.services.messages.actionBar(player, "classes.gold_experience.shout.wind")
        context.services.vfx.telegraph.circle(center, radius, 10, Color.fromRGB(240, 200, 60)) {
            Shapes.ring(center, radius * 0.7, 10).forEach { spot ->
                val leaves = context.services.vfx.displays.block(spot, Material.FLOWERING_AZALEA_LEAVES.createBlockData(), 0.1f, root.toLong() + 10)
                context.services.vfx.displays.scaleTo(leaves, 1.1f, 8)
            }
            Targeting.radius(center, radius, player).forEach { target ->
                if (target is Player && Allies.allied(player, target)) return@forEach
                context.services.status.apply(target, StatusType.ROOT, root, player)
            }
            center.world.playSound(center, Sound.BLOCK_AZALEA_LEAVES_PLACE, 1.5f, 0.6f)
            Zones.run(context, { center }, radius, root, interval = 20, includeCaster = true,
                draw = { at, r -> context.services.vfx.particles.dust(Shapes.ring(at, r, 30), Color.fromRGB(250, 215, 70), 1.2f) },
            ) { inside, _ ->
                inside.forEach { target ->
                    val friend = target == player || (target is Player && Allies.allied(player, target))
                    if (friend) target.heal(context.param("heal", 0.0) / (root / 20.0).coerceAtLeast(1.0))
                    else context.services.damage.deal(player, target, context.param("damage", 1.5), ignoreInvulnerability = true)
                }
            }
        }
        return CastResult.Ok
    }
}
