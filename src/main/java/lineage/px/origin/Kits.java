package lineage.px.origin;

import arcana.px.api.Arcana;
import arcana.px.enchant.ArcanaEnchant;
import arcana.px.util.Text;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

public final class Kits {
    private static final NamespacedKey KIT = new NamespacedKey("lineage", "kit");

    private Kits() {
    }

    public static ItemStack create(Material material, String name, String classId) {
        ItemStack item = new ItemStack(material);
        item.editMeta(meta -> {
            meta.customName(Text.plain(name, NamedTextColor.GOLD));
            meta.lore(List.of(Text.gray("Lineage item. Stays with you on death."),
                    Text.gray("Your abilities and binds are in /class.")));
            meta.setUnbreakable(true);
            meta.getPersistentDataContainer().set(KIT, PersistentDataType.STRING, classId);
        });
        return item;
    }

    public static boolean isKit(ItemStack item) {
        return item != null && !item.isEmpty() && item.getPersistentDataContainer().has(KIT, PersistentDataType.STRING);
    }

    public static boolean isKit(ItemStack item, String classId) {
        return isKit(item) && classId.equals(item.getPersistentDataContainer().get(KIT, PersistentDataType.STRING));
    }

    public static List<ItemStack> find(Player player, String classId) {
        List<ItemStack> kits = new ArrayList<>();
        for (ItemStack item : player.getInventory().getContents()) {
            if (isKit(item, classId)) {
                kits.add(item);
            }
        }
        return kits;
    }

    public static void set(ItemStack item, Enchantment enchantment, int level) {
        if (enchantment == null) {
            return;
        }
        item.removeEnchantment(enchantment);
        if (level > 0) {
            item.addUnsafeEnchantment(enchantment, level);
        }
    }

    public static Enchantment arcana(String id) {
        return Arcana.find(id).map(ArcanaEnchant::handle).orElse(null);
    }

    public static int scale(int level, int from, int to) {
        return from + (to - from) * (Math.min(level, 30) - 1) / 29;
    }
}
