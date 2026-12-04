package lineage.px.api

import org.bukkit.entity.Player

// What other plugins (Lineage Bosses, Arcana) may ask of Lineage. Get it through Bukkit's ServicesManager.
interface LineageApi {
    fun lineageOf(player: Player): String?

    fun level(player: Player): Int

    fun giveXp(player: Player, amount: Int)

    fun hasUnlock(player: Player, id: String): Boolean

    fun unlock(player: Player, id: String)

    // Hands out a Saint's Corpse part that isn't in the world yet; false when every part is taken.
    fun awardCorpsePart(player: Player): Boolean
}
