package su.nightexpress.nightcore;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.NotNull;
import su.nightexpress.nightcore.command.CommandManager;
import su.nightexpress.nightcore.command.api.NightPluginCommand;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.config.PluginDetails;
import su.nightexpress.nightcore.language.LangManager;
import su.nightexpress.nightcore.util.wrapper.UniTask;

import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public interface NightCorePlugin extends Plugin {

    //boolean isEngine();

    void enable();

    void disable();

    void reload();

    @Deprecated
    NightPluginCommand getBaseCommand();

    @Override
    @NotNull FileConfig getConfig();

    @Deprecated
    @NotNull FileConfig getLang();

    @NotNull PluginDetails getDetails();

    void extractResources(@NotNull String jarPath);

    void extractResources(@NotNull String jarParh, @NotNull String toPath);

    @NotNull
    default String getNameLocalized() {
        return this.getDetails().getName();
    }

    @NotNull
    default String getPrefix() {
        return this.getDetails().getPrefix();
    }

    @NotNull
    default String[] getCommandAliases() {
        return this.getDetails().getCommandAliases();
    }

    @NotNull
    @Deprecated
    default String getLanguage() {
        return this.getDetails().getLanguage();
    }

    default void info(@NotNull String msg) {
        this.getLogger().info(msg);
    }

    default void warn(@NotNull String msg) {
        this.getLogger().warning(msg);
    }

    default void error(@NotNull String msg) {
        this.getLogger().severe(msg);
    }

    default void debug(@NotNull String msg) {
        this.info("[DEBUG] " + msg);
    }

    @Deprecated
    @NotNull LangManager getLangManager();

    @Deprecated
    @NotNull CommandManager getCommandManager();

    @NotNull
    default BukkitScheduler getScheduler() {
        return this.getServer().getScheduler();
    }

    @NotNull
    default PluginManager getPluginManager() {
        return this.getServer().getPluginManager();
    }

    void runTask(@NotNull Runnable runnable);

    // Shared Folia scheduling helpers (single implementation for all child plugins)

    default void runFoliaTask(@NotNull Runnable runnable) {
        this.runTask(runnable);
    }

    default void runTaskAtPlayer(@NotNull Player player, @NotNull Runnable runnable) {
        player.getScheduler().run(this, task -> runnable.run(), null);
    }

    default void runFoliaTaskAsync(@NotNull Runnable runnable) {
        Bukkit.getAsyncScheduler().runNow(this, task -> runnable.run());
    }

    default void runFoliaTaskLater(@NotNull Runnable runnable, long delay) {
        Bukkit.getGlobalRegionScheduler().runDelayed(this, task -> runnable.run(), Math.max(1L, delay));
    }

    default void runFoliaTaskTimer(@NotNull Runnable runnable, long delay, long period) {
        Bukkit.getGlobalRegionScheduler().runAtFixedRate(this, task -> runnable.run(), Math.max(1L, delay), Math.max(1L, period));
    }

    default void runTask(@NotNull Consumer<ScheduledTask> consumer) {
        Bukkit.getGlobalRegionScheduler().run(this, consumer);
    }

    default void runTaskAsync(@NotNull Consumer<ScheduledTask> consumer) {
        Bukkit.getAsyncScheduler().runNow(this, consumer);
    }

    default void runTaskLater(@NotNull Consumer<ScheduledTask> consumer, long delay) {
        Bukkit.getGlobalRegionScheduler().runDelayed(this, consumer, Math.max(1L, delay));
    }

    default void runTaskLaterAsync(@NotNull Consumer<ScheduledTask> consumer, long delay) {
        Bukkit.getAsyncScheduler().runDelayed(this, consumer, Math.max(1L, delay) * 50L, TimeUnit.MILLISECONDS);
    }

    default void runTaskTimer(@NotNull Consumer<ScheduledTask> consumer, long delay, long interval) {
        Bukkit.getGlobalRegionScheduler().runAtFixedRate(this, consumer, Math.max(1L, delay), Math.max(1L, interval));
    }

    default void runTaskTimerAsync(@NotNull Consumer<ScheduledTask> consumer, long delay, long interval) {
        Bukkit.getAsyncScheduler().runAtFixedRate(this, consumer, Math.max(1L, delay) * 50L, Math.max(1L, interval) * 50L, TimeUnit.MILLISECONDS);
    }

    @NotNull
    @Deprecated
    default UniTask createTask(@NotNull Runnable runnable) {
        return new UniTask(this, runnable);
    }

    @NotNull
    @Deprecated
    default UniTask createAsyncTask(@NotNull Runnable runnable) {
        return this.createTask(runnable).setAsync();
    }
}
