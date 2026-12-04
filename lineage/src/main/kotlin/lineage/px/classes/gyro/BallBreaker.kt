package lineage.px.classes.gyro

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Ball Breaker: a perfect golden rotation from horseback. A spinning shockwave ages everything on its line.
// Needs Gyro to be riding with a full Golden Rotation (the Perfect Rotation keystone drops the horse).
class BallBreaker(private val owner: GyroClass) : Ability("ball_breaker", AbilitySlot.ULTIMATE) {
    override fun check(context: CastContext): CastResult = when {
        !context.services.rotation.full(context.player) -> CastResult.Fail("classes.gyro.need-rotation")
        context.services.mounts.riding(context.player) == null && !context.has("perfect_rotation") -> CastResult.Fail("classes.gyro.need-horse")
        else -> CastResult.Ok
    }

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.rotation.spend(player)
        val line = Hitscan.line(player, context.param("range", 20.0), 1.2, throughWalls = true)
        Hitscan.draw(context.services.vfx.particles, player, line.end, Color.fromRGB(255, 210, 60), 1.4f, 0.3)
        line.targets.forEach {
            context.services.damage.deal(player, it, context.param("damage", 16.0), DamageKind.MAGIC, ignoreInvulnerability = true)
            val ticks = context.ticks("aging", 8.0)
            it.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, ticks, 1, true, true, true))
            it.addPotionEffect(PotionEffect(PotionEffectType.SLOWNESS, ticks, 1, true, true, true))
        }
        player.world.playSound(player.location, Sound.ENTITY_WARDEN_SONIC_BOOM, 1f, 1.4f)
        context.services.messages.actionBar(player, "classes.gyro.shout.ball-breaker")
        return CastResult.Ok
    }
}
