package lineage.px.classes.herobrine

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound

// A beam of white light from his eyes. Whoever it touches first is Haunted.
class WhiteGaze(private val owner: HerobrineClass) : Ability("white_gaze", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.unvanish(player)
        val range = context.param("range", 12.0)
        val hit = Hitscan.line(player, range, context.param("width", 0.4))
        val foes = Friends.foes(player, player.location, range + 2).toSet()
        val target = hit.targets.firstOrNull { it in foes }
        val end = target?.location?.add(0.0, target.height / 2, 0.0) ?: hit.end
        Hitscan.draw(context.services.vfx.particles, player, end, Color.WHITE, 1.0f)
        end.world.spawnParticle(Particle.END_ROD, end, 10, 0.2, 0.2, 0.2, 0.05)
        if (target != null) {
            context.services.damage.deal(player, target, context.param("damage", 6.0))
            owner.haunt(player, target, context.ticks("haunt", 8.0))
        }
        player.world.playSound(player.location, Sound.ENTITY_ENDERMAN_STARE, 0.8f, 0.6f)
        return CastResult.Ok
    }
}
