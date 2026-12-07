package su.nightexpress.nightcore.ui.dialog;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public final class DialogKey<T> {

    private final String id;

    public DialogKey(@NotNull String id) {
        this.id = id.toLowerCase();
    }

    @NotNull
    public String id() {
        return this.id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DialogKey<?> that = (DialogKey<?>) o;
        return Objects.equals(this.id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }
}
