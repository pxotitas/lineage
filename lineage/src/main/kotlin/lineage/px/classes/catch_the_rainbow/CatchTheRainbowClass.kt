package lineage.px.classes.catch_the_rainbow

import lineage.px.core.ability.Ability
import lineage.px.core.combat.Allies
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Blackmore. Every raindrop is his to stop in the air. Outside the rain, only a thin drizzle answers.
class CatchTheRainbowClass : LineageClass("catch_the_rainbow") {
    override val icon: Material = Material.PRISMARINE_SHARD

    private val immune = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(CuttingDrops(this), BindingDrops(this), RainStairs(this), DropletBody(this), StillStorm(this))

    fun foes(player: Player, targets: List<LivingEntity>): List<LivingEntity> = targets.filterNot { it is Player && Allies.allied(player, it) }

    fun raining(player: Player): Boolean = player.isInRain

    fun power(player: Player): Double = if (raining(player)) 1.0 else passive(player, "dry-damage", 0.6)

    fun immune(player: Player, ticks: Int) {
        immune[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    // Frozen raindrops along a line or in a cloud.
    fun drops(points: List<Location>) {
        points.forEach { it.world.spawnParticle(Particle.DUST, it, 1, 0.0, 0.0, 0.0, 0.0, DROP) }
    }

    override fun cooldownScale(player: Player): Double = if (raining(player)) 1.0 else passive(player, "dry-cooldown", 1.5)

    override fun onTick(player: Player) {
        if (player.ticksLived % 40 != 0 || !raining(player)) return
        player.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, 60, 0, true, false, true))
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 60, 0, true, false, true))
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        val until = immune[player.uniqueId] ?: return
        if (until > Bukkit.getCurrentTick()) event.isCancelled = true else immune.remove(player.uniqueId)
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.catch_the_rainbow.shout.kill")
    }

    override fun onQuit(player: Player) {
        immune.remove(player.uniqueId)
    }

    private companion object {
        val DROP = Particle.DustOptions(Color.fromRGB(170, 220, 255), 0.8f)
    }
}
