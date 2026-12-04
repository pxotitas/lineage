package lineage.px.core.menu

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.TextDecoration
import org.bukkit.Material
import org.bukkit.inventory.ItemFlag
import org.bukkit.inventory.ItemStack

object Items {
    fun icon(material: Material, name: Component, lore: List<Component> = emptyList(), glow: Boolean = false, amount: Int = 1): ItemStack =
        ItemStack(material, amount.coerceIn(1, 64)).apply {
            editMeta { meta ->
                meta.displayName(name.decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE))
                meta.lore(lore.map { it.decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE) })
                if (glow) meta.setEnchantmentGlintOverride(true)
                meta.addItemFlags(*ItemFlag.entries.toTypedArray())
            }
        }

    fun filler(): ItemStack = icon(Material.GRAY_STAINED_GLASS_PANE, Component.empty())
}
