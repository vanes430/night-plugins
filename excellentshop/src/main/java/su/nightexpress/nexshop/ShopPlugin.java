package su.nightexpress.nexshop;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.nightexpress.nexshop.api.module.Module;
import su.nightexpress.nexshop.config.Config;
import su.nightexpress.nexshop.config.Keys;
import su.nightexpress.nexshop.config.Lang;
import su.nightexpress.nexshop.config.Perms;
import su.nightexpress.nexshop.data.DataHandler;
import su.nightexpress.nexshop.data.DataManager;
import su.nightexpress.nexshop.hook.PlaceholderHook;
import su.nightexpress.nexshop.module.ModuleId;
import su.nightexpress.nexshop.module.ModuleLoaders;
import su.nightexpress.nexshop.shop.ShopManager;
import su.nightexpress.nexshop.shop.virtual.VirtualShopModule;
import su.nightexpress.nexshop.shop.virtual.lang.VirtualLang;
import su.nightexpress.nexshop.shop.virtual.lang.VirtualIconsLang;
import su.nightexpress.nexshop.user.UserManager;
import su.nightexpress.nightcore.NightPlugin;
import su.nightexpress.nightcore.command.experimental.ImprovedCommands;
import su.nightexpress.nightcore.command.experimental.impl.ReloadCommand;
import su.nightexpress.nightcore.command.experimental.node.ChainedNode;
import su.nightexpress.nightcore.config.PluginDetails;
import su.nightexpress.nightcore.util.Plugins;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class ShopPlugin extends NightPlugin implements ImprovedCommands {

    private DataHandler dataHandler;
    private DataManager dataManager;
    private UserManager userManager;
    private ShopManager shopManager;

    private Map<Class<? extends Module>, Module> modules;

    @Override
    @NotNull
    protected PluginDetails getDefaultDetails() {
        return PluginDetails.create("PremiumShop", new String[]{"eshop", "excellentshop"})
            .setConfigClass(Config.class)
            //.setLangClass(Lang.class)
            .setPermissionsClass(Perms.class);
    }

    @Override
    protected void addRegistries() {
        // After the config
        this.registerLang(Lang.class);
        this.registerLang(VirtualLang.class);
        this.registerLang(VirtualIconsLang.class);
    }

    @Override
    public void enable() {
        if (!Plugins.hasEconomyBridge()) {
            this.error(Plugins.ECONOMY_BRIDGE + " is not installed!");
            this.error("Please install " + Plugins.ECONOMY_BRIDGE + " to run ExcellentShop.");
            this.error("https://github.com/nulli0n/economy-bridge/releases");
            this.getPluginManager().disablePlugin(this);
            return;
        }

        this.modules = new HashMap<>();
        this.loadAPI();
        this.loadCommands();

        this.dataHandler = new DataHandler(this);
        this.dataHandler.setup();

        this.dataManager = new DataManager(this);

        this.userManager = new UserManager(this, this.dataHandler);
        this.userManager.setup();

        this.shopManager = new ShopManager(this);
        this.shopManager.setup();

        this.loadModules();
        this.dataManager.setup();

        if (Plugins.hasPlaceholderAPI()) {
            PlaceholderHook.setup(this);
        }
    }

    @Override
    public void disable() {
        if (Plugins.hasPlaceholderAPI()) {
            PlaceholderHook.shutdown();
        }

        if (this.shopManager != null) {
            this.shopManager.shutdown();
        }

        this.modules.values().forEach(Module::shutdown);
        this.modules.clear();

        if (this.userManager != null) this.userManager.shutdown();
        if (this.dataManager != null) this.dataManager.shutdown();
        if (this.dataHandler != null) this.dataHandler.shutdown();

        Keys.clear();
        ShopAPI.clear();
    }

    private void loadAPI() {
        ShopAPI.load(this);
        Keys.load(this);
        ModuleLoaders.load();
    }

    private void loadModules() {
        this.modules = new HashMap<>();
        Config.MODULE_CONFIG.get().forEach((id, moduleConfig) -> {
            Module module = ModuleLoaders.loadModule(this, id, moduleConfig);
            if (module == null) return;

            if (!module.validateConfig()) {
                this.error("Module '" + id + "' can not be loaded due to fatal error(s).");
                return;
            }

            module.setup();
            this.modules.put(module.getClass(), module);
        });
    }

    private void loadCommands() {
        ChainedNode rootNode = this.getRootNode();

        rootNode.addChildren(ReloadCommand.builder(this, Perms.COMMAND_RELOAD));
    }

    @NotNull
    public DataHandler getDataHandler() {
        return this.dataHandler;
    }

    @NotNull
    public DataManager getDataManager() {
        return this.dataManager;
    }

    @NotNull
    public UserManager getUserManager() {
        return userManager;
    }

    @NotNull
    public ShopManager getShopManager() {
        return shopManager;
    }

    @Nullable
    public VirtualShopModule getVirtualShop() {
        return this.getModule(VirtualShopModule.class).orElse(null);
    }

    @NotNull
    public <T extends Module> Optional<T> getModule(@NotNull Class<T> clazz) {
        return Optional.ofNullable(this.modules.get(clazz)).map(clazz::cast);
    }
}
