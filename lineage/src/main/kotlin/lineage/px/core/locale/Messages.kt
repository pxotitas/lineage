package lineage.px.core.locale

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver
import org.bukkit.Bukkit
import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.entity.Player
import org.bukkit.plugin.Plugin
import java.io.File
import java.io.InputStreamReader
import java.util.UUID

// Translations from lang/<locale>.yml (bundled, overridable in the plugin folder). `override` returns a player's chosen locale.
class Messages(private val plugin: Plugin, private val override: (Player) -> String?) {
    private val bundles = HashMap<String, YamlConfiguration>()
    private val lastActionBar = HashMap<UUID, Int>()

    fun load() {
        bundles.clear()
        LOCALES.forEach { locale ->
            val path = "lang/$locale.yml"
            val yaml = plugin.getResource(path)?.use { YamlConfiguration.loadConfiguration(InputStreamReader(it, Charsets.UTF_8)) } ?: YamlConfiguration()
            val file = File(plugin.dataFolder, path)
            if (file.exists()) YamlConfiguration.loadConfiguration(file).getValues(true).forEach { (key, value) -> if (value !is org.bukkit.configuration.ConfigurationSection) yaml.set(key, value) }
            bundles[locale] = yaml
        }
    }

    fun locale(player: Player): String {
        override(player)?.takeIf { it in LOCALES }?.let { return it }
        val client = player.locale().toLanguageTag()
        return LOCALES.firstOrNull { it.equals(client, true) }
            ?: LOCALES.firstOrNull { it.substringBefore('-').equals(client.substringBefore('-'), true) }
            ?: FALLBACK
    }

    fun raw(locale: String, key: String): String? = bundles[locale]?.getString(key) ?: bundles[FALLBACK]?.getString(key)

    fun list(locale: String, key: String): List<String> = bundles[locale]?.getStringList(key)?.ifEmpty { null } ?: bundles[FALLBACK]?.getStringList(key).orEmpty()

    fun text(player: Player, key: String, vararg args: Pair<String, String>): Component = render(locale(player), key, *args)

    fun render(locale: String, key: String, vararg args: Pair<String, String>): Component {
        val template = raw(locale, key) ?: return Component.text(key)
        val resolvers = TagResolver.resolver(args.map { (name, value) -> Placeholder.unparsed(name, value) })
        return MiniMessage.miniMessage().deserialize(template, resolvers)
    }

    fun send(player: Player, key: String, vararg args: Pair<String, String>) = player.sendMessage(text(player, key, *args))

    fun actionBar(player: Player, key: String, vararg args: Pair<String, String>) {
        lastActionBar[player.uniqueId] = Bukkit.getCurrentTick()
        player.sendActionBar(text(player, key, *args))
    }

    fun actionBarRecently(player: Player, ticks: Int): Boolean =
        Bukkit.getCurrentTick() - (lastActionBar[player.uniqueId] ?: (Int.MIN_VALUE / 2)) < ticks

    fun abilityName(player: Player, classId: String, abilityId: String): String =
        raw(locale(player), "classes.$classId.abilities.$abilityId.name") ?: abilityId

    fun className(player: Player, classId: String): String = raw(locale(player), "classes.$classId.name") ?: classId

    fun plain(player: Player, key: String): String =
        net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer.plainText().serialize(text(player, key))

    fun forget(player: UUID) {
        lastActionBar.remove(player)
    }

    companion object {
        val LOCALES = listOf("en-US", "pt-BR", "es-ES")
        const val FALLBACK = "en-US"
    }
}
