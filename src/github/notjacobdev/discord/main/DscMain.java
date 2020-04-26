package github.notjacobdev.discord.main;


import github.notjacobdev.core.Constants;
import github.notjacobdev.core.concurrent.AsyncChain;
import github.notjacobdev.core.events.EventType;
import github.notjacobdev.core.types.MessagePacket;
import github.notjacobdev.discord.events.ChannelDeleteListener;
import github.notjacobdev.discord.events.CommandListener;
import github.notjacobdev.discord.events.DebugListener;
import github.notjacobdev.discord.events.MessageListener;
import github.notjacobdev.discord.util.Assurance;
import github.notjacobdev.minecraft.main.McMain;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import org.bukkit.Bukkit;

import javax.security.auth.login.LoginException;


public class DscMain {
    private static JDA bot;
    public void SetupBot() throws InterruptedException {
        try {
            new AsyncChain()
                .then(Constants.BASE_FILE_HANDLER::setup)
                .then(Constants.LINKED_CHANNELS::setup)
                .then(Constants.DISCORD_CONFIG::setup)
                .then(Constants.USER_CACHE::setup);
            if (Assurance.assureKey()) {
                JDA bot = new JDABuilder(Constants.DISCORD_CONFIG.getConfig().getString("bot_token")).setActivity(Activity.playing("Minecraft on " + (!Bukkit.getServer().getIp().equals("") ? Bukkit.getServer().getIp() : "Unknown Server!"))).build();
                bot.awaitReady();
                DscMain.bot = bot;
                new CommandListener();
                new MessageListener();
                new DebugListener();
                new ChannelDeleteListener();
                Assurance.assureChannels();
                Constants.LOGGER.info("Discord bot setup and started!");
                Constants.EVENT_BUS.queue(new MessagePacket("Server started!", EventType.SERVERSTART));
            } else {
                Constants.LOGGER.error("Bot key not set! If this is your first startup, go to discord_config.yml and set it there!");
                Bukkit.getPluginManager().disablePlugin(McMain.getPlugin());
            }
        } catch (LoginException e) {
            Constants.LOGGER.error("Invalid bot key!");
            Bukkit.getPluginManager().disablePlugin(McMain.getPlugin());
        }
    }
    public static JDA getBot() {
        return bot;
    }

}
