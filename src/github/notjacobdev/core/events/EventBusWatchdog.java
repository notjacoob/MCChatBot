package github.notjacobdev.core.events;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.concurrent.WatchdogThreadFactory;
import github.notjacobdev.minecraft.main.McMain;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class EventBusWatchdog {
    private ExecutorService t = WatchdogThreadFactory.getExecutor();
    private AtomicInteger error_count = new AtomicInteger(0);
    private AtomicInteger no_recieve_count = new AtomicInteger(0);
    private List<Long> times = Collections.synchronizedList(new ArrayList<>());
    private AtomicBoolean alreadyCleared = new AtomicBoolean(false);
    private AtomicBoolean task = new AtomicBoolean(false);
    private AtomicInteger abnormal_count = new AtomicInteger(0);
    private List<String> error_list = new ArrayList<>();
    public void reportTime(long time) {
        times.add(time);
        if (task.get()) {
            reportAbnormal();
        }
        task.set(true);
    }
    public void reportError(Exception e) {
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
    public void reportAbnormal(){
        abnormal_count.set(abnormal_count.get() + 1);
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
                if (invalid_times > 15 && !clearedThis) {
                    if (!alreadyCleared.get()) {
                        Constants.LOGGER.error("Event bus taking too long to operate! Clearing it...");
                        Constants.EVENT_BUS.clearBus();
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
                        Constants.EVENT_BUS.clearBus();
                        error_count.set(0);
                    } else {
                        Constants.LOGGER.error("MCChatBot recieved an huge amount of errors, and will shut down.");
                        Bukkit.getPluginManager().disablePlugin(McMain.getPlugin());
                    }
                }
                if (no_recieve_count.get() > 30 && !clearedThis) {
                    if (!alreadyCleared.get()) {
                        Constants.LOGGER.error("Event bus didnt report enough times! Clearing it...");
                        Constants.EVENT_BUS.clearBus();
                        clearedThis = true;
                        no_recieve_count.set(0);
                    } else {
                        Constants.LOGGER.error("MCChatBot recieved an huge amount of errors, and will shut down.");
                        Bukkit.getPluginManager().disablePlugin(McMain.getPlugin());
                    }
                }
                if (abnormal_count.get() > 50 && !clearedThis) {
                    if (!alreadyCleared.get()) {
                        Constants.LOGGER.error("Event bus recieved too many abnormal reports! Clearing it...");
                        Constants.EVENT_BUS.clearBus();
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
                } else {
                    task.set(false);
                }
            });
        }
    };
    public void start() {
        global_check.runTaskTimer(McMain.getPlugin(), 100L, 100L);
        task_check.runTaskTimer(McMain.getPlugin(), 5L, 5L);
    }
}
