package github.notjacobdev.minecraft.commands;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.types.User;
import github.notjacobdev.minecraft.util.ChatUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CmdDiscordacceptverif extends MinecraftCommand {
    public CmdDiscordacceptverif() {
        super("discordacceptverif", "dsav");
    }


    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
        User u = Constants.USER_HANDLER.getUserByPlayer((Player) sender);
        if (u.getPlayer().hasPermission("mcchat.acceptverif")) {
            if (args.length == 0) {
                if (u.hasDiscordVerif()) {
                    u.acceptDiscordVerif();
                    u.getPlayer().sendMessage(ChatUtil.cl("&6Accepted discord verification!"));
                } else {
                    u.getPlayer().sendMessage(ChatUtil.cl("&cNo discord verification requests!"));
                }
            } else {
                u.getPlayer().sendMessage(ChatUtil.usage("/discordacceptverif"));
            }
        } else {
            u.getPlayer().sendMessage(ChatUtil.noperm());
        }
        return true;
    }
}
