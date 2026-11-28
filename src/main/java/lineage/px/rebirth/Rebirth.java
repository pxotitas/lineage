package lineage.px.rebirth;

import arcana.px.util.Text;
import lineage.px.Lineage;
import lineage.px.menu.ClassSelectMenu;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class Rebirth implements Listener {
    private static final NamespacedKey ITEM = new NamespacedKey("lineage", "rebirth");
    private static final NamespacedKey RECIPE = new NamespacedKey("lineage", "rebirth_star");

    private final JavaPlugin plugin;
    private final Lineage lineage;
    private ItemStack template = new ItemStack(Material.NETHER_STAR);

    public Rebirth(JavaPlugin plugin, Lineage lineage) {
        this.plugin = plugin;
        this.lineage = lineage;
    }

    public void load() {
        ConfigurationSection section = plugin.getConfig().getConfigurationSection("rebirth");
        if (section == null) {
            section = plugin.getConfig().createSection("rebirth");
        }
        Material material = Material.matchMaterial(section.getString("material", "NETHER_STAR"));
        if (material == null || !material.isItem()) {
            plugin.getLogger().warning("rebirth.material is not an item, using NETHER_STAR.");
            material = Material.NETHER_STAR;
        }
        Component name = MiniMessage.miniMessage().deserialize(section.getString("name", "<gold>Rebirth Star"))
                .decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE);
        template = new ItemStack(material);
        template.editMeta(meta -> {
            meta.customName(name);
            meta.lore(List.of(Text.gray("Right-click to choose a new lineage."),
                    Text.plain("Your level and skills start over.", NamedTextColor.RED)));
            meta.setEnchantmentGlintOverride(true);
            meta.getPersistentDataContainer().set(ITEM, PersistentDataType.BOOLEAN, true);
        });

        plugin.getServer().removeRecipe(RECIPE);
        if (!section.getBoolean("craftable", true)) {
            return;
        }
        try {
            ShapedRecipe recipe = new ShapedRecipe(RECIPE, template);
            recipe.shape(section.getStringList("recipe.shape").toArray(String[]::new));
            ConfigurationSection ingredients = section.getConfigurationSection("recipe.ingredients");
            if (ingredients == null) {
                throw new IllegalArgumentException("rebirth.recipe.ingredients is missing");
            }
            for (String key : ingredients.getKeys(false)) {
                Material ingredient = Material.matchMaterial(ingredients.getString(key, ""));
                if (key.length() != 1 || ingredient == null) {
                    throw new IllegalArgumentException("bad ingredient '" + key + "'");
                }
                recipe.setIngredient(key.charAt(0), ingredient);
            }
            plugin.getServer().addRecipe(recipe);
        } catch (RuntimeException exception) {
            plugin.getLogger().warning("The Rebirth Star recipe is invalid (" + exception.getMessage() + "), it won't be craftable.");
        }
    }

    public ItemStack create() {
        return template.clone();
    }

    public static boolean is(ItemStack item) {
        return item != null && !item.isEmpty() && item.getPersistentDataContainer().has(ITEM, PersistentDataType.BOOLEAN);
    }

    public boolean take(Player player) {
        PlayerInventory inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            ItemStack item = inventory.getItem(slot);
            if (is(item)) {
                item.setAmount(item.getAmount() - 1);
                inventory.setItem(slot, item.getAmount() > 0 ? item : null);
                return true;
            }
        }
        return false;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onUse(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND
                || (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK)
                || !is(event.getItem())) {
            return;
        }
        event.setCancelled(true);
        new ClassSelectMenu(lineage, event.getPlayer(), true).open(event.getPlayer());
    }

    @EventHandler(ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        if (is(event.getItemInHand())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onCraft(PrepareItemCraftEvent event) {
        for (ItemStack item : event.getInventory().getMatrix()) {
            if (is(item)) {
                event.getInventory().setResult(null);
                return;
            }
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        event.getPlayer().discoverRecipe(RECIPE);
    }
}
