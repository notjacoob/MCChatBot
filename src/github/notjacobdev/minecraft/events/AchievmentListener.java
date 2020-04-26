package github.notjacobdev.minecraft.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.events.EventType;
import github.notjacobdev.core.types.MessagePacket;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerAdvancementDoneEvent;

public class AchievmentListener extends MListenerHandler implements Listener {
    public AchievmentListener() {
        this.register(this);
    }

    @EventHandler
    public void on(PlayerAdvancementDoneEvent e) {
        Constants.EVENT_BUS.queue(new MessagePacket(e.getPlayer().getName() + " finished advancement " + e.getAdvancement(), EventType.PLAYERACHIEVE));
    }

}
