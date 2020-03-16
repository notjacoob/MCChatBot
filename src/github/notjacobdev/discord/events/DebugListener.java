package github.notjacobdev.discord.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.filesystem.ChannelSerializer;
import github.notjacobdev.core.filesystem.DiscordConfig;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.events.message.guild.GuildMessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import javax.annotation.Nonnull;

public class DebugListener extends ListenerAdapter {

    public DebugListener() {
        DListenerHandler.getInstance().register(this);
    }

    @Override
    public void onMessageReceived(@Nonnull MessageReceivedEvent event) {
        if (Constants.LINKED_CHANNELS.getChannelUids().contains(ChannelSerializer.serialize(event.getChannel())) && Constants.DISCORD_CONFIG.getConfig().getBoolean("use_debug_logging")) {
            System.out.println(event.getAuthor().getName() + "[" + event.getAuthor().getId() + "] messaged linked channel " + event.getChannel().getName() + "[" + event.getChannel().getId() + "]. Message contents: \"" + event.getMessage().getContentRaw() + "\"");
        }
    }
}
