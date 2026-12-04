package lineage.px.bosses.core

import com.destroystokyo.paper.profile.ProfileProperty
import io.papermc.paper.datacomponent.item.ResolvableProfile
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import org.bukkit.Location
import org.bukkit.NamespacedKey
import org.bukkit.attribute.Attribute
import org.bukkit.entity.Entity
import org.bukkit.entity.Mannequin
import org.bukkit.persistence.PersistentDataType

// The villain's body: a Mannequin wearing the configured skin, tagged so leftovers can be cleaned up.
object BossBody {
    val KEY = NamespacedKey("lineage", "boss")

    fun spawn(at: Location, def: BossDef, entry: BossSettings.Entry, name: Component, title: Component, health: Double): Mannequin =
        at.world.spawn(at, Mannequin::class.java) { body ->
            body.persistentDataContainer.set(KEY, PersistentDataType.STRING, def.id)
            body.isPersistent = false
            body.customName(name)
            body.isCustomNameVisible = true
            body.description = title
            body.isImmovable = false
            skin(entry.skin)?.let { body.profile = it }
            body.getAttribute(Attribute.MAX_HEALTH)?.baseValue = health.coerceAtMost(1024.0)
            body.health = health.coerceAtMost(1024.0)
            body.getAttribute(Attribute.KNOCKBACK_RESISTANCE)?.baseValue = 0.8
            def.equip(body)
        }

    fun idOf(entity: Entity): String? = entity.persistentDataContainer.get(KEY, PersistentDataType.STRING)

    private fun skin(skin: BossSettings.Skin): ResolvableProfile? {
        if (skin.value.isBlank() && skin.patch.isBlank()) return null
        val builder = ResolvableProfile.resolvableProfile()
        if (skin.value.isNotBlank()) builder.addProperty(ProfileProperty("textures", skin.value, skin.signature.ifBlank { null }))
        if (skin.patch.isNotBlank()) builder.skinPatch { it.body(Key.key(skin.patch)) }
        return builder.build()
    }
}
