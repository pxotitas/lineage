package lineage.px.classes.crazy_diamond

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.inventory.meta.Damageable

// Crazy Diamond heals whoever Josuke looks at. It can never heal Josuke himself.
// Diamond Heart (keystone): it also mends a quarter of a player's armour.
class Fix : Ability("fix", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("reach", 5.0), 0.8) ?: return CastResult.Fail("classes.crazy_diamond.not-himself")
        context.services.stands.show(player, CrazyDiamondClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        target.heal(context.param("heal", 6.0))
        if (context.has("diamond_heart") && target is Player) {
            target.inventory.armorContents.filterNotNull().forEach { item ->
                item.editMeta(Damageable::class.java) { it.damage = (it.damage - item.type.maxDurability / 4).coerceAtLeast(0) }
            }
        }
        target.world.spawnParticle(Particle.HEART, target.location.add(0.0, 2.0, 0.0), 5, 0.3, 0.2, 0.3, 0.0)
        player.world.playSound(target.location, Sound.BLOCK_AMETHYST_BLOCK_RESONATE, 1f, 1.5f)
        return CastResult.Ok
    }
}
