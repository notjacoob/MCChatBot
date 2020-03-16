package github.notjacobdev.discord.events;

import github.notjacobdev.discord.main.DscMain;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class DListenerHandler {
    private static DListenerHandler instance;
    public static DListenerHandler getInstance() {
        if (instance == null) {
            instance = new DListenerHandler();
        }
        return instance;
    }

    protected void register(ListenerAdapter ad) {
        DscMain.getBot().addEventListener(ad);
    }
}
