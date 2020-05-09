package github.notjacobdev.core.concurrent;

import github.notjacobdev.core.Constants;
import github.notjacobdev.minecraft.main.McMain;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;

public class GlobalTimer {

    public GlobalTimer() {
        runnable.runTaskTimer(McMain.getPlugin(), 0L, 1L);
    }

    public HashMap<TimerAsset, Long> queue = new HashMap<>();

    public void queue(Runnable action, long interval, long delay) {
        TimerAsset asset = new TimerAsset(action, delay, interval);
        queue.put(asset, asset.DELAY);
    }

    BukkitRunnable runnable = new BukkitRunnable() {
        @Override
        public void run() {
            final long current = System.currentTimeMillis();
            queue.forEach((k, v) -> {
                if ((current - v) >= (k.INTERVAL * 50) && k.DELAY < current) {
                    k.ACTION.run();
                    queue.replace(k, current);
                }
            });
        }
    };

}
