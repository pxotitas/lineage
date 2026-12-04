package lineage.px.classes.star_platinum

import lineage.px.classes.common.Barrage
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.lineage.LineageClass
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player

// Jotaro Kujo and Star Platinum: precise, strong, fast. Its own stopped time is short, but it can move in anyone else's for a moment.
class StarPlatinumClass : LineageClass("star_platinum") {
    override val icon: Material = Material.NETHER_STAR

    override val abilities: List<Ability> = listOf(
        Barrage("ora_rush", STAND, "classes.star_platinum.shout.ora", AbilitySlot.PRIMARY_1),
        StarFinger(),
        BearingShot(),
        PreciseCatch(),
        StarPlatinumTheWorld(),
    )

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.star_platinum.shout.kill")
    }

    companion object {
        const val STAND = "stand_star_platinum"
    }
}
