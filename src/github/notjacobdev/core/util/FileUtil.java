package github.notjacobdev.core.util;

import org.bukkit.configuration.file.YamlConfiguration;

public class FileUtil {

    public static void set(YamlConfiguration yml, String path, Object set) {
        if (!yml.isSet(path)) {
            yml.set(path, set);
        }
    }

}
