package github.notjacobdev.core.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.annotations.RunOnStart;
import github.notjacobdev.core.filesystem.DiscordConfig;
import github.notjacobdev.core.filesystem.LinkedChannels;
import github.notjacobdev.discord.main.DscMain;
import github.notjacobdev.minecraft.main.McMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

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
        new BukkitRunnable() {
            @Override
            public void run() {
                if (queue.entrySet().iterator().hasNext()) {
                    Map.Entry<EventType, String> e = queue.entrySet().iterator().next();
                    if (e.getKey() == EventType.D2M && Bukkit.getOnlinePlayers().size() > 0) {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.sendMessage(e.getValue());
                        }
                        queue.entrySet().remove(e);

                    } else if (e.getKey() == EventType.M2D) {
                        if (Constants.DISCORD_CONFIG.getConfig().getString("default_msg_channel").equals("__none")) {
                            DscMain.getBot().getTextChannelById(Constants.LINKED_CHANNELS.getChannelUids().get(0).split("&")[0].split(":")[1]).sendMessage(e.getValue()).complete();
                            queue.entrySet().remove(e);
                        } else {
                            DscMain.getBot().getTextChannelById(Objects.requireNonNull(Constants.DISCORD_CONFIG.getConfig().getString("default_msg_channel"))).sendMessage(e.getValue()).complete();
                            queue.entrySet().remove(e);
                        }
                    }
                }
            }
        }.runTaskTimer(McMain.getPlugin(), 0L, 5L);
    }

}
