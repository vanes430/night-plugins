package su.nightexpress.excellentcrates.hooks.impl;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.nightexpress.economybridge.api.item.CrateItemBridge;
import su.nightexpress.excellentcrates.CratesPlugin;
import su.nightexpress.excellentcrates.crate.impl.Crate;
import su.nightexpress.excellentcrates.key.CrateKey;

/**
 * Lets EconomyBridge resolve ExcellentCrates crate/key items without
 * EconomyBridge depending on ExcellentCrates classes.
 * Registered in {@link CratesPlugin#enable()} when EconomyBridge is present.
 */
public class EconomyBridgeHook implements CrateItemBridge {

    private final CratesPlugin plugin;

    public EconomyBridgeHook(@NotNull CratesPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean isCrate(@NotNull ItemStack item) {
        return this.plugin.getCrateManager().isCrate(item);
    }

    @Override
    public boolean isKey(@NotNull ItemStack item) {
        return this.plugin.getKeyManager().isKey(item);
    }

    @Override
    public boolean hasCrate(@NotNull String id) {
        return this.plugin.getCrateManager().getCrateById(id) != null;
    }

    @Override
    public boolean hasKey(@NotNull String id) {
        return this.plugin.getKeyManager().getKeyById(id) != null;
    }

    @Override
    @Nullable
    public ItemStack getCrateItem(@NotNull String id) {
        Crate crate = this.plugin.getCrateManager().getCrateById(id);
        return crate == null ? null : crate.getItem();
    }

    @Override
    @Nullable
    public ItemStack getKeyItem(@NotNull String id) {
        CrateKey key = this.plugin.getKeyManager().getKeyById(id);
        return key == null ? null : key.getItem();
    }

    @Override
    @Nullable
    public String getCrateId(@NotNull ItemStack item) {
        Crate crate = this.plugin.getCrateManager().getCrateByItem(item);
        return crate == null ? null : crate.getId();
    }

    @Override
    @Nullable
    public String getKeyId(@NotNull ItemStack item) {
        CrateKey key = this.plugin.getKeyManager().getKeyByItem(item);
        return key == null ? null : key.getId();
    }
}
