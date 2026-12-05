package lineage.px.classes.gunslinger

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Item
import org.bukkit.entity.LivingEntity
import org.bukkit.inventory.ItemStack

// A lit stick of dynamite, thrown. The fuse and the blast circle are visible; it never breaks blocks.
// Sticky Dynamite clings to the first enemy it touches.
class Dynamite : Ability("dynamite", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val stick = player.world.dropItem(player.eyeLocation, ItemStack(Material.TNT)) {
            it.isPersistent = false
            it.pickupDelay = Short.MAX_VALUE.toInt()
            it.setCanMobPickup(false)
            it.velocity = player.eyeLocation.direction.multiply(context.param("speed", 0.9)).add(org.bukkit.util.Vector(0.0, 0.2, 0.0))
        }
        val radius = context.param("radius", 3.0)
        val fuse = context.ticks("fuse", 1.5).coerceAtLeast(1)
        val sticky = context.has("sticky")
        var stuck: LivingEntity? = null
        var age = 0
        context.services.vfx.particles.animate(fuse) { _ ->
            if (!stick.isValid) return@animate
            age++
            stick.world.spawnParticle(Particle.SMOKE, stick.location.add(0.0, 0.4, 0.0), 1, 0.0, 0.0, 0.0, 0.01)
            if (age % 4 == 0) context.services.vfx.particles.dust(Shapes.ring(stick.location.add(0.0, 0.1, 0.0), radius, 20), Color.fromRGB(230, 60, 40), 0.7f)
            if (sticky && stuck == null) {
                stuck = Targeting.radius(stick.location, 1.0, player).firstOrNull { !Allies.allied(player, it) }?.also { it.addPassenger(stick) }
            }
            if (age == fuse) {
                val at = stick.location
                stick.remove()
                explode(context, at, radius)
            }
        }
        player.world.playSound(player.location, Sound.ENTITY_TNT_PRIMED, 1f, 1.2f)
        return CastResult.Ok
    }

    private fun explode(context: CastContext, at: Location, radius: Double) {
        val player = context.player
        Targeting.radius(at, radius, player).forEach {
            context.services.damage.deal(player, it, context.param("damage", 8.0), ignoreInvulnerability = true)
            val away = it.location.toVector().subtract(at.toVector()).setY(0)
            if (away.lengthSquared() > 0.01) it.velocity = away.normalize().multiply(context.param("knockback", 1.0)).setY(0.4)
        }
        at.world.spawnParticle(Particle.EXPLOSION_EMITTER, at, 1)
        at.world.playSound(at, Sound.ENTITY_GENERIC_EXPLODE, 1.2f, 1f)
    }
}
