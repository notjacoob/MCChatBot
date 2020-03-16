package github.notjacobdev.minecraft.main;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.filesystem.LinkedChannels;
import org.bukkit.plugin.java.JavaPlugin;

import javax.security.auth.login.LoginException;
import java.lang.reflect.InvocationTargetException;

public class McMain extends JavaPlugin {
    // where everything starts
    private static McMain main;
    public void onEnable() {
        main = this;
        try {
            Constants.BASE_FILE_HANDLER.setup();
            Constants.N_START_SCANNER.scan();
            Constants.R_START_SCANNER.scan();
            Constants.DISCORD_CONFIG.setup();
            LinkedChannels.getInstance().setup();
            Constants.USER_CACHE.setup();
            Constants.BOT_CONTROLLER.BotStartup();
        } catch (IllegalAccessException | InvocationTargetException | InstantiationException | LoginException e) {
            e.printStackTrace();
        }
    }
    public static McMain getPlugin() {
        return main;
    }

}
