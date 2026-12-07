package su.nightexpress.nexshop.user;

import org.jetbrains.annotations.NotNull;

public class UserSettings {

    @NotNull
    public static UserSettings createDefault() {
        return new UserSettings();
    }

    public UserSettings() {

    }
}
