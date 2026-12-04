package lineage.px.core.combat

import lineage.px.core.config.Settings
import org.bukkit.damage.DamageSource
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player

class AbilityDamage(private val settings: () -> Settings) {
    // Class, duel and Saint's Corpse multipliers on ability hits; wired by the plugin.
    var multiplier: (Player, LivingEntity) -> Double = { _, _ -> 1.0 }

    fun deal(
        source: Player,
        target: LivingEntity,
        amount: Double,
        kind: DamageKind = DamageKind.PHYSICAL,
        direct: Entity = source,
        ignoreInvulnerability: Boolean = false,
    ): Boolean {
        if (target == source || target.isDead || amount <= 0) return false
        if (target is Player && Allies.allied(source, target)) return false
        val boosted = amount * multiplier(source, target)
        val scaled = if (target is Player) boosted * settings().pvpDamageMultiplier else boosted
        if (ignoreInvulnerability) target.noDamageTicks = 0
        val damageSource = DamageSource.builder(kind.type).withCausingEntity(source).withDirectEntity(direct).build()
        val before = target.health
        dealing = true
        try {
            target.damage(scaled, damageSource)
        } finally {
            dealing = false
        }
        return target.health < before || target.isDead
    }

    companion object {
        // True while an ability hit is being applied, so melee hooks don't treat it as a normal attack.
        @JvmStatic
        var dealing = false
    }
}
