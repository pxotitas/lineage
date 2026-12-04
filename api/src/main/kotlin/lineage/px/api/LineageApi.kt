package lineage.px.api

import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.util.Vector

// What other plugins (Lineage Bosses, Arcana) may ask of Lineage. Get it through Bukkit's ServicesManager.
interface LineageApi {
    fun lineageOf(player: Player): String?

    fun level(player: Player): Int

    fun giveXp(player: Player, amount: Int)

    fun hasUnlock(player: Player, id: String): Boolean

    fun unlock(player: Player, id: String)

    // Hands out a Saint's Corpse part that isn't in the world yet; false when every part is taken.
    fun awardCorpsePart(player: Player): Boolean

    // The player's chosen language (en-US, pt-BR, es-ES).
    fun locale(player: Player): String

    // Lineage status effects by name: STUN, ROOT, GRAB, TIME_STOP, SLOW, SILENCE, ANTI_HEAL, HEAVY, SNAIL.
    fun applyStatus(target: LivingEntity, status: String, ticks: Int, source: Entity? = null, magnitude: Double = 0.0): Boolean

    fun clearStatus(target: LivingEntity, status: String? = null)

    // Stunned, rooted, grabbed or caught in a time stop: bosses skip their turn.
    fun isControlled(entity: Entity): Boolean

    fun telegraphCircle(center: Location, radius: Double, ticks: Int, color: Color, onDone: () -> Unit)

    fun telegraphLine(from: Location, direction: Vector, length: Double, ticks: Int, color: Color, onDone: () -> Unit)

    fun telegraphCone(origin: Location, direction: Vector, length: Double, degrees: Double, ticks: Int, color: Color, onDone: () -> Unit)

    // Kills of this entity never give lineage XP (the bosses hand it out themselves).
    fun excludeFromXp(entity: Entity)

    // Lineage items other plugins may reward: "stand_arrow".
    fun item(id: String, player: Player?): ItemStack?
}
