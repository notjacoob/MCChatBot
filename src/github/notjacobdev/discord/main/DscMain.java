package github.notjacobdev.discord.main;


import github.notjacobdev.core.Constants;
import github.notjacobdev.core.Secret;
import github.notjacobdev.core.filesystem.LinkedChannels;
import github.notjacobdev.discord.events.ChannelDeleteListener;
import github.notjacobdev.discord.events.CommandListener;
import github.notjacobdev.discord.events.DebugListener;
import github.notjacobdev.discord.events.MessageListener;
import github.notjacobdev.discord.util.Assurance;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;

import javax.security.auth.login.LoginException;


public class DscMain {
    private static JDA bot;
    public void SetupBot() throws LoginException, InterruptedException {
        Constants.BASE_FILE_HANDLER.setup();
        Constants.LINKED_CHANNELS.setup();
        Constants.DISCORD_CONFIG.setup();
        Constants.USER_CACHE.setup();
        JDA bot = new JDABuilder(Secret.BOT_TOKEN).setActivity(Activity.watching("Minecraft hunger games lets play #456")).build();
        bot.awaitReady();
        DscMain.bot = bot;
        new CommandListener();
        new MessageListener();
        new DebugListener();
        new ChannelDeleteListener();
        Assurance.assureChannels();
        System.out.println("Bot started! Token: " + bot.getToken());
    }
    public static JDA getBot() {
        return bot;
    }

}
