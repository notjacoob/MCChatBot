package github.notjacobdev.minecraft.events;

import com.sun.tools.internal.jxc.ap.Const;
import github.notjacobdev.core.Constants;
import github.notjacobdev.core.annotations.NewInstanceOnStart;
import github.notjacobdev.core.events.EventType;
import github.notjacobdev.core.types.User;
import github.notjacobdev.core.util.NameUtil;
import github.notjacobdev.discord.main.DscMain;
import github.notjacobdev.minecraft.util.ChatUtil;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Objects;

@NewInstanceOnStart
public class JoinListener extends MListenerHandler implements Listener {

    public JoinListener() {
        register(this);
    }
    @EventHandler
    public void on(PlayerJoinEvent e) {
        User u = new User(e.getPlayer());
        if (u.hasDiscordVerif()) {
            String verifmsg = "&b--------------------------------\n" + "&6&lDiscord verification: \n" + "&r&bDiscord user " + u.getDiscordVerif().getNameWithTag() + " requested to be linked to this account!\n" + "Run /acceptdiscordverif to accept (/denydiscordverif) to deny\n" + "&b--------------------------------";
            e.getPlayer().sendMessage(ChatUtil.cl(verifmsg));
        }
        Constants.DISCORD_CONFIG.reload();
        if (Constants.DISCORD_CONFIG.getConfig().getBoolean("notify_on_join.notify")) {
            if (Constants.DISCORD_CONFIG.getConfig().getString("notify_on_join.channel").equals("__default")) {
                Constants.EVENT_BUS.queue(EventType.M2D, NameUtil.formatName(e.getPlayer()) + " connected to the minecraft server!");
            } else {
                DscMain.getBot().getTextChannelById(Objects.requireNonNull(Constants.DISCORD_CONFIG.getConfig().getString("notify_on_join.channel"))).sendMessage(NameUtil.formatName(e.getPlayer()) + " connected to the minecraft server!").queue();
            }
        }
    }
    @EventHandler
    public void on(PlayerQuitEvent e) {
        if (Constants.DISCORD_CONFIG.getConfig().getBoolean("notify_on_join.notify")) {
            if (Constants.DISCORD_CONFIG.getConfig().getString("notify_on_join.channel").equals("__default")) {
                Constants.EVENT_BUS.queue(EventType.M2D, NameUtil.formatName(e.getPlayer()) + " disconnected from the minecraft server");
            } else {
                DscMain.getBot().getTextChannelById(Objects.requireNonNull(Constants.DISCORD_CONFIG.getConfig().getString("notify_on_join.channel"))).sendMessage(NameUtil.formatName(e.getPlayer()) + " disconnected from the minecraft server").queue();
            }
        }
    }

}
