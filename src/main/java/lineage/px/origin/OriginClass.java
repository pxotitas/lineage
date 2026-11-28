package lineage.px.origin;

import arcana.px.util.Cooldowns;
import arcana.px.util.Text;
import lineage.px.content.AbilityDef;
import lineage.px.content.ClassDef;
import lineage.px.content.Content;
import lineage.px.content.EffectDef;
import lineage.px.content.NodeDef;
import lineage.px.data.Profile;
import lineage.px.data.Progression;
import lineage.px.effect.Applied;
import lineage.px.effect.AttributeEffects;
import lineage.px.effect.CastEffects;
import lineage.px.script.ScriptAbility;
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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public abstract class OriginClass implements Listener {
    private ClassDef def;
    private final Map<String, Caster> casters = new HashMap<>();
    private final Map<String, Cooldowns> cooldowns = new HashMap<>();
    private final Map<UUID, Integer> shields = new HashMap<>();
    protected Plugin plugin;

    @FunctionalInterface
    public interface Caster {
        boolean cast(Player player, Profile profile);
    }

    public void define(ClassDef def) {
        this.def = def;
    }

    public ClassDef def() {
        return def;
    }

    public String id() {
        return def.id();
    }

    public String name() {
        return def.name();
    }

    public Material icon() {
        return def.icon();
    }

    public List<String> description() {
        return def.description();
    }

    public Homeland homeland() {
        return def.homeland();
    }

    public List<String> affinities() {
        return def.affinities();
    }

    public String passive() {
        return def.passive();
    }

    public String weakness() {
        return def.weakness();
    }

    public List<AbilityDef> abilities() {
        return def.abilities();
    }

    public Plugin pluginRef() {
        return plugin;
    }

    public void enable(Plugin plugin) {
        this.plugin = plugin;
    }

    protected void ability(String id, Caster caster) {
        casters.put(id, caster);
    }

    protected ItemStack createKit() {
        return def.kitMaterial() == null ? null : Kits.create(def.kitMaterial(), def.kitName(), id());
    }

    protected boolean cast(Player player, Profile profile) {
        return false;
    }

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

    public ItemStack kit(Profile profile) {
        ItemStack kit = createKit();
        return kit == null ? null : tune(kit, profile);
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
        AttributeEffects.apply(player, active(player));
    }

    public boolean unlocked(Player player, AbilityDef ability) {
        return ability.unlock() == null || rank(player, ability.unlock()) > 0;
    }

    public boolean kitless(AbilityDef ability) {
        return ability.kitless() != null ? ability.kitless() : def.kitless();
    }

    public boolean canCast(Player player, AbilityDef ability) {
        ItemStack hand = player.getInventory().getItemInMainHand();
        if (Kits.isKit(hand, id())) {
            return true;
        }
        // A lineage with no item at all always casts bare-handed, whatever the toggle says.
        return kitless(ability) && hand.isEmpty() && (def.kitMaterial() == null || Profile.of(player).emptyHand());
    }

    private Caster caster(AbilityDef ability) {
        Caster caster = casters.get(ability.id());
        if (caster != null) {
            return caster;
        }
        if (ability.script() != null) {
            return (player, profile) -> ScriptAbility.run(this, player, ability);
        }
        return ability == def.primary() ? this::cast : null;
    }

    public final void trigger(Player player, AbilityDef ability) {
        Profile profile = Profile.of(player);
        Cooldowns timers = cooldowns.computeIfAbsent(ability.id(), key -> new Cooldowns());
        long remaining = timers.remaining(player.getUniqueId());
        boolean quiet = profile.hud().equals("off");
        if (remaining > 0) {
            if (!quiet) {
                player.sendActionBar(Text.info(ability.name() + ": " + (remaining / 1000 + 1) + "s"));
            }
            return;
        }
        Caster caster = caster(ability);
        if (caster != null && caster.cast(player, profile)) {
            timers.start(player.getUniqueId(), Math.round(cooldownSeconds(player, ability) * 1000));
            if (!quiet) {
                player.sendActionBar(Text.plain(ability.name(), NamedTextColor.GOLD));
            }
            CastEffects.apply(this, player, ability);
            xp(player, 2);
        }
    }

    public long remaining(Player player, AbilityDef ability) {
        Cooldowns timers = cooldowns.get(ability.id());
        return timers == null ? 0 : timers.remaining(player.getUniqueId());
    }

    public void resetCooldowns(Player player) {
        cooldowns.values().forEach(timers -> timers.start(player.getUniqueId(), 0));
    }

    public double cooldownSeconds(Player player, AbilityDef ability) {
        double multiplier = 1 + sum(player, "cooldown", null);
        return Math.max(0.5, param(player, ability.id() + ".cooldown", ability.cooldown()) * Math.max(0.3, multiplier));
    }

    public double param(Player player, String key, double fallback) {
        double value = def.params().getOrDefault(key, fallback);
        return value + sum(player, "param", key);
    }

    public double param(Player player, AbilityDef ability, String key, double fallback) {
        return param(player, ability.id() + "." + key, fallback);
    }

    private double sum(Player player, String type, String key) {
        double total = 0;
        for (Applied applied : active(player)) {
            if (applied.effect().type().equals(type) && (key == null || applied.effect().key().equals(key))) {
                total += applied.value();
            }
        }
        return total;
    }

    public List<Applied> active(Player player) {
        Profile profile = Profile.of(player);
        List<Applied> active = new ArrayList<>();
        for (EffectDef effect : def.effects()) {
            active.add(new Applied(effect, 1));
        }
        ClassDef before = profile.prestige() == null ? null : Content.find(profile.prestige());
        if (before != null) {
            before.effects().forEach(effect -> active.add(new Applied(effect, 1)));
        }
        for (NodeDef node : def.allNodes()) {
            int rank = profile.rank(node.id());
            if (rank > 0) {
                node.effects().forEach(effect -> active.add(new Applied(effect, rank)));
            }
        }
        return active;
    }

    public int points(Player player) {
        return Profile.of(player).points(node -> def.node(node).map(NodeDef::cost).orElse(0));
    }

    public double xpBonus(Player player) {
        return sum(player, "xp", null);
    }

    // True for this lineage and for any lineage that evolved from it, so passives carry over a prestige.
    protected boolean inherits(Player player) {
        return is(player) || id().equals(Profile.of(player).prestige());
    }

    public boolean mastered(Player player) {
        Profile profile = Profile.of(player);
        return def.allNodes().stream().allMatch(node -> profile.rank(node.id()) >= node.max());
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
    public void shield(Player player, double amount, int ticks) {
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
