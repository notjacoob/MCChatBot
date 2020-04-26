package github.notjacobdev.minecraft.events;

import com.palmergames.bukkit.TownyChat.channels.channelTypes;
import github.notjacobdev.core.Constants;
import github.notjacobdev.core.events.EventType;
import github.notjacobdev.core.types.MessagePacket;
import github.notjacobdev.core.util.NameUtil;
import github.notjacobdev.discord.util.Assurance;
import github.notjacobdev.minecraft.external.TChat;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class MCChatListener extends MListenerHandler implements Listener {

    public MCChatListener() {
        register(this);
    }

    @EventHandler
    public void on(AsyncPlayerChatEvent e) {
        if (Assurance.hasTowny()) {
            if (TChat.getInstance().getTownyChat().getChannelsHandler().getActiveChannel(e.getPlayer(), channelTypes.GLOBAL).getName().equals(TChat.getInstance().getTownyChat().getChannelsHandler().getDefaultChannel().getName())) {
                if (presence(e.getPlayer())) {
                    Constants.EVENT_BUS.queue(new MessagePacket( NameUtil.formatName(e.getPlayer()) + ": " + e.getMessage(), EventType.MCMESSAGE));
                }
            }
        } else {
            Constants.EVENT_BUS.queue(new MessagePacket(NameUtil.formatName(e.getPlayer()) + ": " + e.getMessage(), EventType.MCMESSAGE));
        }
    }
    private boolean presence(Player p) {
        return TChat.getInstance().getTownyChat().getChannelsHandler().getActiveChannel(p, channelTypes.GLOBAL).getName().equals(TChat.getInstance().getTownyChat().getChannelsHandler().getDefaultChannel().getName());
    }
}
