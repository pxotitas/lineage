package lineage.px.core.menu

import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.event.inventory.ClickType
import org.bukkit.inventory.Inventory
import org.bukkit.inventory.InventoryHolder
import org.bukkit.inventory.ItemStack

// A chest menu that redraws itself; each slot can carry a click action.
abstract class Menu(val viewer: Player, rows: Int, title: Component) : InventoryHolder {
    private val inventory: Inventory = Bukkit.createInventory(this, rows * 9, title)
    private val actions = HashMap<Int, (ClickType) -> Unit>()

    override fun getInventory(): Inventory = inventory

    protected abstract fun draw()

    protected fun set(slot: Int, item: ItemStack, action: ((ClickType) -> Unit)? = null) {
        if (slot !in 0 until inventory.size) return
        inventory.setItem(slot, item)
        if (action != null) actions[slot] = action else actions.remove(slot)
    }

    protected fun fill() {
        val filler = Items.filler()
        (0 until inventory.size).filter { inventory.getItem(it) == null }.forEach { inventory.setItem(it, filler) }
    }

    fun open() {
        redraw()
        viewer.openInventory(inventory)
    }

    fun redraw() {
        inventory.clear()
        actions.clear()
        draw()
    }

    fun click(slot: Int, type: ClickType) {
        actions[slot]?.invoke(type)
    }
}
