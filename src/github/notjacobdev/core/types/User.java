package github.notjacobdev.core.types;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.filesystem.UserSerializer;
import github.notjacobdev.core.util.FileUtil;
import github.notjacobdev.discord.main.DscMain;
import net.dv8tion.jda.api.entities.Member;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.util.Objects;

public class User {

    private final Player wrapped;
    private final YamlConfiguration yml;
    private String dscId;
    public User(Player pl) {
        wrapped = pl;
        File file = new File(Constants.BASE_DIR_PATH + "users/" + pl.getUniqueId());
        yml = YamlConfiguration.loadConfiguration(file);
        if (yml.isSet("discord.userid")) {
            dscId = yml.getString("discord.userid");
        }
        Constants.USER_HANDLER.addUser(this);
    }
    public void save() {
        FileUtil.set(yml, "mcname", wrapped.getName());
    }
    public void addDiscordVerification(Member m) {
        FileUtil.set(yml, "discord.verif", UserSerializer.serialize(m));
    }
    public void acceptDiscordVerif() {
        if (yml.isSet("discord.verif")) {
            FileUtil.set(yml,"discord.userid", yml.getString("discord.verif"));
            yml.set("discord.verif", null);
        }
    }
    public void denyDiscordVerif() {
        DscMain.getBot().getUserById(yml.getString("discord.userid")).openPrivateChannel().queue((ch) -> ch.sendMessage("[LINKUSER] Minecraft user " + wrapped.getName() + " denied your discord verification request"));
    }

    public String getDiscordId() {
        return dscId;
    }
    public Player getPlayer() {
        return wrapped;
    }
    public boolean hasDiscordVerif() {
        return yml.isSet("discord.verif");
    }
    public DiscordVerification getDiscordVerif() {
        if (yml.isSet("discord.verif")) {
            return new DiscordVerification(Objects.requireNonNull(yml.getString("discord.verif")));
        } else {
            return null;
        }
    }

}
