package github.notjacobdev.core.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.concurrent.WatchdogThreadFactory;
import github.notjacobdev.minecraft.main.McMain;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class EventBusWatchdog {
    private final ExecutorService t = WatchdogThreadFactory.getExecutor();
    private final AtomicInteger error_count = new AtomicInteger(0);
    private final AtomicInteger no_receive_count = new AtomicInteger(0);
    private final List<Long> times = Collections.synchronizedList(new ArrayList<>());
    private final AtomicBoolean alreadyCleared = new AtomicBoolean(false);
    private final AtomicBoolean task = new AtomicBoolean(false);
    private final AtomicInteger abnormal_count = new AtomicInteger(0);
    private final List<String> error_list = Collections.synchronizedList(new ArrayList<>());
    private final Map<EventBusError, Long> lastReport = new ConcurrentHashMap<>();
    public void reportTime(long time) {
        times.add(time);
        if (task.get()) {
            if (lastReport.get(EventBusError.BADTIME) == null) {
                lastReport.put(EventBusError.BADTIME, System.currentTimeMillis());
            } else {
                lastReport.replace(EventBusError.BADTIME, System.currentTimeMillis());
            }
            abnormal_count.set(abnormal_count.get() + 1);
        }
        task.set(true);
    }
    public void reportError(Exception e) {
        if (lastReport.get(EventBusError.GENERIC) == null) {
            lastReport.put(EventBusError.GENERIC, System.currentTimeMillis());
        } else {
            lastReport.replace(EventBusError.GENERIC, System.currentTimeMillis());
        }
        error_count.set(error_count.get() + 1);
        error_list.add(e.getMessage());
    }
    public String getDumpErrors() {
        StringBuilder sb = new StringBuilder();
        sb.append("Event bus watchdog error dump:\n\n");
        for (String s : error_list) {
            sb.append("\n\n").append(s);
        }
        sb.append("\ndump end\n-----------------------\n");
        return sb.toString();
    }
    BukkitRunnable global_check = new BukkitRunnable() {
        @Override
        public void run() {
            t.execute(() -> {
                int invalid_times = 0;
                for (long l : times) {
                    if (l >= 10L) {
                        invalid_times++;
                    }
                }
                boolean clearedThis = false;
                if (invalid_times > 15) {
                    if (!alreadyCleared.get()) {
                        Constants.LOGGER.error("Event bus taking too long to operate! Clearing it...");
                        Constants.EVENT_BUS.clearBus(true);
                        clearedThis = true;
                        times.clear();
                    } else {
                        Constants.LOGGER.error("MCChatBot recieved an huge amount of errors, and will shut down.");
                        Bukkit.getPluginManager().disablePlugin(McMain.getPlugin());
                    }
                }
                if (error_count.get() > 3 && !clearedThis) {
                    if (!alreadyCleared.get()) {
                        clearedThis = true;
                        Constants.LOGGER.error("Event bus returned too many errors! Clearing it...");
                        Constants.EVENT_BUS.clearBus(true);
                        error_count.set(0);
                    } else {
                        Constants.LOGGER.error("MCChatBot recieved an huge amount of errors, and will shut down.");
                        Bukkit.getPluginManager().disablePlugin(McMain.getPlugin());
                    }
                }
                if (no_receive_count.get() > 30 && !clearedThis) {
                    if (!alreadyCleared.get()) {
                        Constants.LOGGER.error("Event bus didnt report enough times! Clearing it...");
                        Constants.EVENT_BUS.clearBus(true);
                        clearedThis = true;
                        no_receive_count.set(0);
                    } else {
                        Constants.LOGGER.error("MCChatBot recieved an huge amount of errors, and will shut down.");
                        Bukkit.getPluginManager().disablePlugin(McMain.getPlugin());
                    }
                }
                if (abnormal_count.get() > 50 && !clearedThis) {
                    if (!alreadyCleared.get()) {
                        Constants.LOGGER.error("Event bus recieved too many abnormal reports! Clearing it...");
                        Constants.EVENT_BUS.clearBus(true);
                        clearedThis = true;
                        abnormal_count.set(0);
                    } else {
                        Constants.LOGGER.error("MCChatBot recieved an huge amount of errors, and will shut down.");
                        Bukkit.getPluginManager().disablePlugin(McMain.getPlugin());
                    }
                }
                if (clearedThis) {
                    alreadyCleared.set(true);
                }
            });
        }
    };
    BukkitRunnable task_check = new BukkitRunnable() {
        @Override
        public void run() {
            t.execute(() -> {
                if (!task.get()) {
                    Constants.LOGGER.warn("Event bus didn't report for one cycle!");
                    no_receive_count.set(no_receive_count.get() + 1);
                    if (lastReport.get(EventBusError.NORECEIVE) == null) {
                        lastReport.put(EventBusError.NORECEIVE, System.currentTimeMillis());
                    } else {
                        lastReport.replace(EventBusError.NORECEIVE, System.currentTimeMillis());
                    }
                } else {
                    task.set(false);
                }
            });
        }
    };
    BukkitRunnable clear_check = new BukkitRunnable() {
        @Override
        public void run() {
            t.execute(() -> lastReport.forEach((err, time) -> {
                if ((System.currentTimeMillis() - time) >= 300000) {
                    switch (err) {
                        case GENERIC -> error_count.set(0);
                        case BADTIME -> abnormal_count.set(0);
                        case NORECEIVE -> no_receive_count.set(0);
                    }
                }
            }));
        }
    };
    public void start() {
        global_check.runTaskTimer(McMain.getPlugin(), 100L, 100L);
        task_check.runTaskTimer(McMain.getPlugin(), 5L, 5L);
        clear_check.runTaskTimer(McMain.getPlugin(), 2400L, 2400L);
    }
}
