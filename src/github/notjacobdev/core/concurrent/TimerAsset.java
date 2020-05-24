package github.notjacobdev.core.concurrent;

import github.notjacobdev.core.Constants;


public class TimerAsset {
    public final Runnable ACTION;
    public final long DELAY;
    public final long INTERVAL;
    public TimerAsset(Runnable action, long delay, long interval) {
        this.ACTION=action;
        this.DELAY=System.currentTimeMillis() + (delay * 50);
        this.INTERVAL = interval;
    }
    public void cancel() {
        Constants.GLOBAL_TIMER.queue.remove(this);
    }
}
