package github.notjacobdev.discord.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.annotations.NewInstanceOnStart;
import github.notjacobdev.core.filesystem.ChannelSerializer;
import github.notjacobdev.core.filesystem.LinkedChannels;
import github.notjacobdev.discord.main.DscMain;
import net.dv8tion.jda.api.entities.ChannelType;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.jetbrains.annotations.NotNull;
@NewInstanceOnStart
public class MessageListener extends ListenerAdapter {
    public MessageListener() {
        DListenerHandler.getInstance().register(this);
    }
    @Override
    public void onMessageReceived(@NotNull MessageReceivedEvent event) {
        if (event.isFromType(ChannelType.TEXT) && event.isFromGuild()) {
            if (LinkedChannels.getInstance().getChannelUids().contains(ChannelSerializer.serialize(event.getChannel()))) {
                if (!event.getAuthor().isBot()) {
                    Constants.EVENT_BUS.queueToMineccraft("&7[DISCORD] &b" + event.getAuthor().getName() + ": &f" + event.getMessage());
                    System.out.println("Recieved message from channel " + event.getChannel().getName() + "[" + event.getChannel().getId() + "] by user " + event.getAuthor().getName() + "[" + event.getAuthor().getId() + "] and queued to to the event bus!");
                }
            }
        }
    }
}
