package github.notjacobdev.minecraft.events;

import github.notjacobdev.core.annotations.NewInstanceOnStart;
import github.notjacobdev.core.types.User;
import github.notjacobdev.minecraft.util.ChatUtil;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

@NewInstanceOnStart
public class JoinListener extends MListenerHandler implements Listener {

    public JoinListener() {
        register(this);
    }
    @EventHandler
    public void on(PlayerJoinEvent e) {
        User u = new User(e.getPlayer());
        if (u.hasDiscordVerif()) {
            String verifmsg = "&b---------------------\n" + "&6&lDiscord verification: \n" + "&r&bDiscord user " + u.getDiscordVerif().getNameWithTag() + " requested to be linked to this account!\n" + "Run /acceptdiscordverif to accept (/denydiscordverif) to deny";
            e.getPlayer().sendMessage(ChatUtil.cl(verifmsg));
        }
    }

}
