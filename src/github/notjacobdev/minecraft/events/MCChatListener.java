package github.notjacobdev.minecraft.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.util.NameUtil;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class MCChatListener extends MListenerHandler implements Listener {

    public MCChatListener() {
        register(this);
    }

    @EventHandler
    public void on(AsyncPlayerChatEvent e) {
        Constants.EVENT_BUS.queueToDiscord("[MINECRAFT] " + NameUtil.formatName(e.getPlayer()) + ": " + e.getMessage());
        Constants.LOGGER.info("Recieved ingame chat message from " + e.getPlayer().getName() + "[" + e.getPlayer().getUniqueId() + "]. Queueing to event bus!");
    }

}
