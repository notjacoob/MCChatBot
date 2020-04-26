package github.notjacobdev.core.concurrent;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.ThreadFactory;

public class ThreadFactoryAdapter implements ThreadFactory {

    private final boolean hasName;
    private final String defName;
    private final boolean numbering;
    private int num = 0;

    public ThreadFactoryAdapter(String defaultThreadName, boolean useNumbering) {
        hasName=true;
        this.defName=defaultThreadName;
        this.numbering=useNumbering;
    }
    public ThreadFactoryAdapter() {
        hasName=false;
        defName=null;
        numbering=false;
    }

    public Thread newThreadNoExecutor(ThreadFactory t) {
        Thread thread = new Thread();
        if (hasName) {
            thread.setName(defName + (numbering ? num : ""));
            if (numbering) {
                num++;
            }
        }
        return thread;
    }

    @Override
    public Thread newThread(@NotNull Runnable r) {
        Thread thread = new Thread(r);
        if (hasName) {
            thread.setName(defName + (numbering ? num : ""));
            if (numbering) {
                num++;
            }
        }
        return thread;
    }
}
