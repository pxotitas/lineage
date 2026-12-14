package lineage.px.classes.herobrine

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// He fades out. Attacking or casting brings him back. No Shadow lets the fade last much longer for a longer wait.
class Vanish(private val owner: HerobrineClass) : Ability("vanish", AbilitySlot.UTILITY) {
    override fun cooldownTicks(context: CastContext): Int =
        if (owner.has(context.player, "no_shadow")) (owner.param(context.player, id, "shadow-cooldown", 24.0) * 20).toInt() else super.cooldownTicks(context)

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = if (owner.has(player, "no_shadow")) context.ticks("shadow-seconds", 8.0) else context.ticks("seconds", 4.0)
        player.addPotionEffect(PotionEffect(PotionEffectType.INVISIBILITY, ticks, 0, true, false, false))
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, ticks, 0, true, false, false))
        player.world.spawnParticle(Particle.LARGE_SMOKE, player.location.add(0.0, 1.0, 0.0), 30, 0.3, 0.7, 0.3, 0.02)
        player.world.playSound(player.location, Sound.ENTITY_ENDERMAN_TELEPORT, 0.8f, 0.4f)
        return CastResult.Ok
    }
}
