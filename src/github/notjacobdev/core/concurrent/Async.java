package github.notjacobdev.core.concurrent;

import java.util.concurrent.*;

public class Async {
    private static final ThreadFactoryAdapter DEFAULT_FACTORY = new ThreadFactoryAdapter("MCChatBot_Worker-", true);
    private static final ExecutorService DEFAULT_EXECUTOR = Executors.newSingleThreadExecutor(DEFAULT_FACTORY);
    private final Runnable method;
    private ExecutorService service = null;
    public Async(Runnable m) {
        method=m;
    }
    public Async(Runnable m, ExecutorService s) {
        method=m;
        service=s;
    }
    public Async(Runnable m, ThreadFactoryAdapter t) {
        method=m;
        service=Executors.newSingleThreadExecutor(t);
    }
    public void doAsync() {
        if (service != null) {
            service.execute(method);
            return;
        }
        DEFAULT_EXECUTOR.execute(method);
    }
}
