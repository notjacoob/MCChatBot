package github.notjacobdev.discord.main;


import github.notjacobdev.core.Constants;
import github.notjacobdev.core.Secret;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;

import javax.security.auth.login.LoginException;

public class DscMain {
    private static JDA bot;
    public void BotStartup() throws LoginException {
        JDA bot = new JDABuilder(Secret.BOT_TOKEN).setActivity(Activity.watching("Minecraft hunger games lets play #456")).build();
        DscMain.bot = bot;
    }
    public static JDA getBot() {
        return bot;
    }

}
