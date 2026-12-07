package su.nightexpress.economybridge.api.item;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Bridge implemented by a crate plugin (e.g. ExcellentCrates) so EconomyBridge
 * can resolve crate items and crate keys without depending on that plugin's classes.
 * <p>
 * The owning plugin registers its implementation via
 * {@link su.nightexpress.economybridge.EconomyBridge#registerCrateItemBridge(CrateItemBridge)}
 * and unregisters it on shutdown.
 */
public interface CrateItemBridge {

    boolean isCrate(@NotNull ItemStack item);

    boolean isKey(@NotNull ItemStack item);

    boolean hasCrate(@NotNull String id);

    boolean hasKey(@NotNull String id);

    @Nullable ItemStack getCrateItem(@NotNull String id);

    @Nullable ItemStack getKeyItem(@NotNull String id);

    @Nullable String getCrateId(@NotNull ItemStack item);

    @Nullable String getKeyId(@NotNull ItemStack item);
}
