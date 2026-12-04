package lineage.px.classes.gold_experience_requiem

import lineage.px.classes.gold_experience.LifeCreatures
import lineage.px.classes.gold_experience.LifeGiving
import lineage.px.classes.gold_experience.LifeOverload
import lineage.px.classes.gold_experience.MudaMuda
import lineage.px.core.ability.Ability
import lineage.px.core.combat.Allies
import lineage.px.core.combat.DamageKind
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import java.util.UUID

// Giorno Giovanna, pierced by the Arrow. Gold Experience Requiem sends everything done against him back to zero.
class GoldExperienceRequiemClass : LineageClass("gold_experience_requiem") {
    override val icon: Material = Material.GOLD_BLOCK
    override val requiresUnlock: String = "giorno_requiem"

    private class Guard(val until: Int, val reflect: Double)

    private val life = LifeCreatures { context.services }
    private val loop = ZeroLoop { context.services }
    private val arrow = StandArrow { context }
    private val guards = HashMap<UUID, Guard>()
    private val overload = LifeOverload(STAND)

    override val abilities: List<Ability> = listOf(
        MudaMuda(STAND) { overload },
        LifeGiving(STAND, life),
        Scorpion(),
        RequiemCounter(this),
        ReturnToZero(loop),
    )

    override val variants: List<Ability> = listOf(overload)

    override fun listeners(): List<Listener> {
        arrow.register()
        return listOf(life, loop, arrow)
    }

    fun guard(player: Player, ticks: Int, reflect: Double) {
        guards[player.uniqueId] = Guard(Bukkit.getCurrentTick() + ticks, reflect)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        val guard = guards[player.uniqueId]?.takeIf { it.until > Bukkit.getCurrentTick() }
        val by = event as? EntityDamageByEntityEvent
        val attacker = by?.damager as? LivingEntity ?: ((by?.damager as? Projectile)?.shooter as? LivingEntity)
        if (guard != null && attacker != null && attacker != player && !(attacker is Player && Allies.allied(player, attacker))) {
            guards.remove(player.uniqueId)
            event.isCancelled = true
            context.services.damage.deal(player, attacker, event.damage * guard.reflect, DamageKind.MAGIC, ignoreInvulnerability = true)
            context.services.messages.actionBar(player, "classes.gold_experience_requiem.shout.counter")
            attacker.world.spawnParticle(Particle.FLASH, attacker.location.add(0.0, 1.0, 0.0), 1)
            attacker.world.playSound(attacker.location, Sound.BLOCK_ANVIL_LAND, 0.8f, 1.6f)
            return
        }
        if (event.cause == EntityDamageEvent.DamageCause.PROJECTILE) event.damage *= passive(player, "projectile", 1.15)
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        player.heal(passive(player, "kill-heal", 3.0))
        if (victim is Player) context.services.messages.actionBar(player, "classes.gold_experience_requiem.shout.kill")
    }

    override fun onQuit(player: Player) {
        guards.remove(player.uniqueId)
    }

    companion object {
        const val STAND = "stand_gold_experience_requiem"
    }
}
