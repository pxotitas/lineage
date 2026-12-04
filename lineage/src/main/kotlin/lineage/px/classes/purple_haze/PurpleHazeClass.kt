package lineage.px.classes.purple_haze

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.CastContext
import lineage.px.core.combat.Allies
import lineage.px.core.lineage.LineageClass
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player

// Pannacotta Fugo. The most dangerous virus in the game, Fugo and his allies included. Sunlight kills it; darkness feeds it.
class PurpleHazeClass : LineageClass("purple_haze") {
    override val icon: Material = Material.PURPLE_DYE

    val virus by lazy { Virus(context.services) }

    override val abilities: List<Ability> = listOf(Fork(this), Capsule(this), Contagion(this), CleanHands(this), ViralOutbreak(this))

    fun sunny(at: Location): Boolean = at.block.lightFromSky >= 15 && at.world.isDayTime && !at.world.hasStorm()

    // Feedback (keystone): the virus learns to spare Fugo and his allies.
    fun catches(context: CastContext, target: LivingEntity): Boolean =
        !context.has("feedback") || (target != context.player && !Allies.allied(context.player, target))

    fun infect(context: CastContext, target: LivingEntity, amount: Int) {
        if (!catches(context, target)) return
        val player = context.player
        val dark = target.location.block.lightLevel < 8
        val perCharge = passive(player, "virus-damage", 0.6) * (if (dark) 1 + passive(player, "dark-bonus", 0.3) else 1.0)
        virus.infect(player, target, amount, perCharge, passive(player, "max-charges", 5.0).toInt(), context.has("no_cure"))
    }

    // A purple cloud that keeps infecting whoever stands inside. It barely lasts in sunlight.
    fun cloud(context: CastContext, at: Location, radius: Double, seconds: Double) {
        var ticks = (seconds * 20).toInt()
        if (sunny(at)) ticks = (ticks * passive(context.player, "sun-factor", 0.35)).toInt()
        if (context.has("feedback")) ticks = (ticks * 0.75).toInt()
        Zones.run(context, { at }, radius, ticks, 10, includeCaster = true, draw = { center, r ->
            center.world.spawnParticle(Particle.DUST, center.clone().add(0.0, 0.8, 0.0), (r * 8).toInt(), r / 2, 0.6, r / 2, 0.0,
                Particle.DustOptions(Color.fromRGB(140, 50, 190), 1.6f))
        }) { inside, _ -> inside.forEach { infect(context, it, 1) } }
    }

    override fun huntXpMultiplier(player: Player): Double = if (has(player, "fury")) passive(player, "hunt", 0.5) else 0.0

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.purple_haze.shout.kill")
    }

    override fun onDeath(player: Player) = virus.cure(player)

    companion object {
        const val STAND = "stand_purple_haze"
    }
}
