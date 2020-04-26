package github.notjacobdev.minecraft.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.events.EventType;
import github.notjacobdev.core.types.MessagePacket;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener extends MListenerHandler implements Listener {
    public DeathListener() {
        register(this);
    }

    @EventHandler
    public void on(PlayerDeathEvent e) {
        Constants.EVENT_BUS.queue(new MessagePacket(e.getDeathMessage(), EventType.PLAYERDEATH));
    }

}
