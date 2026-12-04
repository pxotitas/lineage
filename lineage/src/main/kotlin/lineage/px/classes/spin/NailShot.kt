package lineage.px.classes.spin

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Sound

// Tusk fires a spinning fingernail. A full Golden Rotation makes it a golden nail that ignores armour.
class NailShot(private val owner: SpinClass) : Ability("nail_shot", AbilitySlot.PRIMARY_1) {
    override fun check(context: CastContext): CastResult =
        if (owner.nails(context.player) > 0) CastResult.Ok else CastResult.Fail("classes.spin.no-nails")

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.spend(player, 1)
        val golden = context.services.rotation.spend(player)
        val direction = player.eyeLocation.direction
        val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.5)), direction.multiply(context.param("speed", 2.0)),
            if (golden) Material.GOLD_NUGGET else Material.PRISMARINE_SHARD, 30, 0.3, 0.35f, if (golden) "tusk_nail_golden" else "tusk_nail") { target ->
            val damage = context.param("damage", 3.5) * if (golden) context.param("golden-multiplier", 2.5) else 1.0
            context.services.damage.deal(player, target, damage, if (golden) DamageKind.MAGIC else DamageKind.PROJECTILE)
        }
        shot.trail = { context.services.vfx.particles.dust(listOf(it), if (golden) Color.fromRGB(255, 210, 60) else Color.fromRGB(90, 140, 255), 0.5f) }
        player.world.playSound(player.location, Sound.ENTITY_ARROW_SHOOT, 0.8f, 1.8f)
        if (golden) context.services.messages.actionBar(player, "classes.spin.shout.golden")
        return CastResult.Ok
    }
}
