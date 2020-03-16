package github.notjacobdev.core.filesystem;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.util.FileUtil;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class DiscordConfig {
    File file = new File(Constants.BASE_DIR_PATH + "discord/discord_config.yml");
    YamlConfiguration yml = YamlConfiguration.loadConfiguration(file);
    public YamlConfiguration getConfig() {
        return yml;
    }
    public void reload() {
        yml = YamlConfiguration.loadConfiguration(file);
    }
    public void setup() {
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        yml = YamlConfiguration.loadConfiguration(file);
        yml.set("default_msg_channel", "__none");


        FileUtil.set(yml, "use_debug_logging", false);
        try {
            yml.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
