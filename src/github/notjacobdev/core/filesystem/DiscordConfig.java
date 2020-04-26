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
        FileUtil.set(yml,"default_msg_channel", "__none");
        FileUtil.set(yml, "use_debug_logging", false);
        FileUtil.set(yml, "prefix", "!");
        FileUtil.set(yml, "notify_on_join.notify", false);
        FileUtil.set(yml, "notify_on_join.channel", "__default");
        FileUtil.set(yml, "bot_token", "__unset");
        save();
    }
    public void save() {
        try {
            yml.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
