package lineage.px.core.corpse

import lineage.px.core.locale.Messages
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemRarity
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import java.util.UUID

// Corpse parts are paper wearing a vanilla model, with the part and a unique id stored on the item.
class CorpseItems(private val messages: Messages) {
    fun make(part: CorpsePart, id: UUID, viewer: Player?): ItemStack = ItemStack(Material.PAPER).apply {
        editMeta { meta ->
            meta.setItemModel(part.model.key)
            meta.setEnchantmentGlintOverride(true)
            meta.setRarity(ItemRarity.EPIC)
            meta.setMaxStackSize(1)
            val locale = viewer?.let(messages::locale) ?: Messages.FALLBACK
            meta.itemName(messages.render(locale, "corpse.parts.${part.key}"))
            meta.lore(listOf(messages.render(locale, "corpse.lore")))
            meta.persistentDataContainer.set(PART, PersistentDataType.STRING, part.key)
            meta.persistentDataContainer.set(ID, PersistentDataType.STRING, id.toString())
        }
    }

    // The part and id on an item, or null if it isn't a corpse part.
    fun read(item: ItemStack?): Pair<CorpsePart, UUID>? {
        if (item == null || item.type != Material.PAPER || !item.hasItemMeta()) return null
        val data = item.itemMeta.persistentDataContainer
        val part = data.get(PART, PersistentDataType.STRING)?.let(CorpsePart::byKey) ?: return null
        val id = data.get(ID, PersistentDataType.STRING)?.let { runCatching { UUID.fromString(it) }.getOrNull() } ?: return null
        return part to id
    }

    companion object {
        val PART = NamespacedKey("lineage", "corpse_part")
        val ID = NamespacedKey("lineage", "corpse_id")
    }
}
