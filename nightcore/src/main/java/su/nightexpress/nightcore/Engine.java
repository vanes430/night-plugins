package su.nightexpress.nightcore;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.nightexpress.nightcore.bridge.paper.PaperBridge;
import su.nightexpress.nightcore.integration.VaultHook;
import su.nightexpress.nightcore.integration.permission.PermissionProvider;
import su.nightexpress.nightcore.integration.permission.impl.LuckPermissionProvider;
import su.nightexpress.nightcore.integration.permission.impl.VaultPermissionProvider;
import su.nightexpress.nightcore.util.ItemNbt;
import su.nightexpress.nightcore.util.Plugins;
import su.nightexpress.nightcore.util.bridge.Software;

import java.util.HashSet;
import java.util.Set;

public class Engine {

    private static final Set<NightPlugin> CHILDRENS = new HashSet<>();

    private static NightCore          core;
    private static PermissionProvider permissions;

    @NotNull
    public static Set<NightPlugin> getChildrens() {
        return CHILDRENS;
    }

    @NotNull
    public static NightCore core() {
        if (core == null) throw new IllegalStateException("NightCore is not initialized!");

        return core;
    }

    @NotNull
    public static Software software() {
        return Software.INSTANCE.get();
    }

    @Nullable
    public static PermissionProvider getPermissions() {
        return permissions;
    }

    public static boolean hasPermissions() {
        return permissions != null;
    }

    public static void clear() {
        if (Plugins.hasVault()) {
            VaultHook.shutdown();
        }

        CHILDRENS.clear();
        permissions = null;
        core = null;
    }

    private static void init(@NotNull NightCore instance) {
        core = instance;

        Software.INSTANCE.load(new PaperBridge()); // Folia/Paper-only fork: single paper-api bridge
        core.info("Using " + software().getName() + " bridge.");

        ItemNbt.load(core);
        loadPermissionsProvider();

        Plugins.detectPlugins();

        if (Plugins.hasVault()) {
            VaultHook.load();
        }
    }

    private static void loadPermissionsProvider() {
        if (Plugins.isInstalled(Plugins.LUCK_PERMS)) {
            permissions = new LuckPermissionProvider();
        }
        else if (Plugins.isInstalled(Plugins.VAULT)) {
            permissions = new VaultPermissionProvider();
        }
        else return;

        core.info("Found permissions provider: " + permissions.getName());
        core.runTask(task -> permissions.setup()); // Run after the server load to setup Vault services properly.
    }

    public static boolean handleEnable(@NotNull NightPlugin plugin) {
        if (plugin instanceof NightCore nightCore) {
            init(nightCore);
        }
        else {
            CHILDRENS.add(plugin);
            plugin.info("Powered by " + core.getName());
        }

        return true;
    }
}
