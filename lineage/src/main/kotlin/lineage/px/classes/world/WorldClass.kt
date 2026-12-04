package lineage.px.classes.world

import lineage.px.classes.common.Barrage
import lineage.px.classes.common.KnifeFan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.lineage.LineageClass
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// DIO and The World. A vampire who stops time: strong at night, weakened by the sun, and a predator.
class WorldClass : LineageClass("world") {
    override val icon: Material = Material.CLOCK

    override val abilities: List<Ability> = listOf(
        Barrage("muda_rush", STAND, "classes.world.shout.muda", AbilitySlot.PRIMARY_1),
        KnifeFan("knives", AbilitySlot.PRIMARY_2),
        RoadRoller(),
        VampireDrain(),
        ZaWarudo(),
    )

    override fun huntXpMultiplier(player: Player): Double = passive(player, "hunt", 1.0)

    override fun onTick(player: Player) {
        if (player.ticksLived % 40 != 0) return
        val world = player.world
        if (!world.isDayTime) {
            player.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 60, passive(player, "night-regen-level", 0.0).toInt(), true, false, true))
        } else if (player.location.block.lightFromSky >= 15 && !world.hasStorm() && !has(player, "sun_mask")) {
            player.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 60, 0, true, false, true))
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.world.shout.kill")
    }

    companion object {
        const val STAND = "stand_the_world"
    }
}
