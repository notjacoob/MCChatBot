package github.notjacobdev.core.util;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.types.User;
import github.notjacobdev.core.types.UserUnloaded;
import net.dv8tion.jda.api.entities.Member;
import org.bukkit.entity.Player;

public class NameUtil {

    public static String formatName(Player p) {
        User u = Constants.USER_HANDLER.getUserByPlayer(p);
        System.out.println(u.toString());
        if (u.getDiscordId() != null) {
            return p.getName() + "[" + u.getDiscordId().split("&")[1] + "]";
        } else {
            return p.getName();
        }
    }

    public static String formatName(Member m) {
        if (UserUnloaded.getByDiscordId(m.getId()) != null) {
            UserUnloaded u = UserUnloaded.getByDiscordId(m.getId());
            return m.getUser().getAsTag() + "[" + u.getConfig().getString("mcname") + "]";
        }
        return m.getUser().getAsTag();
    }

}
