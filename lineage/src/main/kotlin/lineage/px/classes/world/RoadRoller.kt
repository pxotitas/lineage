package lineage.px.classes.world

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Sound

// "ROAD ROLLER DA!" Only inside stopped time, once per stop (the Road Roller Da keystone lifts that).
// A steamroller of iron drops on the target spot and crushes everything under it.
class RoadRoller : Ability("road_roller", AbilitySlot.PRIMARY_3) {
    override fun check(context: CastContext): CastResult {
        val zone = context.services.timeStop.zoneOf(context.player)
        return when {
            zone == null && !context.has("road_roller_da") -> CastResult.Fail("classes.world.road-roller-needs-stop")
            zone != null && context.player.uniqueId in zone.rollerUsed -> CastResult.Fail("classes.world.road-roller-used")
            else -> CastResult.Ok
        }
    }

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.timeStop.zoneOf(player)?.rollerUsed?.add(player.uniqueId)
        val target = Targeting.look(player, context.param("range", 12.0), 1.0)?.location
            ?: player.location.add(player.location.direction.setY(0).normalize().multiply(4.0))
        val radius = context.param("radius", 3.0)
        val roller = context.services.vfx.displays.block(target.clone().add(0.0, 6.0, 0.0), Material.IRON_BLOCK.createBlockData(), 2.5f, 40)
        context.services.vfx.displays.scaleTo(roller, 2.5f, 1)
        context.services.vfx.telegraph.circle(target, radius, context.paramInt("windup-ticks", 12), Color.fromRGB(255, 200, 40)) {
            roller.teleport(target.clone().add(0.0, 0.1, 0.0))
            target.world.playSound(target, Sound.BLOCK_ANVIL_LAND, 1.5f, 0.5f)
            Targeting.radius(target, radius, player).forEach {
                context.services.damage.deal(player, it, context.param("damage", 12.0))
                context.services.status.apply(it, StatusType.STUN, context.ticks("stun", 1.0), player)
            }
            context.services.vfx.displays.shockwave(target, Material.COBBLESTONE.createBlockData(), radius.toFloat(), 10)
        }
        context.services.messages.actionBar(player, "classes.world.shout.road-roller")
        return CastResult.Ok
    }
}
