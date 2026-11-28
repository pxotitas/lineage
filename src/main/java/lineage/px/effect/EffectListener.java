package lineage.px.effect;

import lineage.px.Lineage;
import lineage.px.origin.Attributes;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.NamespacedKey;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public final class EffectListener implements Listener {
    private final Lineage lineage;

    public EffectListener(Lineage lineage) {
        this.lineage = lineage;
    }

    public void tick(Player player) {
        lineage.classOf(player).ifPresent(origin -> {
            List<Applied> active = origin.active(player);
            Map<String, Double> conditional = new HashMap<>();
            for (Applied applied : active) {
                var effect = applied.effect();
                if (!Conditions.test(effect.str("when", null), player, origin)) {
                    continue;
                }
                if (effect.type().equals("potion")) {
                    PotionEffectType type = potion(effect.key());
                    if (type != null) {
                        int amplifier = (int) Math.max(0, effect.num("amplifier", applied.rank() - 1));
                        player.addPotionEffect(new PotionEffect(type, 60, amplifier, true, false, true));
                    }
                } else if (effect.type().equals("attribute") && effect.str("when", null) != null) {
                    conditional.merge(effect.key().toLowerCase(Locale.ROOT) + "|" + effect.str("op", "add"), applied.value(), Double::sum);
                }
            }
            conditionalAttributes(player, conditional);
        });
    }

    private static void conditionalAttributes(Player player, Map<String, Double> totals) {
        for (Attribute attribute : Registry.ATTRIBUTE) {
            var instance = player.getAttribute(attribute);
            if (instance == null) {
                continue;
            }
            for (AttributeModifier modifier : instance.getModifiers()) {
                if (modifier.getKey().getNamespace().equals("lineage") && modifier.getKey().getKey().startsWith("fxc_")) {
                    String id = attribute.getKey().getKey() + "|" + (modifier.getOperation() == AttributeModifier.Operation.ADD_SCALAR ? "mul" : "add");
                    if (!totals.containsKey(id) && !totals.containsKey(id.replace("|mul", "|multiply"))) {
                        instance.removeModifier(modifier);
                    }
                }
            }
        }
        totals.forEach((key, value) -> {
            String[] split = key.split("\\|");
            Attribute attribute = AttributeEffects.attribute(split[0]);
            if (attribute != null) {
                boolean multiply = split[1].startsWith("mul");
                Attributes.set(player, attribute, "fxc_" + attribute.getKey().getKey() + (multiply ? "_mul" : "_add"), value,
                        multiply ? AttributeModifier.Operation.ADD_SCALAR : AttributeModifier.Operation.ADD_NUMBER);
            }
        });
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof LivingEntity target)) {
            return;
        }
        Entity damager = event.getDamager();
        boolean projectile = damager instanceof Projectile;
        Player player = damager instanceof Player direct ? direct
                : damager instanceof Projectile shot && shot.getShooter() instanceof Player shooter ? shooter : null;
        if (player == null || player.equals(target)) {
            return;
        }
        OriginClass origin = lineage.classOf(player).orElse(null);
        if (origin == null) {
            return;
        }
        double bonus = 0;
        double steal = 0;
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (Applied applied : origin.active(player)) {
            var effect = applied.effect();
            if (!Targets.matches(effect.str("vs", null), target) || !with(effect.str("with", null), player, origin, projectile)
                    || !Conditions.test(effect.str("when", null), player, origin)) {
                continue;
            }
            switch (effect.type()) {
                case "damage" -> bonus += applied.value();
                case "lifesteal" -> steal += applied.value();
                case "on_hit" -> {
                    double chance = effect.num("chance", 0) + applied.value();
                    if (chance <= 0 || random.nextDouble() < chance) {
                        onHit(effect.key(), effect, target);
                    }
                }
                default -> {
                }
            }
        }
        if (bonus != 0) {
            event.setDamage(Math.max(0, event.getDamage() * (1 + bonus)));
        }
        if (steal > 0) {
            heal(player, event.getFinalDamage() * steal);
        }
    }

    private static boolean with(String with, Player player, OriginClass origin, boolean projectile) {
        if (with == null || with.equalsIgnoreCase("any")) {
            return true;
        }
        return switch (with.toLowerCase(Locale.ROOT)) {
            case "melee" -> !projectile;
            case "projectile" -> projectile;
            case "kit" -> Kits.isKit(player.getInventory().getItemInMainHand(), origin.id());
            case "empty_hand" -> !projectile && player.getInventory().getItemInMainHand().isEmpty();
            default -> true;
        };
    }

    private static void onHit(String what, lineage.px.content.EffectDef effect, LivingEntity target) {
        int ticks = (int) Math.round(effect.num("seconds", 3) * 20);
        switch (what.toLowerCase(Locale.ROOT)) {
            case "fire" -> target.setFireTicks(Math.max(target.getFireTicks(), ticks));
            case "freeze" -> target.setFreezeTicks(Math.min(target.getMaxFreezeTicks() + ticks, target.getFreezeTicks() + ticks));
            case "launch" -> target.setVelocity(target.getVelocity().setY(effect.num("power", 0.6)));
            default -> {
                PotionEffectType type = potion(what);
                if (type != null) {
                    target.addPotionEffect(new PotionEffect(type, ticks, (int) effect.num("amplifier", 0)));
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHurt(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }
        lineage.classOf(player).ifPresent(origin -> {
            double reduction = 0;
            for (Applied applied : origin.active(player)) {
                var effect = applied.effect();
                if (effect.type().equals("resist") && DamageKinds.matches(effect.key(), event.getDamageSource())
                        && Conditions.test(effect.str("when", null), player, origin)) {
                    reduction += applied.value();
                }
            }
            if (reduction != 0) {
                event.setDamage(Math.max(0, event.getDamage() * (1 - Math.min(0.8, reduction))));
            }
        });
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer == null) {
            return;
        }
        lineage.classOf(killer).ifPresent(origin -> {
            for (Applied applied : origin.active(killer)) {
                var effect = applied.effect();
                if (!effect.type().equals("on_kill") || !Targets.matches(effect.str("vs", null), event.getEntity())
                        || !Conditions.test(effect.str("when", null), killer, origin)) {
                    continue;
                }
                double amount = effect.num("amount", 0) + applied.value();
                int ticks = (int) Math.round(effect.num("seconds", 3) * 20);
                switch (effect.key().toLowerCase(Locale.ROOT)) {
                    case "heal" -> heal(killer, amount);
                    case "absorption" -> origin.shield(killer, amount, ticks);
                    case "food" -> killer.setFoodLevel(Math.min(20, killer.getFoodLevel() + (int) Math.round(amount)));
                    default -> {
                        PotionEffectType type = potion(effect.key());
                        if (type != null) {
                            killer.addPotionEffect(new PotionEffect(type, ticks, (int) effect.num("amplifier", 0)));
                        }
                    }
                }
            }
        });
    }

    private static void heal(Player player, double amount) {
        var max = player.getAttribute(Attribute.MAX_HEALTH);
        if (amount > 0 && !player.isDead()) {
            player.setHealth(Math.min(max == null ? 20 : max.getValue(), player.getHealth() + amount));
        }
    }

    public static PotionEffectType potion(String name) {
        if (name == null) {
            return null;
        }
        String key = name.toLowerCase(Locale.ROOT);
        return Registry.MOB_EFFECT.get(NamespacedKey.fromString(key.contains(":") ? key : "minecraft:" + key));
    }
}
