package github.notjacobdev.minecraft.commands;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.types.User;
import github.notjacobdev.minecraft.util.ChatUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CmdDiscorddenyverif extends MinecraftCommand {
    public CmdDiscorddenyverif() {
        super("discorddenyverif", "dsdv");
    }


    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
        User u = Constants.USER_HANDLER.getUserByPlayer((Player) sender);
        if (u.getPlayer().hasPermission("mcchat.denyverif")) {
            if (args.length == 0) {
                if (u.hasDiscordVerif()) {
                    u.denyDiscordVerif();
                    u.getPlayer().sendMessage(ChatUtil.cl("&Denied discord verification."));
                } else {
                    u.getPlayer().sendMessage(ChatUtil.cl("&cNo discord verification requests"));
                }
            } else {
                u.getPlayer().sendMessage(ChatUtil.usage("/discorddenyverif"));
            }
        } else {
            u.getPlayer().sendMessage(ChatUtil.noperm());
        }
        return true;
    }
}
