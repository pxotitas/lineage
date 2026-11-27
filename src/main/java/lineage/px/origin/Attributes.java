package lineage.px.origin;

import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.EquipmentSlotGroup;

public final class Attributes {
    private Attributes() {
    }

    public static void set(LivingEntity entity, Attribute attribute, String key, double amount, AttributeModifier.Operation operation) {
        AttributeInstance instance = entity.getAttribute(attribute);
        if (instance == null) {
            return;
        }
        NamespacedKey id = new NamespacedKey("lineage", key);
        instance.removeModifier(id);
        if (amount != 0) {
            instance.addModifier(new AttributeModifier(id, amount, operation, EquipmentSlotGroup.ANY));
        }
    }

    public static void add(LivingEntity entity, Attribute attribute, String key, double amount) {
        set(entity, attribute, key, amount, AttributeModifier.Operation.ADD_NUMBER);
    }

    public static void multiply(LivingEntity entity, Attribute attribute, String key, double amount) {
        set(entity, attribute, key, amount, AttributeModifier.Operation.ADD_SCALAR);
    }

    public static void clear(LivingEntity entity) {
        for (Attribute attribute : Registry.ATTRIBUTE) {
            AttributeInstance instance = entity.getAttribute(attribute);
            if (instance == null) {
                continue;
            }
            for (AttributeModifier modifier : instance.getModifiers()) {
                if (modifier.getKey().getNamespace().equals("lineage")) {
                    instance.removeModifier(modifier);
                }
            }
        }
    }
}
