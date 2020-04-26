package github.notjacobdev.core.types;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.filesystem.UserSerializer;
import github.notjacobdev.core.util.FileUtil;
import github.notjacobdev.discord.main.DscMain;
import net.dv8tion.jda.api.entities.Member;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class User extends UserUnloaded {

    public static void revalidateAll() {
        if (Bukkit.getOnlinePlayers().size() > 0) {
            for (Player p : Bukkit.getOnlinePlayers()) {
                new User(p);
            }
        }
    }

    private final Player wrapped;
    private final YamlConfiguration yml;
    private String dscId;
    private final File file;
    public User(Player pl) {
        super(new File(Constants.BASE_DIR_PATH + "users/" + pl.getUniqueId() + ".yml"));
        wrapped = pl;
        file = new File(Constants.BASE_DIR_PATH + "users/" + pl.getUniqueId() + ".yml");
        yml = YamlConfiguration.loadConfiguration(file);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (yml.isSet("discord.userid")) {
            dscId = yml.getString("discord.userid");
        }
        Constants.USER_HANDLER.addUser(this);
        if (!Constants.USER_CACHE.contains(pl.getName())) {
            Constants.USER_CACHE.add(pl.getName());
        }
        save();
    }
    public void save() {
        FileUtil.set(yml, "mcname", wrapped.getName());
        try {
            yml.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void addDiscordVerification(Member m) {
        FileUtil.set(yml, "discord.verif", UserSerializer.serialize(m));
    }
    public void acceptDiscordVerif() {
        if (yml.isSet("discord.verif")) {
            FileUtil.set(yml,"discord.userid", yml.getString("discord.verif"));
            yml.set("discord.verif", null);
            DscMain.getBot().getUserById(yml.getString("discord.userid").split("&")[0]).openPrivateChannel().queue((ch)-> ch.sendMessage("[LINKUSER] Minecraft user " + wrapped.getName() + " accepted your discord verification request").queue());
            try {
                yml.save(file);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public void denyDiscordVerif() {
        DscMain.getBot().getUserById(yml.getString("discord.verif").split("&")[0]).openPrivateChannel().queue((ch) -> ch.sendMessage("[LINKUSER] Minecraft user " + wrapped.getName() + " denied your discord verification request").queue());
        yml.set("discord.verif", null);
        try {
            yml.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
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
