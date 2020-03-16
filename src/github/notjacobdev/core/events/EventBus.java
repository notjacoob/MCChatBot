package github.notjacobdev.core.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.annotations.RunOnStart;
import github.notjacobdev.core.filesystem.DiscordConfig;
import github.notjacobdev.core.filesystem.LinkedChannels;
import github.notjacobdev.discord.main.DscMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public class EventBus {
    private HashMap<EventType, String> queue = new HashMap<>();
    public void queueToMineccraft(String formattedMessage) {
        queue.put(EventType.D2M, formattedMessage);
    }
    public void queueToDiscord(String formatted) {
        queue.put(EventType.M2D, formatted);
    }
    @RunOnStart
    public void executeQueue() {
        ScheduledThreadPoolExecutor thread = new ScheduledThreadPoolExecutor(10);
        thread.schedule(() -> {
            Map.Entry<EventType, String> e = queue.entrySet().iterator().next();
            if (e.getKey() == EventType.D2M) {
                for (Player p : Bukkit.getOnlinePlayers()) {
                    p.sendMessage(e.getValue());
                }
            } else if (e.getKey() == EventType.M2D) {
                if (Constants.DISCORD_CONFIG.getConfig().getString("default_msg_channel").equals("__none")) {
                    DscMain.getBot().getTextChannelById(LinkedChannels.getInstance().getChannelUids().get(0)).sendMessage(e.getValue());
                } else {
                    DscMain.getBot().getTextChannelById(Objects.requireNonNull(Constants.DISCORD_CONFIG.getConfig().getString("default_msg_channel"))).sendMessage(e.getValue());
                }
            }
        }, 1L, TimeUnit.MILLISECONDS);
    }

}
