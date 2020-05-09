package github.notjacobdev.minecraft.main;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.events.EventType;
import github.notjacobdev.core.types.MessagePacket;
import github.notjacobdev.core.types.User;
import github.notjacobdev.discord.main.DscMain;
import github.notjacobdev.minecraft.events.AchievmentListener;
import github.notjacobdev.minecraft.events.DeathListener;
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
        new DeathListener();
        try {
            Constants.BOT_CONTROLLER.SetupBot();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Constants.WATCHDOG.start();
        Constants.EVENT_BUS.executeQueue();
        Constants.COMMAND_HANDLER.registerAll();
        User.revalidateAll();
    }
    public static McMain getPlugin() {
        return main;
    }
    public void onDisable() {
        Constants.EVENT_BUS.queue(new MessagePacket("Server stopped!", EventType.SERVERSTOP));
        Constants.EVENT_BUS.finishAndStop(true);
        for (Object o : DscMain.getBot().getEventManager().getRegisteredListeners()) {
            DscMain.getBot().getEventManager().unregister(o);
        }
        HandlerList.unregisterAll();
    }

}
