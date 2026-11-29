package lineage.px.locale;

import com.maxmind.geoip2.DatabaseReader;
import com.maxmind.geoip2.exception.GeoIp2Exception;
import lineage.px.LineagePlugin;
import lineage.px.origin.OriginClass;
import lineage.px.content.AbilityDef;
import lineage.px.content.NodeDef;
import com.destroystokyo.paper.ClientOption;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.persistence.PersistentDataType;

import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** First-join language selection. IPs are queried locally and never persisted or logged. */
public final class LanguageService implements Listener, AutoCloseable {
    public static final String EN = "en-US";
    public static final String PT = "pt-BR";
    public static final String ES = "es-ES";
    private static final Set<String> SUPPORTED = Set.of(EN, PT, ES);
    private static final Set<String> SPANISH_COUNTRIES = Set.of(
            "AR", "BO", "CL", "CO", "CR", "CU", "DO", "EC", "ES", "GQ", "GT", "HN",
            "MX", "NI", "PA", "PE", "PR", "PY", "SV", "UY", "VE"
    );

    private final LineagePlugin plugin;
    private final NamespacedKey languageKey;
    private final Map<String, YamlConfiguration> files;
    private DatabaseReader database;

    public LanguageService(LineagePlugin plugin) {
        this.plugin = plugin;
        this.languageKey = new NamespacedKey(plugin, "language");
        File folder = new File(plugin.getDataFolder(), "lang");
        folder.mkdirs();
        for (String locale : SUPPORTED) {
            String resource = "lang/" + locale + ".yml";
            File target = new File(plugin.getDataFolder(), resource);
            if (!target.exists()) plugin.saveResource(resource, false);
        }
        this.files = Map.of(
                EN, YamlConfiguration.loadConfiguration(new File(folder, EN + ".yml")),
                PT, YamlConfiguration.loadConfiguration(new File(folder, PT + ".yml")),
                ES, YamlConfiguration.loadConfiguration(new File(folder, ES + ".yml"))
        );
        loadDatabase();
    }

