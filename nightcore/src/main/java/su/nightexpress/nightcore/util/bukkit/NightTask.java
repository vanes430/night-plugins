package su.nightexpress.nightcore.util.bukkit;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.nightexpress.nightcore.NightCorePlugin;
import su.nightexpress.nightcore.util.TimeUtil;

import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

public class NightTask {

    private final NightCorePlugin plugin;
    private final ScheduledTask   task;

    public NightTask(@NotNull NightCorePlugin plugin, @Nullable ScheduledTask task) {
        this.plugin = plugin;
        this.task = task;
    }

    @NotNull
    public static NightTask create(@NotNull NightCorePlugin plugin, @NotNull Runnable runnable, int interval) {
        return create(plugin, runnable, TimeUtil.secondsToTicks(interval));
    }

    @NotNull
    public static NightTask create(@NotNull NightCorePlugin plugin, @NotNull Runnable runnable, long interval) {
        return createTask(plugin, () -> interval <= 0 ? null : Bukkit.getGlobalRegionScheduler().runAtFixedRate(plugin, task -> runnable.run(), 1L, interval));
    }

    @NotNull
    public static NightTask createAsync(@NotNull NightCorePlugin plugin, @NotNull Runnable runnable, int interval) {
        return createAsync(plugin, runnable, TimeUtil.secondsToTicks(interval));
    }

    @NotNull
    public static NightTask createAsync(@NotNull NightCorePlugin plugin, @NotNull Runnable runnable, long interval) {
        return createTask(plugin, () -> interval <= 0 ? null : Bukkit.getAsyncScheduler().runAtFixedRate(plugin, task -> runnable.run(), 50L, interval * 50L, TimeUnit.MILLISECONDS));
    }

    @NotNull
    private static NightTask createTask(@NotNull NightCorePlugin plugin, @NotNull Supplier<@Nullable ScheduledTask> supplier) {
        ScheduledTask task = supplier.get();
        return new NightTask(plugin, task);
    }

    @Nullable
    public ScheduledTask getTask() {
        return this.task;
    }

    public boolean isValid() {
        return this.task != null;
    }

    @Deprecated
    public boolean isRunning() {
        return this.isValid();
    }

    public boolean stop() {
        if (this.task == null) return false;

        this.task.cancel();
        return true;
    }
}
