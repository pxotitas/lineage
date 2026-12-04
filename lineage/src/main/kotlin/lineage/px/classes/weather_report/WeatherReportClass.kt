package lineage.px.classes.weather_report

import lineage.px.core.ability.Ability
import lineage.px.core.combat.Allies
import lineage.px.core.lineage.LineageClass
import org.bukkit.Material
import org.bukkit.World
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Wes Bluemarine. Rain or snow over his head makes him stronger; far from any sky (Nether, End) he's weaker.
class WeatherReportClass : LineageClass("weather_report") {
    override val icon: Material = Material.LIGHTNING_ROD

    override val abilities: List<Ability> = listOf(Lightning(this), Gust(this), PureOxygen(this), CloudSuit(), HeavyWeather(this))

    fun foes(player: Player, targets: List<LivingEntity>): List<LivingEntity> = targets.filterNot { it is Player && Allies.allied(player, it) }

    fun skyless(player: Player): Boolean = player.world.environment != World.Environment.NORMAL

    fun stormy(player: Player): Boolean =
        !skyless(player) && player.world.hasStorm() && player.location.block.lightFromSky >= 15

    override fun damageMultiplier(player: Player, target: LivingEntity): Double = when {
        skyless(player) -> passive(player, "weather-weakness", 0.7)
        stormy(player) -> passive(player, "storm-damage", 1.15)
        else -> 1.0
    }

    override fun onTick(player: Player) {
        if (player.ticksLived % 40 != 0 || !stormy(player)) return
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 60, 0, true, false, true))
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.weather_report.shout.kill")
    }

    companion object {
        const val STAND = "stand_weather_report"
    }
}
