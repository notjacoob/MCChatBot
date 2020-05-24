package github.notjacobdev.discord.util;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.concurrent.Async;
import github.notjacobdev.discord.main.DscMain;
import net.dv8tion.jda.api.entities.TextChannel;

import java.util.ArrayList;
import java.util.List;

public final class Assurance {

    private Assurance() {
        throw new UnsupportedOperationException();
    }

    public static void assureChannels() {
        Async async = new Async(()->{
            List<String> allChIds = new ArrayList<>();
            for (TextChannel ch : DscMain.getBot().getGuilds().get(0).getTextChannels()) {
                allChIds.add(ch.getId());
            }
            for (String id : Constants.LINKED_CHANNELS.getChannelUids()) {
                String idf = id.split("&")[0].split(":")[1];
                if (!allChIds.contains(idf)) {
                    Constants.LINKED_CHANNELS.remove(idf);
                }
            }
        });
        async.doAsync();

    }
    public static boolean assureKey() {
        return Constants.DISCORD_CONFIG.getConfig().isSet("bot_token");
    }

}
