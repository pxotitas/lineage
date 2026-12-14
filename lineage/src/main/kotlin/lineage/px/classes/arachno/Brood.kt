package lineage.px.classes.arachno

import lineage.px.classes.common.Minions
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.CaveSpider

// Cave spiders pour out and fight for her. Meanwhile she is quick and her bites carry double Venom.
class Brood(private val owner: ArachnoClass) : Ability("brood", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 12.0)
        val count = context.paramInt("spiders", 4)
        for (i in 0 until count) {
            val angle = Math.PI * 2 * i / count
            val at = player.location.add(Math.cos(angle) * 1.5, 0.0, Math.sin(angle) * 1.5)
            Minions.spawn(context.services.plugin, player, at, CaveSpider::class.java, ticks)
        }
        owner.startBrood(player, ticks)
        player.world.spawnParticle(Particle.ITEM_SLIME, player.location.add(0.0, 1.0, 0.0), 30, 0.8, 0.5, 0.8, 0.05)
        player.world.playSound(player.location, Sound.ENTITY_SPIDER_AMBIENT, 1.5f, 0.6f)
        context.services.messages.actionBar(player, "classes.arachno.shout.brood")
        return CastResult.Ok
    }
}
