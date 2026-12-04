package lineage.px.classes.stone_free

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Projectile

// A net of string around Jolyne: it catches incoming projectiles and cushions any fall while it lasts.
class StringNet(private val owner: StoneFreeClass) : Ability("string_net", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 5.0)
        val radius = context.param("radius", 3.0)
        owner.netUntil(player, ticks)
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline) return@animate
            if (age++ % 4 == 0) context.services.vfx.particles.dust(Shapes.sphere(player.location.add(0.0, 1.0, 0.0), radius, 24), Color.fromRGB(80, 140, 255), 0.4f)
            player.location.getNearbyEntities(radius, radius, radius).filterIsInstance<Projectile>()
                .filter { it.shooter != player }
                .forEach { it.remove() }
        }
        player.world.playSound(player.location, Sound.ENTITY_SPIDER_AMBIENT, 1f, 1.4f)
        return CastResult.Ok
    }
}
