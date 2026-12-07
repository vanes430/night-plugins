package su.nightexpress.economybridge.item.handler.impl;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.nightexpress.economybridge.EconomyBridge;
import su.nightexpress.economybridge.api.item.CrateItemBridge;
import su.nightexpress.economybridge.item.ItemPlugins;
import su.nightexpress.economybridge.item.handler.AbstractItemHandler;

public class ExcellentCratesHandler extends AbstractItemHandler {

    private static final String PREFIX_CRATE = "crate_";
    private static final String PREFIX_KEY   = "key_";

    @Nullable
    private CrateItemBridge bridge() {
        return EconomyBridge.getCrateItemBridge();
    }

    @Override
    @NotNull
    public String getName() {
        return ItemPlugins.EXCELLENT_CRATES;
    }

    @Override
    public boolean canHandle(@NotNull ItemStack item) {
        CrateItemBridge bridge = this.bridge();
        return bridge != null && (bridge.isCrate(item) || bridge.isKey(item));
    }

    @Override
    @Nullable
    public ItemStack createItem(@NotNull String itemId) {
        CrateItemBridge bridge = this.bridge();
        if (bridge == null) return null;

        if (itemId.startsWith(PREFIX_CRATE)) {
            return bridge.getCrateItem(itemId.substring(PREFIX_CRATE.length()));
        }

        if (itemId.startsWith(PREFIX_KEY)) {
            return bridge.getKeyItem(itemId.substring(PREFIX_KEY.length()));
        }

        return null;
    }

    @Override
    @Nullable
    public String getItemId(@NotNull ItemStack item) {
        CrateItemBridge bridge = this.bridge();
        if (bridge == null) return null;

        String crateId = bridge.getCrateId(item);
        if (crateId != null) return PREFIX_CRATE + crateId;

        String keyId = bridge.getKeyId(item);
        if (keyId != null) return PREFIX_KEY + keyId;

        return null;
    }

    @Override
    public boolean isValidId(@NotNull String itemId) {
        CrateItemBridge bridge = this.bridge();
        if (bridge == null) return false;

        if (itemId.startsWith(PREFIX_CRATE)) {
            return bridge.hasCrate(itemId.substring(PREFIX_CRATE.length()));
        }

        if (itemId.startsWith(PREFIX_KEY)) {
            return bridge.hasKey(itemId.substring(PREFIX_KEY.length()));
        }

        return false;
    }
}
