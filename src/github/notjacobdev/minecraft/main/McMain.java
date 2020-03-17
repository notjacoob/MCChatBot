package github.notjacobdev.minecraft.main;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.types.User;
import github.notjacobdev.discord.main.DscMain;
import github.notjacobdev.minecraft.events.JoinListener;
import github.notjacobdev.minecraft.events.MCChatListener;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

import javax.security.auth.login.LoginException;

public class McMain extends JavaPlugin {
    // where everything starts
    private static McMain main;
    public void onEnable() {
        main = this;
        new JoinListener();
        new MCChatListener();
        try {
            Constants.BOT_CONTROLLER.SetupBot();
        } catch (LoginException | InterruptedException e) {
            e.printStackTrace();
        }
        //Constants.R_START_SCANNER.scan();
        Constants.EVENT_BUS.executeQueue();
        Constants.COMMAND_HANDLER.registerAll();
        User.revalidateAll();
    }
    public static McMain getPlugin() {
        return main;
    }
    public void onDisable() {
        Constants.EVENT_BUS.clearBus();
        Constants.EVENT_BUS.stop();
        for (Object o : DscMain.getBot().getEventManager().getRegisteredListeners()) {
            DscMain.getBot().getEventManager().unregister(o);
        }
        DscMain.getBot().shutdownNow();
        HandlerList.unregisterAll();
    }

}
