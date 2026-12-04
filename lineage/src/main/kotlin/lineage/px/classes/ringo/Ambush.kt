package lineage.px.classes.ringo

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Ringo hides: invisible while he stays still, for up to a few seconds. Moving gives him away.
// His first shot out of hiding hits harder.
class Ambush(private val owner: RingoClass) : Ability("ambush", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val start = player.location
        val ticks = context.ticks("duration", 6.0)
        player.addPotionEffect(PotionEffect(PotionEffectType.INVISIBILITY, ticks, 0, true, false, true))
        owner.armAmbush(player)
        player.world.spawnParticle(Particle.SMOKE, player.location.add(0.0, 1.0, 0.0), 15, 0.3, 0.5, 0.3, 0.01)
        player.playSound(player.location, Sound.ITEM_ARMOR_EQUIP_LEATHER, 1f, 0.8f)
        var revealed = false
        context.services.vfx.particles.animate(ticks) { _ ->
            if (revealed || !player.isOnline) return@animate
            if (player.location.world != start.world || player.location.distanceSquared(start) > 0.04) {
                revealed = true
                player.removePotionEffect(PotionEffectType.INVISIBILITY)
            }
        }
        return CastResult.Ok
    }
}
