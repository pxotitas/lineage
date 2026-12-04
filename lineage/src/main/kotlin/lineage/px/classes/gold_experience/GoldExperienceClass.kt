package lineage.px.classes.gold_experience

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageEvent

// Giorno Giovanna. Gold Experience gives life; at level 40 a Stand Arrow awakens Requiem.
class GoldExperienceClass : LineageClass("gold_experience") {
    override val icon: Material = Material.GOLD_INGOT

    private val life = LifeCreatures { context.services }

    override val abilities: List<Ability> = listOf(
        MudaMuda(STAND) { overload },
        LifeGiving(STAND, life),
        LifeOverload(STAND),
        BodyParts(STAND),
        GoldenWind(STAND),
    )

    private val overload: Ability? get() = abilities.firstOrNull { it.id == "life_overload" }

    override fun listeners(): List<Listener> = listOf(life)

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (event.cause == EntityDamageEvent.DamageCause.PROJECTILE) event.damage *= passive(player, "projectile", 1.15)
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        player.heal(passive(player, "kill-heal", 2.0))
        if (victim is Player) context.services.messages.actionBar(player, "classes.gold_experience.shout.kill")
    }

    companion object {
        const val STAND = "stand_gold_experience"
    }
}
