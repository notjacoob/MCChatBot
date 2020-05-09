package github.notjacobdev.core.types;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.filesystem.UserSerializer;
import github.notjacobdev.core.util.FileUtil;
import github.notjacobdev.discord.main.DscMain;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.User;
import org.bukkit.configuration.file.YamlConfiguration;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class UserUnloaded {
    private final File file;
    public static UserUnloaded get(String name) {
        for (File f : Objects.requireNonNull(new File(Constants.BASE_DIR_PATH + "users/").listFiles())) {
            YamlConfiguration yml = YamlConfiguration.loadConfiguration(f);
            if (Objects.equals(yml.getString("mcname"), name)) {
                return new UserUnloaded(yml, f);
            }
        }
        return null;
    }
    public static UserUnloaded getByDiscordId(String id) {
        for (File f : Objects.requireNonNull(new File(Constants.BASE_DIR_PATH + "users/").listFiles())) {
            YamlConfiguration yml = YamlConfiguration.loadConfiguration(f);
            if (yml.isSet("discord.userid")) {
                if (yml.getString("discord.userid").split("&")[0].equals(id)) {
                    return new UserUnloaded(yml, f);
                }
            }
        }
        return null;
    }
    private final YamlConfiguration config;
    protected UserUnloaded(File file) {
        this.file = file;
        this.config = YamlConfiguration.loadConfiguration(file);
    }
    private UserUnloaded(YamlConfiguration config, File file) {
        this.config=config;
        this.file = file;
    }
    public YamlConfiguration getConfig() {
        return config;
    }
    public File getFile() {
        return file;
    }
    public void setDiscordVerif(Member m) {
        FileUtil.set(config, "discord.verif", UserSerializer.serialize(m));
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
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
