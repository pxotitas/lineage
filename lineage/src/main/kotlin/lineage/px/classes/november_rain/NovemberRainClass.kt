package lineage.px.classes.november_rain

import lineage.px.core.ability.Ability
import lineage.px.core.ability.CastContext
import lineage.px.core.combat.Allies
import lineage.px.core.combat.DamageKind
import lineage.px.core.lineage.LineageClass
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.World
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Jodio Joestar. The rain only weighs on what he chooses; allies stay dry.
class NovemberRainClass : LineageClass("november_rain") {
    override val icon: Material = Material.WATER_BUCKET

    override val abilities: List<Ability> = listOf(HeavyDrop(this), HeavyRain(this), SideRain(this), Umbrella(), NovemberStorm(this))

    fun foes(player: Player, targets: List<LivingEntity>): List<LivingEntity> = targets.filterNot { Allies.allied(player, it) }

    fun drops(context: CastContext, target: LivingEntity, damage: Double) =
        context.services.damage.deal(context.player, target, damage, DamageKind.MAGIC)

    // A dark cloud with falling drops, drawn over a circle.
    fun rain(at: Location, radius: Double, density: Int = 12) {
        val world = at.world
        world.spawnParticle(Particle.CLOUD, at.clone().add(0.0, 4.0, 0.0), density / 2, radius / 2, 0.2, radius / 2, 0.0)
        world.spawnParticle(Particle.FALLING_WATER, at.clone().add(0.0, 3.5, 0.0), density * 2, radius / 2, 1.2, radius / 2, 0.0)
    }

    override fun onTick(player: Player) {
        if (player.ticksLived % 40 != 0) return
        if (player.world.environment == World.Environment.NETHER) {
            player.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 60, 0, true, false, true))
        } else if (player.isInRain) {
            player.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, 60, 0, true, false, true))
            player.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 60, 0, true, false, true))
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.november_rain.shout.kill")
    }
}
