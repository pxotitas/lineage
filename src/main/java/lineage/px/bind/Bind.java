package lineage.px.bind;

import java.util.Locale;

public enum Bind {
    F("F"),
    SHIFT_F("Shift + F"),
    SHIFT_LMB("Shift + Left click"),
    SHIFT_RMB("Shift + Right click"),
    DOUBLE_SNEAK("Double sneak"),
    NONE("Unbound");

    private final String label;

    Bind(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    public Bind next() {
        Bind[] all = values();
        return all[(ordinal() + 1) % all.length];
    }

    public static Bind parse(String raw, Bind fallback) {
        if (raw == null) {
            return fallback;
        }
        String key = raw.trim().toUpperCase(Locale.ROOT).replace('+', '_').replace(' ', '_').replace("__", "_");
        key = switch (key) {
            case "SHIFT_M1", "SHIFT_LEFT", "SNEAK_LMB" -> "SHIFT_LMB";
            case "SHIFT_M2", "SHIFT_RIGHT", "SNEAK_RMB" -> "SHIFT_RMB";
            case "SWAP" -> "F";
            default -> key;
        };
        try {
            return valueOf(key);
        } catch (IllegalArgumentException e) {
            return fallback;
        }
    }
}
