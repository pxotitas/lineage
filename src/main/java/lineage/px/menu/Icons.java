package lineage.px.menu;

import arcana.px.util.Text;
import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

public final class Icons {
    private Icons() {
    }

    public static ItemStack head(Player player, Component name, List<Component> lore) {
        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        head.editMeta(SkullMeta.class, meta -> {
            meta.setOwningPlayer(player);
            meta.customName(name);
            meta.lore(lore);
        });
        return head;
    }

    public static ItemStack texturedHead(String texture) {
        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        String json = "{\"textures\":{\"SKIN\":{\"url\":\"http://textures.minecraft.net/texture/" + texture + "\"}}}";
        PlayerProfile profile = Bukkit.createProfile(UUID.nameUUIDFromBytes(texture.getBytes(StandardCharsets.UTF_8)), null);
        profile.setProperty(new ProfileProperty("textures",
                Base64.getEncoder().encodeToString(json.getBytes(StandardCharsets.UTF_8))));
        head.editMeta(SkullMeta.class, meta -> meta.setPlayerProfile(profile));
        return head;
    }

    public static ItemStack named(ItemStack item, Component name, List<Component> lore) {
        item.editMeta(meta -> {
            meta.customName(name);
            meta.lore(lore);
            meta.addItemFlags(ItemFlag.values());
        });
        return item;
    }

    public static List<Component> wrap(String text, TextColor color) {
        List<Component> lines = new ArrayList<>();
        StringBuilder line = new StringBuilder();
        for (String word : text.split(" ")) {
            if (!line.isEmpty() && line.length() + word.length() + 1 > 36) {
                lines.add(Text.plain(line.toString(), color));
                line.setLength(0);
            }
            line.append(line.isEmpty() ? "" : " ").append(word);
        }
        if (!line.isEmpty()) {
            lines.add(Text.plain(line.toString(), color));
        }
        return lines;
    }

    public static List<Component> wrap(String label, String text, TextColor labelColor) {
        List<Component> lines = wrap(text, NamedTextColor.GRAY);
        if (!lines.isEmpty()) {
            lines.set(0, Text.plain(label + ": ", labelColor).append(lines.getFirst()));
        }
        return lines;
    }
}
