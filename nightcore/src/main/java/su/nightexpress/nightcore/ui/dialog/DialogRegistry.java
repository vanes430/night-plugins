package su.nightexpress.nightcore.ui.dialog;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.nightexpress.nightcore.NightPlugin;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public class DialogRegistry {

    private final NightPlugin                 plugin;
    private final Map<DialogKey<?>, TypedDialog<?>> registry;

    public DialogRegistry(@NotNull NightPlugin plugin) {
        this.plugin = plugin;
        this.registry = new ConcurrentHashMap<>();
    }

    public void clear() {
        this.registry.clear();
    }

    public <T> void register(@NotNull DialogKey<T> key, @NotNull Supplier<TypedDialog<T>> supplier) {
        this.register(key, supplier.get());
    }

    public <T> void register(@NotNull DialogKey<T> key, @NotNull TypedDialog<T> dialog) {
        this.registry.put(key, dialog);
        this.plugin.injectLang(dialog);
    }

    @SuppressWarnings("unchecked")
    public <T> boolean show(@NotNull Player player, @NotNull DialogKey<T> key, @NotNull T data, @Nullable Runnable callback) {
        TypedDialog<T> dialog = (TypedDialog<T>) this.registry.get(key);

        if (dialog == null) {
            this.plugin.warn("Dialog '%s' not found or disabled.".formatted(key.id()));
            return false;
        }

        dialog.show(player, data, callback);
        return true;
    }
}
