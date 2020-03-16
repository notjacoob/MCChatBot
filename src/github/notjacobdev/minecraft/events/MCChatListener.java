package github.notjacobdev.minecraft.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.annotations.NewInstanceOnStart;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

@NewInstanceOnStart
public class MCChatListener extends MListenerHandler implements Listener {

    public MCChatListener() {
        register(this);
    }

    @EventHandler
    public void on(AsyncPlayerChatEvent e) {
        Constants.EVENT_BUS.queueToDiscord("[MINECRAFT] " + e.getPlayer().getDisplayName() + ": " + e.getMessage());
    }

}
