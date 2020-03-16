package github.notjacobdev.core.types;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.filesystem.UserSerializer;
import github.notjacobdev.core.util.FileUtil;
import github.notjacobdev.discord.main.DscMain;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.User;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.Objects;

public class UserUnloaded {

    public static UserUnloaded get(String name) {
        for (File f : Objects.requireNonNull(new File(Constants.BASE_DIR_PATH + "users/").listFiles())) {
            YamlConfiguration yml = YamlConfiguration.loadConfiguration(f);
            if (Objects.equals(yml.getString("mcname"), name)) {
                return new UserUnloaded(yml);
            }
        }
        return null;
    }
    private final YamlConfiguration config;
    private UserUnloaded(YamlConfiguration config) {
        this.config=config;
    }
    public void setDiscordVerif(Member m) {
        FileUtil.set(config, "discord.verif", UserSerializer.serialize(m));
    }
    public boolean hasDiscordVerif() {
        return config.isSet("discord.verif");
    }
    public boolean discordIsLinked() {
        return config.isSet("discord.userid");
    }
    public User getLinkedDiscord() {
        return DscMain.getBot().getUserById(config.getString("discord.userid").split("&")[0]);
    }
}
