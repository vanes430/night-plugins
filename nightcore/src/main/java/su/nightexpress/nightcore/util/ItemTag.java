package su.nightexpress.nightcore.util;

import org.jetbrains.annotations.NotNull;
import su.nightexpress.nightcore.config.ConfigValue;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.config.Writeable;

public class ItemTag implements Writeable {

    private static final String EMPTY = "{}";

    private final String tag;

    public ItemTag(@NotNull String tag) {
        this.tag = tag;
    }

    @NotNull
    public static ItemTag read(@NotNull FileConfig config, @NotNull String path) {
        String value = ConfigValue.create(path + ".Value", EMPTY).read(config);

        return new ItemTag(value);
    }

    @Override
    public void write(@NotNull FileConfig config, @NotNull String path) {
        config.set(path + ".Value", this.tag);
    }

    public boolean isEmpty() {
        return this.tag.isBlank() || this.tag.equalsIgnoreCase(EMPTY);
    }

    @NotNull
    public String getTag() {
        return this.tag;
    }
}
