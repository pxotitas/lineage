package lineage.px.classes.gold_experience_requiem

import lineage.px.core.lineage.ClassContext
import lineage.px.core.locale.Messages
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.configuration.ConfigurationSection
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.entity.EntityShootBowEvent
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemRarity
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.ShapedRecipe
import org.bukkit.persistence.PersistentDataType

// The Stand Arrow: crafted (recipe in config.yml `stand-arrow`), used by a level 40 Gold Experience to awaken Requiem.
class StandArrow(private val context: () -> ClassContext) : Listener {
    private val key = NamespacedKey("lineage", "stand_arrow")
    private var registered = false

    private val config: ConfigurationSection? get() = context().services.plugin.config.getConfigurationSection("stand-arrow")

    fun make(player: Player?): ItemStack = ItemStack(Material.ARROW).apply {
        editMeta { meta ->
            val messages = context().services.messages
            meta.setEnchantmentGlintOverride(true)
            meta.setRarity(ItemRarity.EPIC)
            meta.setMaxStackSize(1)
            val locale = player?.let(messages::locale) ?: Messages.FALLBACK
            meta.itemName(messages.render(locale, "classes.gold_experience_requiem.arrow.name"))
            meta.lore(listOf(messages.render(locale, "classes.gold_experience_requiem.arrow.lore")))
            meta.persistentDataContainer.set(key, PersistentDataType.BYTE, 1)
        }
    }

    fun isArrow(item: ItemStack?): Boolean =
        item != null && item.type == Material.ARROW && item.hasItemMeta() && item.itemMeta.persistentDataContainer.has(key)

    fun register() {
        if (registered) return
        registered = true
        val section = config ?: return
        if (!section.getBoolean("enabled", true)) return
        val shape = section.getStringList("shape").takeIf { it.size in 1..3 } ?: return
        val recipe = ShapedRecipe(key, make(null)).shape(*shape.toTypedArray())
        val ingredients = section.getConfigurationSection("ingredients") ?: return
        ingredients.getKeys(false).forEach { symbol ->
            val material = Material.matchMaterial(ingredients.getString(symbol).orEmpty()) ?: return@forEach
            recipe.setIngredient(symbol.first(), material)
        }
        Bukkit.removeRecipe(key)
        Bukkit.addRecipe(recipe)
    }

    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        event.player.discoverRecipe(key)
    }

    @EventHandler(ignoreCancelled = true)
    fun onShoot(event: EntityShootBowEvent) {
        if (isArrow(event.consumable)) event.isCancelled = true
    }

    @EventHandler
    fun onUse(event: PlayerInteractEvent) {
        if (event.hand != EquipmentSlot.HAND || event.action !in USE) return
        val item = event.item
        if (!isArrow(item)) return
        event.isCancelled = true
        val player = event.player
        val data = context().data[player]
        val messages = context().services.messages
        val required = config?.getInt("required-level", 40) ?: 40
        when {
            UNLOCK in data.unlocks -> messages.send(player, "classes.gold_experience_requiem.arrow.already")
            data.lineageId != "gold_experience" -> messages.send(player, "classes.gold_experience_requiem.arrow.need-giorno")
            data.level < required -> messages.send(player, "classes.gold_experience_requiem.arrow.need-level", "level" to required.toString())
            else -> {
                item!!.amount -= 1
                data.unlocks += UNLOCK
                messages.send(player, "classes.gold_experience_requiem.arrow.awakened")
                player.world.spawnParticle(Particle.TOTEM_OF_UNDYING, player.location.add(0.0, 1.0, 0.0), 80, 0.5, 1.0, 0.5, 0.3)
                player.world.playSound(player.location, Sound.ITEM_TOTEM_USE, 1f, 1.2f)
            }
        }
    }

    private companion object {
        const val UNLOCK = "giorno_requiem"
        val USE = setOf(Action.RIGHT_CLICK_AIR, Action.RIGHT_CLICK_BLOCK)
    }
}
