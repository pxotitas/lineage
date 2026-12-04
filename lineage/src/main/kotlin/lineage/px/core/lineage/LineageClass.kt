package lineage.px.core.lineage

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.entity.EntityRegainHealthEvent
import org.bukkit.event.player.PlayerItemConsumeEvent

abstract class LineageClass(val id: String) {
    lateinit var context: ClassContext

    // Passive numbers: YAML `abilities.passive.<key>`, then tree modifiers on ability `passive`.
    fun passive(player: Player, key: String, default: Double): Double =
        context.tree.resolved(player).param("passive", key, context.params[id].ability("passive", key, default))

    fun has(player: Player, node: String): Boolean = context.tree.resolved(player).rank(node) > 0

    // Permanent unlocks saved on the player (Love Train, Requiem...), independent of the tree.
    fun unlocked(player: Player, id: String): Boolean = id in context.data[player].unlocks

    // Another ability's number from outside a cast (ticks, hooks, summons).
    fun param(player: Player, ability: String, key: String, default: Double): Double =
        context.tree.resolved(player).param(ability, key, context.params[id].ability(ability, key, default))

    abstract val abilities: List<Ability>

    // Abilities that only appear through forms, Acts or modes (swapped in by activeAbilities).
    open val variants: List<Ability> = emptyList()

    val allAbilities: List<Ability> get() = abilities + variants

    open val icon: Material = Material.BOOK

    // Forms, Acts and modes override this to swap the moveset without touching binds.
    open fun activeAbilities(player: Player): List<Ability> = abilities

    fun ability(player: Player, slot: AbilitySlot): Ability? = activeAbilities(player).firstOrNull { it.slot == slot }

    // Evolutions (Made in Heaven, Requiem) can only be picked once this unlock is saved on the player.
    open val requiresUnlock: String? = null

    // Multiplies this player's ability damage against a target (class passives, forms).
    open fun damageMultiplier(player: Player, target: LivingEntity): Double = 1.0

    // Scales every cooldown this player starts (Made in Heaven's acceleration, random cooldowns).
    open fun cooldownScale(player: Player): Double = 1.0

    // Predator classes (and later, predator tree nodes) earn XP from player kills; 0 means none.
    open fun huntXpMultiplier(player: Player): Double = 0.0

    open fun onSelect(player: Player) {}

    open fun onDeselect(player: Player) {}

    open fun onTick(player: Player) {}

    // Melee or projectile hit dealt by this player (not ability damage routed through AbilityDamage).
    open fun onAttack(player: Player, event: EntityDamageByEntityEvent) {}

    open fun onKill(player: Player, victim: LivingEntity) {}

    // Leaving the server; undo anything that would outlive the session (hidden players, summons).
    open fun onQuit(player: Player) {}

    // Any damage this player is about to take; cancel or change it here.
    open fun onDamaged(player: Player, event: EntityDamageEvent) {}

    open fun onDeath(player: Player) {}

    open fun onLevelUp(player: Player, level: Int) {}

    open fun onConsume(player: Player, event: PlayerItemConsumeEvent) {}

    open fun onHeal(player: Player, event: EntityRegainHealthEvent) {}

    // Class-specific action bar segment (meters, ammo, modes).
    open fun hud(player: Player): Component? = null

    // Listeners that must see every player, not just this class's (infections, cures).
    open fun listeners(): List<Listener> = emptyList()
}
