package github.notjacobdev.core.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.types.MessagePacket;
import github.notjacobdev.core.util.MessageChecker;
import github.notjacobdev.discord.main.DscMain;
import github.notjacobdev.minecraft.main.McMain;
import github.notjacobdev.minecraft.util.Reflection;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
public class EventBus {
    private boolean stop = false;
    private boolean locked = false;
    private final HashMap<EventType, String> queue = new HashMap<>();
    public void queue(MessagePacket packet) {
        if (!locked) {
            queue.put(packet.type, packet.msg);
        }
    }
    public void clearBus(boolean override){
        if (!locked || !override) {
            queue.clear();
        }
    }
    public void stop(boolean override) {
        if (!locked || !override) {
            r.cancel();
        }
    }
    public void finishAndStop(boolean override){
        if (!locked || !override) {

            locked = true;
            boolean stopFinished = false;
            while (queue.size() == 0 && !stopFinished) {
                r.cancel();
                stopFinished = true;
            }
        }
    }
    public void stopFor(long ms, boolean override) {
        if (!locked || !override) {
            stop = true;
            new BukkitRunnable() {
                @Override
                public void run() {
                    stop = false;
                }
            }.runTaskLater(McMain.getPlugin(), ms);
        }
    }
     BukkitRunnable r = new BukkitRunnable() {
        @Override
        public void run() {
            try {
                long start = System.currentTimeMillis();
                long finish;
            if (queue.entrySet().iterator().hasNext() && !stop) {
                Map.Entry<EventType, String> e = queue.entrySet().iterator().next();
                if (queue.size() > 0) {
                    Reflection.findEventSubs(c -> c.forEach((key, value) -> {
                        if (key != null) {
                            try {
                                value.invoke(key, new MessagePacket(e.getValue(), e.getKey()));
                            } catch (IllegalAccessException | InvocationTargetException ignored) {
                            }
                        }
                    }));
                }
                if (e.getKey().transferType == TransferType.D2M && Bukkit.getOnlinePlayers().size() > 0) {
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        p.sendMessage(e.getValue());
                    }
                    queue.entrySet().remove(e);

                } else if (e.getKey().transferType == TransferType.M2D) {
                    if (Constants.DISCORD_CONFIG.getConfig().getString("default_msg_channel").equals("__none")) {
                        DscMain.getBot().getTextChannelById(Constants.LINKED_CHANNELS.getChannelUids().get(0).split("&")[0].split(":")[1]).sendMessage(e.getKey().emote + " " + MessageChecker.check(e.getValue())).queue();
                    } else {
                        DscMain.getBot().getTextChannelById(Objects.requireNonNull(Constants.DISCORD_CONFIG.getConfig().getString("default_msg_channel").split("&")[0].split(":")[1])).sendMessage(e.getKey().emote + " " + MessageChecker.check(e.getValue())).queue();
                    }
                    queue.entrySet().remove(e);
                }
                }
                finish = System.currentTimeMillis() - start;
                Constants.WATCHDOG.reportTime(finish);
            } catch (Exception e) {
                Constants.WATCHDOG.reportError(e);
            }
        }
    };
    public void executeQueue() {
       r.runTaskTimer(McMain.getPlugin(), 0L, 5L);
    }

}
