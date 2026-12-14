package lineage.px.classes.sculk_warden

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A wide sword arc. Whoever she has already Heard is left in Darkness for a moment.
class EchoBlade(private val owner: SculkWardenClass) : Ability("echo_blade", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 3.5)
        val degrees = context.param("degrees", 100.0)
        context.services.vfx.particles.dust(Shapes.arc(player.location.add(0.0, 1.0, 0.0), player.location.direction.setY(0).normalize(), range, degrees, 22), Color.fromRGB(20, 60, 80), 1.3f)
        val foes = Friends.foes(player, player.location, range + 1).toSet()
        Targeting.cone(player, range, degrees).filter { it in foes }.forEach {
            val wasHeard = owner.heard(player, it)
            context.services.damage.deal(player, it, context.param("damage", 6.0))
            if (wasHeard) it.addPotionEffect(PotionEffect(PotionEffectType.DARKNESS, context.ticks("darkness", 2.0), 0))
        }
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1f, 0.5f)
        player.world.playSound(player.location, Sound.BLOCK_SCULK_SENSOR_CLICKING, 0.8f, 0.8f)
        return CastResult.Ok
    }
}
