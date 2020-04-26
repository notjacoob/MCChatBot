package github.notjacobdev.discord.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.events.EventType;
import github.notjacobdev.core.filesystem.ChannelSerializer;
import github.notjacobdev.core.types.MessagePacket;
import github.notjacobdev.core.util.NameUtil;
import github.notjacobdev.minecraft.util.ChatUtil;
import net.dv8tion.jda.api.entities.ChannelType;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.jetbrains.annotations.NotNull;
public class MessageListener extends ListenerAdapter {
    public MessageListener() {
        DListenerHandler.getInstance().register(this);
    }
    @Override
    public void onMessageReceived(@NotNull MessageReceivedEvent event) {
        if (event.isFromType(ChannelType.TEXT) && event.isFromGuild()) {
            if (Constants.LINKED_CHANNELS.getChannelUids().contains(ChannelSerializer.serialize(event.getChannel()))) {
                if (!event.getAuthor().isBot()) {
                    Constants.EVENT_BUS.queue(new MessagePacket(ChatUtil.cl("&7[DISCORD] &b" + NameUtil.formatName(event.getMember()) + ": &f" + event.getMessage().getContentRaw()), EventType.DISCORDMESSAGE));
                }
            }
        }
    }
}
