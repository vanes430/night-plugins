package su.nightexpress.nightcore.ui.dialog;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.nightexpress.nightcore.bridge.dialog.wrap.WrappedDialog;
import su.nightexpress.nightcore.locale.LangContainer;
import su.nightexpress.nightcore.util.text.night.wrapper.TagWrappers;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Typed dialog definition shown through {@link Dialogs}: implementations build a
 * {@link WrappedDialog} for a given source object. Pair with {@link DialogRegistry}
 * for named registration, or call {@link #show(Player, Object, Runnable)} directly.
 */
public abstract class TypedDialog<T> implements LangContainer {

    private static final Map<UUID, Runnable> CALLBACKS = new ConcurrentHashMap<>();

    @NotNull
    public abstract WrappedDialog create(@NotNull Player player, @NotNull T source);

    public void show(@NotNull Player player, @NotNull T source, @Nullable Runnable callback) {
        if (callback != null) {
            CALLBACKS.put(player.getUniqueId(), callback);
        }
        Dialogs.showDialog(player, this.create(player, source));
    }

    public static void handleCallback(@NotNull Player player) {
        Runnable callback = CALLBACKS.remove(player.getUniqueId());
        if (callback != null) {
            callback.run();
        }
    }

    @NotNull
    protected static String title(@NotNull String prefix, @NotNull String title) {
        return TagWrappers.YELLOW.and(TagWrappers.BOLD).wrap(prefix.toUpperCase()) + TagWrappers.DARK_GRAY.wrap( " » ") + TagWrappers.WHITE.wrap(title);
    }
}
