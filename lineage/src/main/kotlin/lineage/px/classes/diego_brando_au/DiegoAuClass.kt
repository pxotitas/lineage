package lineage.px.classes.diego_brando_au

import lineage.px.classes.common.Barrage
import lineage.px.classes.common.KnifeFan
import lineage.px.classes.common.Strike
import lineage.px.classes.common.SummonSteed
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.lineage.LineageClass
import lineage.px.core.mount.MountSpec
import lineage.px.core.timestop.TimeStopAbility
import org.bukkit.Material
import org.bukkit.entity.Horse
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player

// Diego Brando from another world, with The World. A jockey and a predator: faster on horseback, deadlier in stopped time.
class DiegoAuClass : LineageClass("diego_brando_au") {
    override val icon: Material = Material.GOLDEN_HORSE_ARMOR

    override val abilities: List<Ability> = listOf(
        Barrage("the_world_rush", STAND, "classes.diego_brando_au.shout.muda", AbilitySlot.PRIMARY_1),
        KnifeFan("knives", AbilitySlot.PRIMARY_2),
        Strike("jockey_kick", AbilitySlot.PRIMARY_3),
        SummonSteed("silver_bullet", SILVER_BULLET),
        TimeStopAbility("the_world_au", "classes.diego_brando_au.shout.the-world", STAND),
    )

    override fun huntXpMultiplier(player: Player): Double = passive(player, "hunt", 1.0)

    override fun damageMultiplier(player: Player, target: LivingEntity): Double {
        var multiplier = 1.0
        if (context.services.mounts.riding(player) != null) multiplier += passive(player, "mounted-bonus", 0.1)
        if (context.services.timeStop.zoneOf(player) != null) multiplier += passive(player, "stopped-bonus", 0.15)
        return multiplier
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.diego_brando_au.shout.kill")
    }

    companion object {
        const val STAND = "stand_the_world"
        val SILVER_BULLET = MountSpec("silver_bullet", Horse.Color.GRAY, Horse.Style.NONE, "classes.diego_brando_au.horse")
    }
}
