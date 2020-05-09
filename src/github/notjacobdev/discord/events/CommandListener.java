package github.notjacobdev.discord.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.filesystem.ChannelSerializer;
import github.notjacobdev.core.types.UserUnloaded;
import github.notjacobdev.discord.main.DscMain;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.ChannelType;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.bukkit.Bukkit;

import javax.annotation.Nonnull;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class CommandListener extends ListenerAdapter {
    public CommandListener() {
        DListenerHandler.getInstance().register(this);
    }

    String prefix = Constants.DISCORD_CONFIG.getConfig().getString("prefix");

    @Override
    public void onMessageReceived(@Nonnull MessageReceivedEvent event) {
        Message msg = event.getMessage();
        if (msg.getContentRaw().equals(prefix + "link")) {
            if (!Constants.LINKED_CHANNELS.getChannelUids().contains(ChannelSerializer.serialize(event.getChannel())) && event.getChannelType() == ChannelType.TEXT) {
                if (DscMain.getBot().getTextChannelById(event.getChannel().getId()).canTalk()) {
                    if (event.getMember().hasPermission(Permission.MESSAGE_MANAGE)) {
                        event.getChannel().sendMessage("[LINK] Linked to channel [" + event.getChannel().getName() + "]. Will now send ingame message to this channel.").queue();
                        try {
                            Constants.LINKED_CHANNELS.add(event.getChannel());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } else {
                        event.getChannel().sendMessage("[LINK] You don't have permission to do that! This command requires the [MANAGE_MESSAGES] permission.").queue();
                    }
                } else {
                    event.getAuthor().openPrivateChannel().queue((ch) -> ch.sendMessage("[GUILD:" + event.getGuild().getName() + "] [LINK] Cannot see/talk in channel [" + event.getChannel().getName() + "]! Please give the bot permission the talk in and see the channel and try again.").queue());
                }
            } else {
                event.getChannel().sendMessage("[LINK] Already linked to this channel!").queue();
            }
        } else if (msg.getContentRaw().equals(prefix + "listlinked")) {
            if (DscMain.getBot().getTextChannelById(event.getChannel().getId()).canTalk()) {
                if (event.getMember().hasPermission(Permission.MESSAGE_MANAGE)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Linked channels: ");
                    for (String s : Constants.LINKED_CHANNELS.getChannelUids()) {
                        sb.append("\n").append(DscMain.getBot().getTextChannelById(s.split(":")[1].split("&")[0]).getName()).append(" [").append(s).append("]");
                    }
                    sb.append("\nOn current guild: ").append(event.getGuild().getName());
                    event.getChannel().sendMessage(sb.toString()).queue();
                } else {
                    event.getChannel().sendMessage("[LISTLINKED] You dont have permission to do that! This command requires the [MANAGE_MESSAGES] permission.").queue();
                }
            } else {
                event.getAuthor().openPrivateChannel().queue((ch) -> ch.sendMessage("[GUILD:" + event.getGuild().getName() + "] [LISTLINKED] Cannot see/talk in channel [" + event.getChannel().getName() + "]! Please give the bot permission the talk in and see the channel and try again.").queue());
            }
        } else if (msg.getContentRaw().split(" ")[0].equals(prefix + "linkuser")) {
            if (msg.getContentRaw().split(" ").length > 1) {
                if (Constants.USER_CACHE.contains(msg.getContentRaw().split(" ")[1])) {
                    if (!UserUnloaded.get(msg.getContentRaw().split(" ")[1]).hasDiscordVerif()) {
                        UserUnloaded.get(msg.getContentRaw().split(" ")[1]).setDiscordVerif(event.getMember());
                        event.getChannel().sendMessage("[LINKUSER] Requested verification for IGN " + msg.getContentRaw().split(" ")[1] + "").queue();
                    } else {
                        event.getChannel().sendMessage("[LINKUSER] Player " + msg.getContentRaw().split(" ")[1] + " already has an open discord verification request").queue();
                    }
                } else {
                    event.getChannel().sendMessage("[LINKUSER] Player " + msg.getContentRaw().split(" ")[1] + " is not in the user cache.").queue();
                }
            } else {
                event.getChannel().sendMessage("[LINKUSER] Argument format: !linkuser (minecraft IGN)").queue();
            }
        } else if (msg.getContentRaw().equals(prefix + "unlink")) {
            if (Constants.LINKED_CHANNELS.getChannelUids().contains(ChannelSerializer.serialize(event.getChannel()))) {
                if (event.getMember().hasPermission(Permission.MESSAGE_MANAGE)) {
                    try {
                        Constants.LINKED_CHANNELS.remove(event.getChannel());
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    event.getChannel().sendMessage("[UNLINK] Unlinked channel [" + ChannelSerializer.serialize(event.getChannel()) + "]").queue();
                } else {
                    event.getChannel().sendMessage("[UNLINK] You dont have permission to do that! This command requires the [MANAGE_MESSAGES] permission.").queue();
                }
            } else {
                event.getChannel().sendMessage("[UNLINK] This channel is not linked!").queue();
            }
        } else if (msg.getContentRaw().split(" ")[0].equals(prefix + "mcinfo") && msg.getContentRaw().split(" ")[0].length() > 1) {
            if (UserUnloaded.get(msg.getContentRaw().split(" ")[1]) != null) {
                UserUnloaded u = UserUnloaded.get(msg.getContentRaw().split(" ")[1]);
                StringBuilder sb = new StringBuilder();
                sb.append("[MCINFO] information for Minecraft user [").append(msg.getContentRaw().split(" ")[1]).append("]: DISCORD: ").append(u.discordIsLinked() ? u.getLinkedDiscord().getAsTag() : " not linked!");
                event.getChannel().sendMessage(sb.toString()).queue();
            } else {
                event.getChannel().sendMessage("[MCINFO] Cannot find a user in the cache for that IGN!").queue();
            }
        } else if (msg.getContentRaw().split(" ")[0].equals(prefix + "setprefix") && msg.getContentRaw().split(" ").length > 1) {
            if (event.getMember().hasPermission(Permission.MESSAGE_MANAGE)) {
                Constants.DISCORD_CONFIG.getConfig().set("prefix", msg.getContentRaw().split(" ")[1]);
                Constants.DISCORD_CONFIG.save();
                Constants.DISCORD_CONFIG.reload();
                event.getChannel().sendMessage("[SETPREFIX] Set bot prefix to " + msg.getContentRaw().split(" ")[1]).queue();
            } else {
                event.getChannel().sendMessage("[SETPREFIX] You dont have permission to do that! This command requires the [MANAGE_MESSAGES] permission.").queue();
            }
        } else if (msg.getContentRaw().split(" ")[0].equals(prefix + "reloadconfig")) {
            if (event.getMember().hasPermission(Permission.MESSAGE_MANAGE)) {
                Constants.DISCORD_CONFIG.reload();
                prefix = Constants.DISCORD_CONFIG.getConfig().getString("prefix");
                event.getChannel().sendMessage("[RELOAD] Reloaded config!").queue();
            } else {
                event.getChannel().sendMessage("[SETPREFIX] You dont have permission to do that! This command requires the [MANAGE_MESSAGES] permission.").queue();
            }
        } else if (msg.getContentRaw().equals(prefix + "setprimary")) {
            if (DscMain.getBot().getTextChannelById(event.getChannel().getId()).canTalk()) {
                if (event.getMember().hasPermission(Permission.MESSAGE_MANAGE)) {
                    Constants.DISCORD_CONFIG.getConfig().set("default_msg_channel", ChannelSerializer.serialize(event.getChannel()));
                    Constants.DISCORD_CONFIG.save();
                    Constants.DISCORD_CONFIG.reload();
                    event.getChannel().sendMessage("[SETPRIMARY] Set primary message channel to [" + ChannelSerializer.serialize(event.getChannel()) + "]. Messages sent in minecraft will be sent to this channel.").queue();
                } else {
                    event.getChannel().sendMessage("[SETPRIMARY] You dont have permission to do that! This command requires the [MANAGE_MESSAGES] permission.").queue();
                }
            } else {
                event.getAuthor().openPrivateChannel().queue((ch) -> ch.sendMessage("[SETPRIMARY] cannot see/talk in channel [\"" + event.getChannel().getName() + "\"]! Please give the bot permission to talk in and see the channel and try again.\"").queue());
            }
        } else if (msg.getContentRaw().split(" ")[0].equals(prefix + "notifyjoin") && msg.getContentRaw().split(" ").length > 1) {
            if (msg.getContentRaw().split(" ")[1].equalsIgnoreCase("true") || msg.getContentRaw().split(" ")[1].equalsIgnoreCase("false")) {
                if (event.getMember().hasPermission(Permission.MESSAGE_MANAGE)) {
                    if (!Constants.DISCORD_CONFIG.getConfig().getString("notify_on_join.channel").equals(event.getChannel().getId())) {
                        Constants.DISCORD_CONFIG.getConfig().set("notify_on_join.notify", Boolean.valueOf(msg.getContentRaw().split(" ")[1].toLowerCase()));
                        if (Boolean.parseBoolean(msg.getContentRaw().split(" ")[1].toLowerCase())) {
                            Constants.DISCORD_CONFIG.getConfig().set("notify_on_join.channel", event.getChannel().getId());
                        }
                        Constants.DISCORD_CONFIG.save();
                        Constants.DISCORD_CONFIG.reload();
                        event.getChannel().sendMessage(
                                msg.getContentRaw().split(" ")[1].equalsIgnoreCase("false") ? "[NOTIFYJOIN] Will no longer notify this channel when a user joins the server." : "[NOTIFYJOIN] Will now notify this channel when a user joins the server."
                        ).queue();
                    }
                } else {
                    event.getChannel().sendMessage("[NOTIFYJOIN] You dont have permission to do that! This command requires the [MANAGE_MESSAGES] permission.").queue();
                }
            } else {
                event.getChannel().sendMessage("[NOTIFYJOIN] Argument format: notifyjoin (true/false)").queue();
            }
        } else if (msg.getContentRaw().split(" ")[0].equals(prefix + "listplayers")) {
            if (Bukkit.getOnlinePlayers().size() > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("----------- Online Players ----------\n");
                AtomicInteger done = new AtomicInteger(0);
                Bukkit.getOnlinePlayers().forEach(p -> {
                    if (done.get() <= 10 && Bukkit.getOnlinePlayers().size() >= done.get()) {
                        sb.append(p.getName()).append("\n");
                    }
                    done.getAndIncrement();
                });
                event.getChannel().sendMessage(sb).queue();
            } else {
                event.getChannel().sendMessage("No one is online currently!").queue();
            }
        }
    }
    
}
