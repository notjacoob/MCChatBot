package github.notjacobdev.core.filesystem;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.generics.Handler;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BaseFileHandler extends Handler {
    private static final ExecutorService IO_EXEC = Executors.newSingleThreadExecutor();
    private final List<File> files = Collections.synchronizedList(new ArrayList<>());
    public void setup() {
        IO_EXEC.execute(() -> {
            files.add(new File(Constants.BASE_DIR_PATH));
            files.add(new File(Constants.BASE_DIR_PATH + "discord/"));
            files.add(new File(Constants.BASE_DIR_PATH + "minecraft/"));
            files.add(new File(Constants.BASE_DIR_PATH + "users/"));
            files.forEach(f -> {
                if (!f.exists()) {
                    f.mkdir();
                }
            });
        });
    }
}
