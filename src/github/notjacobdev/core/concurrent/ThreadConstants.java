package github.notjacobdev.core.concurrent;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadConstants {

    public static final ExecutorService IO_THREAD_POOL = Executors.newCachedThreadPool(new BotThreadFactory());

}
