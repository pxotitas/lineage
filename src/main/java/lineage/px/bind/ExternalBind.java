package lineage.px.bind;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

public final class ExternalBind {
    private final Plugin owner;
    private final String id;
    private final Bind defaultBind;
    private final Function<Player, Component> name;
    private final Function<Player, List<Component>> description;
    private final Consumer<Player> action;

    public ExternalBind(
            Plugin owner,
            String id,
            Bind defaultBind,
            Function<Player, Component> name,
            Function<Player, List<Component>> description,
            Consumer<Player> action
    ) {
        this.owner = Objects.requireNonNull(owner);
        this.id = Objects.requireNonNull(id);
        this.defaultBind = Objects.requireNonNull(defaultBind);
        this.name = Objects.requireNonNull(name);
        this.description = Objects.requireNonNull(description);
        this.action = Objects.requireNonNull(action);
        if (id.isBlank()) throw new IllegalArgumentException("External bind ID cannot be blank.");
    }

    public Plugin owner() { return owner; }
    public String id() { return id; }
    public Bind defaultBind() { return defaultBind; }
    public Bind emptyHandBind() { return Bind.SHIFT_F; }
    public Component name(Player player) { return name.apply(player); }
    public List<Component> description(Player player) { return List.copyOf(description.apply(player)); }
    public void cast(Player player) { action.accept(player); }
}
