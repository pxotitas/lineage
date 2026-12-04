package lineage.px.classes.ringo

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Duels
import org.bukkit.Sound
import org.bukkit.attribute.Attribute
import org.bukkit.entity.LivingEntity

// Mandom: exactly six seconds back. Ringo's place and health return; enemies near him go back to where they stood.
// Bring Them Back (keystone): allies come along, health included. During a duel, the World of Real Men halves the cooldown.
class Mandom(private val owner: RingoClass) : Ability("mandom", AbilitySlot.ULTIMATE) {
    override fun check(context: CastContext): CastResult =
        if (owner.past(context.player) == null) CastResult.Fail("classes.ringo.no-past") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 20.0)
        val together = context.has("together")
        player.getNearbyEntities(radius, radius, radius).filterIsInstance<LivingEntity>().forEach { entity ->
            val ally = Allies.allied(player, entity)
            if (ally && !together) return@forEach
            owner.past(entity)?.takeIf { it.at.world == entity.world }?.let {
                entity.teleport(it.at)
                if (ally) entity.health = it.health.coerceIn(1.0, entity.getAttribute(Attribute.MAX_HEALTH)?.value ?: 20.0)
            }
        }
        owner.past(player)?.let { past ->
            if (past.at.world == player.world) player.teleport(past.at)
            player.health = past.health.coerceIn(1.0, player.getAttribute(Attribute.MAX_HEALTH)?.value ?: 20.0)
        }
        player.world.playSound(player.location, Sound.BLOCK_BELL_RESONATE, 1f, 1.6f)
        context.services.messages.actionBar(player, "classes.ringo.shout.mandom")
        val cooldown = context.ticks("cooldown", 90.0)
        return if (context.has("true_men_world") && Duels.of(player) != null) CastResult.Cooldown(cooldown / 2) else CastResult.Cooldown(cooldown)
    }
}
