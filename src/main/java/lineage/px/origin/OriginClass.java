package lineage.px.origin;

import arcana.px.util.Cooldowns;
import arcana.px.util.Text;
import lineage.px.data.Profile;
import lineage.px.data.Progression;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Biome;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public abstract class OriginClass implements Listener {
    private final ClassInfo info;
    private final Cooldowns cooldowns = new Cooldowns();
    private final Map<UUID, Integer> shields = new HashMap<>();
    protected Plugin plugin;

    protected OriginClass(ClassInfo info) {
        this.info = info;
    }

    public String id() {
        return info.id;
    }

    public String name() {
        return info.name;
    }

    public Material icon() {
        return info.icon;
    }

    public List<String> description() {
        return info.description;
    }

    public Homeland homeland() {
        return info.homeland;
    }

    public List<String> affinities() {
        return info.affinities;
    }

    public List<Skill> skills() {
        return info.skills;
    }

    public List<String> branches() {
        return info.branches;
    }

    public String passive() {
        return info.passive;
    }

    public String weakness() {
        return info.weakness;
    }

    public String abilityName() {
        return info.abilityName;
    }

    public String abilityDescription() {
        return info.abilityDescription;
    }

    public int baseCooldown() {
        return info.cooldownSeconds;
    }

    public void enable(Plugin plugin) {
        this.plugin = plugin;
    }

    protected abstract ItemStack createKit();

    protected abstract boolean cast(Player player, Profile profile);

    protected ItemStack tune(ItemStack kit, Profile profile) {
        return kit;
    }

    protected void attributes(Player player, Profile profile) {
    }

    public void tick(Player player, Profile profile) {
    }

    public void welcome(Player player) {
    }

    public void release(Player player) {
    }

    public void disable() {
    }

    protected long cooldownMillis(Profile profile) {
        return info.cooldownSeconds * 1000L;
    }

    public ItemStack kit(Profile profile) {
        return tune(createKit(), profile);
    }

    public void refresh(Player player) {
        Profile profile = Profile.of(player);
        var inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            ItemStack item = inventory.getItem(slot);
            if (Kits.isKit(item, id())) {
                inventory.setItem(slot, tune(item, profile));
            }
        }
        Attributes.clear(player);
        attributes(player, profile);
    }

    public final void trigger(Player player) {
        Profile profile = Profile.of(player);
        long remaining = cooldowns.remaining(player.getUniqueId());
        if (remaining > 0) {
            player.sendActionBar(Text.info(info.abilityName + ": " + (remaining / 1000 + 1) + "s"));
            return;
        }
        if (cast(player, profile)) {
            cooldowns.start(player.getUniqueId(), cooldownMillis(profile));
            player.sendActionBar(Text.plain(info.abilityName, NamedTextColor.GOLD));
            xp(player, 2);
        }
    }

    protected boolean is(Player player) {
        return id().equals(Profile.of(player).classId());
    }

    protected int rank(Player player, String skill) {
        return Profile.of(player).rank(skill);
    }

    protected void xp(Player player, int amount) {
        Progression.grant(player, amount);
    }

    protected boolean holdingKit(Player player) {
        return Kits.isKit(player.getInventory().getItemInMainHand(), id());
    }

    protected LivingEntity aimed(Player player, int range) {
        Entity target = player.getTargetEntity(range, false);
        return target instanceof LivingEntity living && !living.isDead() ? living : null;
    }

    protected static void effect(Player player, PotionEffectType type, int amplifier) {
        player.addPotionEffect(new PotionEffect(type, 60, amplifier, true, false, true));
    }

    protected static boolean inBiome(Player player, Set<Biome> biomes) {
        return biomes.contains(player.getLocation().getBlock().getBiome());
    }

    protected static boolean inSunlight(Player player) {
        return player.getWorld().isDayTime() && !player.getWorld().hasStorm()
                && player.getLocation().getBlock().getLightFromSky() >= 15;
    }

    protected static boolean heat(EntityDamageEvent event) {
        var type = event.getDamageSource().getDamageType();
        return type == DamageType.IN_FIRE || type == DamageType.ON_FIRE
                || type == DamageType.LAVA || type == DamageType.HOT_FLOOR
                || type == DamageType.CAMPFIRE;
    }

    // Absorption can't go past the MAX_ABSORPTION attribute, which is 0 on players without an effect,
    // so the cap is raised for as long as the shield lasts.
    protected void shield(Player player, double amount, int ticks) {
        UUID id = player.getUniqueId();
        int stamp = shields.merge(id, 1, Integer::sum);
        Attributes.add(player, Attribute.MAX_ABSORPTION, id() + "_shield", amount);
        player.setAbsorptionAmount(Math.max(player.getAbsorptionAmount(), amount));
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            if (shields.get(id) == stamp) {
                shields.remove(id);
                Attributes.add(player, Attribute.MAX_ABSORPTION, id() + "_shield", 0);
            }
        }, ticks);
    }

    protected static boolean underground(Player player) {
        return player.getLocation().getBlock().getLightFromSky() < 4;
    }
}
