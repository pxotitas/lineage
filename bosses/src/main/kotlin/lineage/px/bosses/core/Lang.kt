package lineage.px.bosses.core

import lineage.px.api.LineageApi
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.ComponentLike
import net.kyori.adventure.text.minimessage.MiniMessage
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver
import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.entity.Player
import org.bukkit.plugin.Plugin
import java.io.InputStreamReader

class Lang(plugin: Plugin, private val api: LineageApi) {
    private val bundles = LOCALES.associateWith { locale ->
        plugin.getResource("lang/$locale.yml")?.use { YamlConfiguration.loadConfiguration(InputStreamReader(it, Charsets.UTF_8)) } ?: YamlConfiguration()
    }

    fun raw(locale: String, key: String): String? = bundles[locale]?.getString(key) ?: bundles[FALLBACK]?.getString(key)

    // Placeholder values: a Component is inserted formatted, anything else as plain text.
    fun render(locale: String, key: String, vararg args: Pair<String, Any>): Component {
        val template = raw(locale, key) ?: return Component.text(key)
        val resolvers = args.map { (k, v) -> if (v is ComponentLike) Placeholder.component(k, v) else Placeholder.unparsed(k, v.toString()) }
        return MiniMessage.miniMessage().deserialize(template, TagResolver.resolver(resolvers))
    }

    fun text(player: Player, key: String, vararg args: Pair<String, Any>): Component = render(api.locale(player), key, *args)

    fun send(player: Player, key: String, vararg args: Pair<String, Any>) = player.sendMessage(text(player, key, *args))

    fun plain(player: Player, key: String): String = raw(api.locale(player), key) ?: key

    companion object {
        val LOCALES = listOf("en-US", "pt-BR", "es-ES")
        const val FALLBACK = "en-US"
    }
}
