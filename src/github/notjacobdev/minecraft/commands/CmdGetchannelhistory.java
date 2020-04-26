package github.notjacobdev.minecraft.commands;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.util.NameUtil;
import github.notjacobdev.discord.main.DscMain;
import github.notjacobdev.minecraft.util.ChatUtil;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.MessageChannel;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class CmdGetchannelhistory extends MinecraftCommand {
    public CmdGetchannelhistory() {
        super("channelhistory", "chh");
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player)) {
            Constants.LOGGER.info("This command cannot be run from console!");
            return false;
        }
        Player p = (Player) sender;
        if (p.hasPermission("chatbot.viewhistory")) {
            if (args.length == 2) {
                if (Constants.LINKED_CHANNELS.isValidName(args[1])) {
                    MessageChannel channel = DscMain.getBot().getTextChannelById(Constants.LINKED_CHANNELS.idFromName(args[1]));
                    assert channel!=null;
                    if (channel.getHistory() != null) {
                        List<Message> history = channel.getHistory().retrievePast(5).complete();
                        StringBuilder sb = new StringBuilder();
                        sb.append(ChatUtil.cl("&6------------------------"));
                        for (Message m : history) {
                            sb.append("&b").append(NameUtil.formatName(m.getMember())).append(":&f").append(m.getContentRaw());
                        }
                        sb.append(ChatUtil.cl("&6------------------------"));
                        p.sendMessage(sb.toString());
                    } else {
                        p.sendMessage(ChatUtil.cl("&cThat channel has no message history!"));
                    }
                } else {
                    p.sendMessage(ChatUtil.cl("&cNot a valid channel!"));
                }
            } else {
                p.sendMessage(ChatUtil.usage("/viewhistory (channel name}"));
            }
        } else {
            p.sendMessage(ChatUtil.noperm());
        }
        return true;
    }
}
