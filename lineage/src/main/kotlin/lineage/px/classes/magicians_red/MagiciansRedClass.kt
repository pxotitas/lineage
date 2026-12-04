package lineage.px.classes.magicians_red

import lineage.px.core.ability.Ability
import lineage.px.core.ability.CastContext
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.lineage.LineageClass
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.damage.DamageType
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffectType

// Muhammad Avdol and Magician's Red. Fire can't hurt him; rain and water weaken his flames.
class MagiciansRedClass : LineageClass("magicians_red") {
    override val icon: Material = Material.BLAZE_POWDER

    override val abilities: List<Ability> = listOf(FlameBeam(this), CrossfireHurricane(this), RedBind(this), LifeDetector(), CrossfireSpecial(this))

    // Rain or water drown part of the flame.
    fun fireScale(player: Player): Double =
        if (player.isInWater || player.isInRain) 1 - passive(player, "rain-weakness", 0.4) else 1.0

    fun burn(context: CastContext, target: LivingEntity, damage: Double, fireSeconds: Double) {
        context.services.damage.deal(context.player, target, damage * fireScale(context.player), DamageKind.FIRE)
        if (!target.isInWater) target.fireTicks = maxOf(target.fireTicks, (fireSeconds * 20).toInt())
    }

    // The ankh bursts in a cross: four arms along the ground.
    fun cross(context: CastContext, at: Location, length: Double, damage: Double) {
        val hit = HashSet<LivingEntity>()
        listOf(1.0 to 0.0, -1.0 to 0.0, 0.0 to 1.0, 0.0 to -1.0).forEach { (dx, dz) ->
            var d = 0.0
            while (d <= length) {
                val point = at.clone().add(dx * d, 0.3, dz * d)
                at.world.spawnParticle(Particle.FLAME, point, 4, 0.15, 0.15, 0.15, 0.02)
                Targeting.radius(point, 1.0, context.player).filter(hit::add).forEach { burn(context, it, damage, 3.0) }
                d += 0.5
            }
        }
        at.world.playSound(at, Sound.ENTITY_BLAZE_SHOOT, 1.2f, 0.7f)
    }

    // Fortune Teller: what the Life Detector found takes extra damage.
    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (has(player, "fortune_teller") && target.hasPotionEffect(PotionEffectType.GLOWING)) 1 + passive(player, "fortune", 0.15) else 1.0

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (event.cause in FIRE || event.damageSource.damageType in HOT) {
            event.isCancelled = true
            player.fireTicks = 0
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.magicians_red.shout.kill")
    }

    companion object {
        const val STAND = "stand_magicians_red"
        private val FIRE = setOf(EntityDamageEvent.DamageCause.FIRE, EntityDamageEvent.DamageCause.FIRE_TICK, EntityDamageEvent.DamageCause.LAVA)
        private val HOT by lazy { setOf(DamageType.HOT_FLOOR, DamageType.CAMPFIRE) }
    }
}
