package lineage.px.core.lineage

import lineage.px.core.locale.Messages
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemRarity
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType

class RebirthStar(private val messages: Messages) {
    private val key = NamespacedKey("lineage", "rebirth_star")

    fun make(player: Player?): ItemStack = ItemStack(Material.NETHER_STAR).apply {
        editMeta { meta ->
            val locale = player?.let(messages::locale) ?: Messages.FALLBACK
            meta.setEnchantmentGlintOverride(true)
            meta.setRarity(ItemRarity.EPIC)
            meta.itemName(messages.render(locale, "rebirth.star.name"))
            meta.lore(listOf(messages.render(locale, "rebirth.star.lore")))
            meta.persistentDataContainer.set(key, PersistentDataType.BYTE, 1)
        }
    }

    fun isStar(item: ItemStack?): Boolean =
        item != null && item.type == Material.NETHER_STAR && item.hasItemMeta() && item.itemMeta.persistentDataContainer.has(key)

    fun has(player: Player): Boolean = player.inventory.contents.any(::isStar)

    fun consume(player: Player): Boolean {
        val slot = player.inventory.contents.indexOfFirst(::isStar)
        if (slot < 0) return false
        val stack = player.inventory.getItem(slot) ?: return false
        stack.amount -= 1
        player.inventory.setItem(slot, stack.takeIf { it.amount > 0 })
        return true
    }
}