    private void loadDatabase() {
        if (!plugin.getConfig().getBoolean("language.auto-detect-by-ip", true)) return;
        String path = plugin.getConfig().getString("language.geoip.database", "GeoLite2-Country.mmdb");
        File file = new File(plugin.getDataFolder(), path);
        if (!file.isAbsolute()) file = new File(plugin.getDataFolder(), path);
        if (!file.isFile()) {
            plugin.getLogger().warning("GeoLite2 database not found at " + file.getPath()
                    + "; first-join language detection will fall back to the Minecraft client locale.");
            return;
        }
        try {
            database = new DatabaseReader.Builder(file).build();
            plugin.getLogger().info("Loaded local GeoLite2 country database for first-join language detection.");
        } catch (IOException exception) {
            plugin.getLogger().warning("Could not load GeoLite2 database: " + exception.getMessage());
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onFirstJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        if (player.getPersistentDataContainer().has(languageKey, PersistentDataType.STRING)) return;
        String locale = detect(player);
        setLanguage(player, locale);
        plugin.getLogger().info("Selected " + locale + " for first-time player " + player.getUniqueId() + ".");
    }

    public String detect(Player player) {
        boolean preferClient = plugin.getConfig().getBoolean("language.prefer-client-locale", false);
        if (preferClient) {
            String client = clientLocale(player.getClientOption(ClientOption.LOCALE));
            if (client != null) return client;
        }
        if (database != null && plugin.getConfig().getBoolean("language.auto-detect-by-ip", true)) {
            InetAddress address = player.getAddress() == null ? null : player.getAddress().getAddress();
            if (address != null && !address.isAnyLocalAddress() && !address.isLoopbackAddress()
                    && !address.isSiteLocalAddress()) {
                try {
                    String country = database.country(address).country().isoCode();
                    String mapped = countryLocale(country);
                    if (mapped != null) return mapped;
                } catch (IOException | GeoIp2Exception ignored) {
                    // Unknown or unlisted address: use the client locale below.
                }
            }
        }
        String client = clientLocale(player.getClientOption(ClientOption.LOCALE));
        if (client != null) return client;
        String fallback = plugin.getConfig().getString("language.default", EN);
        return fallback != null && SUPPORTED.contains(fallback) ? fallback : EN;
    }

    private static String countryLocale(String country) {
        if ("BR".equalsIgnoreCase(country)) return PT;
        if (country != null && SPANISH_COUNTRIES.contains(country.toUpperCase(Locale.ROOT))) return ES;
        return null;
    }

    private static String clientLocale(String locale) {
        if (locale == null) return null;
        String normalized = locale.replace('_', '-').toLowerCase(Locale.ROOT);
        if (normalized.startsWith("pt")) return PT;
        if (normalized.startsWith("es")) return ES;
        if (normalized.startsWith("en")) return EN;
        return null;
    }

    public String locale(Player player) {
        String saved = player.getPersistentDataContainer().get(languageKey, PersistentDataType.STRING);
        if (saved != null && SUPPORTED.contains(saved)) return saved;
        String client = clientLocale(player.getClientOption(ClientOption.LOCALE));
        return client == null ? EN : client;
    }

    public boolean setLanguage(Player player, String locale) {
        if (!SUPPORTED.contains(locale)) return false;
        player.getPersistentDataContainer().set(languageKey, PersistentDataType.STRING, locale);
        return true;
    }

    public String text(Player player, String key, String fallback) {
        YamlConfiguration selected = files.get(locale(player));
        String value = selected.getString(key);
        if (value == null) value = files.get(EN).getString(key);
        return value == null ? fallback : value;
    }

    public String text(Player player, String key, String fallback, Map<String, String> values) {
        String result = text(player, key, fallback);
        for (Map.Entry<String, String> entry : values.entrySet()) {
            result = result.replace("{" + entry.getKey() + "}", entry.getValue());
        }
        return result;
    }

    public List<String> list(Player player, String key, List<String> fallback) {
        List<String> selected = files.get(locale(player)).getStringList(key);
        if (!selected.isEmpty()) return selected;
        List<String> english = files.get(EN).getStringList(key);
        return english.isEmpty() ? fallback : english;
    }

    public String className(Player player, OriginClass origin) {
        return text(player, "classes." + origin.id() + ".name", origin.name());
    }

    public List<String> classDescription(Player player, OriginClass origin) {
        return list(player, "classes." + origin.id() + ".description", origin.description());
    }

    public String classPassive(Player player, OriginClass origin) {
        return text(player, "classes." + origin.id() + ".passive", origin.passive());
    }

    public String classWeakness(Player player, OriginClass origin) {
        return text(player, "classes." + origin.id() + ".weakness", origin.weakness());
    }

    public String homelandLabel(Player player, OriginClass origin) {
        return text(player, "classes." + origin.id() + ".homeland", origin.homeland().label());
    }

    public String enchantmentName(Player player, String id, String fallback) {
        return text(player, "enchantments." + id + ".name", fallback);
    }

    public List<String> enchantmentDescription(Player player, String id, List<String> fallback) {
        return list(player, "enchantments." + id + ".description", fallback);
    }

    public String abilityName(Player player, OriginClass origin, AbilityDef ability) {
        return text(player, "classes." + origin.id() + ".abilities." + ability.id() + ".name", ability.name());
    }

    public String abilityDescription(Player player, OriginClass origin, AbilityDef ability) {
        return text(player, "classes." + origin.id() + ".abilities." + ability.id() + ".description", ability.description());
    }

    public String nodeName(Player player, OriginClass origin, AbilityDef ability, NodeDef node) {
        String key = "classes." + origin.id() + "." + (ability == null ? "tree" : "abilities." + ability.id() + ".tree") + "." + node.id() + ".name";
        return text(player, key, node.name());
    }

    public String nodeDescription(Player player, OriginClass origin, AbilityDef ability, NodeDef node) {
        String key = "classes." + origin.id() + "." + (ability == null ? "tree" : "abilities." + ability.id() + ".tree") + "." + node.id() + ".description";
        return text(player, key, node.description());
    }

    @Override
    public void close() {
        if (database != null) {
            try { database.close(); } catch (IOException ignored) { }
        }
    }
}
