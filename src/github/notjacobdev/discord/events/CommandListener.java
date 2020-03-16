package github.notjacobdev.discord.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.annotations.NewInstanceOnStart;
import github.notjacobdev.core.filesystem.ChannelSerializer;
import github.notjacobdev.core.filesystem.LinkedChannels;
import github.notjacobdev.core.types.UserUnloaded;
import github.notjacobdev.discord.main.DscMain;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.ChannelType;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import javax.annotation.Nonnull;
import java.io.IOException;

@NewInstanceOnStart
public class CommandListener extends ListenerAdapter {
    public CommandListener() {
        DListenerHandler.getInstance().register(this);
    }

    @Override
    public void onMessageReceived(@Nonnull MessageReceivedEvent event) {
        Message msg = event.getMessage();
        if (msg.getContentRaw().equals("!link")) {
            if (!LinkedChannels.getInstance().getChannelUids().contains(ChannelSerializer.serialize(event.getChannel())) && event.getChannelType() == ChannelType.TEXT) {
                if (DscMain.getBot().getTextChannelById(event.getChannel().getId()).canTalk()) {
                    if (event.getMember().hasPermission(Permission.MESSAGE_MANAGE)) {
                        event.getChannel().sendMessage("[LINK] Linked to channel [" + event.getChannel().getName() + "]. Will now send ingame message to this channel.");
                        try {
                            LinkedChannels.getInstance().add(event.getChannel());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } else {
                        event.getChannel().sendMessage("[LINK] You don't have permission to do that! This command requires the [MANAGE_MESSAGES] permission.");
                    }
                } else {
                    event.getAuthor().openPrivateChannel().queue((ch) -> ch.sendMessage("[GUILD:" + event.getGuild().getName() + "] [LINK] Cannot see/talk in channel [" + event.getChannel().getName() + "]! Please give the bot permission the talk in and see the channel and try again."));
                }
            } else {
                event.getChannel().sendMessage("[LINK] Already linked to this channel!");
            }
        } else if (msg.getContentRaw().equals("!listlinked")) {
            if (DscMain.getBot().getTextChannelById(event.getChannel().getId()).canTalk()) {
                 if (event.getMember().hasPermission(Permission.MESSAGE_MANAGE)) {
                     StringBuilder sb = new StringBuilder();
                     sb.append("Linked channels: ");
                     for (String s : LinkedChannels.getInstance().getChannelUids()) {
                         sb.append("\n").append(DscMain.getBot().getTextChannelById(s).getName()).append(" [").append(s).append("]");
                     }
                     sb.append("\nOn current guild: ").append(event.getGuild().getName());
                     event.getChannel().sendMessage(sb.toString());
                 } else {
                    event.getChannel().sendMessage("[LISTLINKED] You dont have permission to do that! This command requires the [MANAGE_MESSAGES] permission.");
                 }
            } else {
                event.getAuthor().openPrivateChannel().queue((ch) -> ch.sendMessage("[GUILD:" + event.getGuild().getName()+"] [LISTLINKED] Cannot see/talk in channel [" + event.getChannel().getName() + "]! Please give the bot permission the talk in and see the channel and try again."));
            }
        } else if (msg.getContentRaw().split(" ")[0].equals("!linkuser")) {
            if (Constants.USER_CACHE.contains(msg.getContentRaw().split(" ")[1])) {
                if (!UserUnloaded.get(msg.getContentRaw().split(" ")[1]).hasDiscordVerif()) {
                    UserUnloaded.get(msg.getContentRaw().split(" ")[1]).setDiscordVerif(event.getMember());
                } else {
                    event.getChannel().sendMessage("[LINKUSER] Player " + msg.getContentRaw().split(" ")[1] + " already has an open discord verification request");
                }
            } else {
                event.getChannel().sendMessage("[LINKUSER] Player " + msg.getContentRaw().split(" ")[1] + " is not in the user cache.");
            }
        }
    }
}
