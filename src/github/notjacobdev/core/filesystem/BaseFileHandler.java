package github.notjacobdev.core.filesystem;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.generics.Handler;

import java.io.File;
import java.util.ArrayList;

public class BaseFileHandler extends Handler {
    private ArrayList<File> files = new ArrayList<>();
    public void setup() {
        files.add(new File(Constants.BASE_DIR_PATH));
        files.add(new File(Constants.BASE_DIR_PATH + "discord/"));
        files.add(new File(Constants.BASE_DIR_PATH + "minecraft/"));
        files.add(new File(Constants.BASE_DIR_PATH + "users/"));
        files.forEach(f -> {
            if (!f.exists()) {
                f.mkdir();
                System.out.println(f.getAbsolutePath());
            }
        });
    }
}
