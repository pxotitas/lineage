package lineage.px.classes.stormcaller

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A storm cloud follows her: every second a marked bolt falls on a random enemy around her.
// She gets Speed I and full Charge.
class EyeOfTheStorm(private val owner: StormcallerClass) : Ability("eye_of_the_storm", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 10.0)
        val interval = context.ticks("interval", 1.0).coerceAtLeast(1)
        owner.fill(player)
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, ticks, 0, true, false, true))
        context.services.messages.actionBar(player, "classes.stormcaller.shout.eye_of_the_storm")
        player.world.playSound(player.location, Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 1.2f, 0.7f)
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline || player.isDead) return@animate
            if (age % 3 == 0) {
                player.world.spawnParticle(Particle.CAMPFIRE_COSY_SMOKE, player.location.add(0.0, 5.0, 0.0), 4, 2.0, 0.2, 2.0, 0.0)
                player.world.spawnParticle(Particle.CLOUD, player.location.add(0.0, 4.6, 0.0), 6, 2.0, 0.2, 2.0, 0.0)
            }
            if (age++ % interval == 0) strike(context)
        }
        return CastResult.Ok
    }

    private fun strike(context: CastContext) {
        val player = context.player
        val target = Friends.foes(player, player.location, context.param("search", 10.0)).randomOrNull() ?: return
        val at = target.location
        val radius = context.param("radius", 1.5)
        context.services.vfx.telegraph.circle(at, radius, context.paramInt("mark-ticks", 10), Color.fromRGB(255, 240, 120)) {
            if (!player.isOnline) return@circle
            at.world.strikeLightningEffect(at)
            Friends.foes(player, at, radius).forEach { context.services.damage.deal(player, it, context.param("damage", 6.0)) }
        }
    }
}
