package github.notjacobdev.core.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.annotations.RunOnStart;
import github.notjacobdev.core.util.MessageChecker;
import github.notjacobdev.discord.main.DscMain;
import github.notjacobdev.minecraft.main.McMain;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
public class EventBus {
    private boolean stop = false;
    private boolean locked = false;
    private HashMap<EventType, String> queue = new HashMap<>();
    public void queueToMineccraft(String formattedMessage) {
        if (!locked) {
            queue.put(EventType.D2M, formattedMessage);
        }
    }
    public void queueToDiscord(String formatted) {
        if (!locked) {
            queue.put(EventType.M2D, formatted);
        }
    }
    public void queue(EventType type, String formatted) {
        queue.put(type, formatted);
    }
    public void clearBus(){
        queue.clear();
    }
    public void stop() {
        r.cancel();
    }
    public void finishAndStop(){
        locked = true;
        boolean stopFinished = false;
        while (queue.size() == 0 && !stopFinished) {
            r.cancel();
            stopFinished = true;
        }
    }
    public void stopFor(long ms) {
        stop = true;
        new BukkitRunnable() {
            @Override
            public void run() {
                stop = false;
            }
        }.runTaskLater(McMain.getPlugin(), ms);
    }
     BukkitRunnable r = new BukkitRunnable() {
        @Override
        public void run() {
            if (queue.entrySet().iterator().hasNext() && !stop) {
                Map.Entry<EventType, String> e = queue.entrySet().iterator().next();
                if (e.getKey() == EventType.D2M && Bukkit.getOnlinePlayers().size() > 0) {
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        p.sendMessage(e.getValue());
                    }
                    queue.entrySet().remove(e);

                } else if (e.getKey() == EventType.M2D) {
                    if (Constants.DISCORD_CONFIG.getConfig().getString("default_msg_channel").equals("__none")) {
                        DscMain.getBot().getTextChannelById(Constants.LINKED_CHANNELS.getChannelUids().get(0).split("&")[0].split(":")[1]).sendMessage(MessageChecker.check(e.getValue())).complete();
                    } else {
                        DscMain.getBot().getTextChannelById(Objects.requireNonNull(Constants.DISCORD_CONFIG.getConfig().getString("default_msg_channel").split("&")[0].split(":")[1])).sendMessage(MessageChecker.check(e.getValue())).complete();
                    }
                    queue.entrySet().remove(e);
                }
            }
        }
    };
    @RunOnStart
    public void executeQueue() {
       r.runTaskTimer(McMain.getPlugin(), 0L, 5L);
    }

}
