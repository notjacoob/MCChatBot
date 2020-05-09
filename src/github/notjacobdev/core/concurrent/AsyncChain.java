package github.notjacobdev.core.concurrent;

import github.notjacobdev.minecraft.main.McMain;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayDeque;

public class AsyncChain {
    private final ArrayDeque<Async> queue = new ArrayDeque<>();

    public AsyncChain() {
        new BukkitRunnable() {
            @Override
            public void run() {
                if (queue.size() > 0) {
                    queue.poll().doAsync();
                }
            }
        }.runTaskTimer(McMain.getPlugin(), 0L, 1L);
    }

    public AsyncChain then(Runnable r) {
        queue.add(new Async(r));
        return this;
    }
    public AsyncChain then(Async a) {
        queue.add(a);
        return this;
    }


}
