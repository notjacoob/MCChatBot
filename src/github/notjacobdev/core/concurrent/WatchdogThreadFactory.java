package github.notjacobdev.core.concurrent;

        import github.notjacobdev.core.Constants;
        import org.jetbrains.annotations.NotNull;

        import java.util.concurrent.ExecutorService;
        import java.util.concurrent.Executors;
        import java.util.concurrent.ThreadFactory;

public class WatchdogThreadFactory implements ThreadFactory {
    int count = 0;
    @Override
    public Thread newThread(@NotNull Runnable r) {
        if (count < 1) {
            Thread t = new Thread(r);
            t.setName("MCChatBot-EventBus-Watchdog");
            count++;
            return t;
        } else {
            throw new UnsupportedOperationException();
        }
    }
    public static ExecutorService getExecutor() {
        ExecutorService internal = Executors.newSingleThreadExecutor(new WatchdogThreadFactory());
        internal.execute(() -> Constants.LOGGER.info("Watchdog thread created!"));
        return internal;
    }
}
