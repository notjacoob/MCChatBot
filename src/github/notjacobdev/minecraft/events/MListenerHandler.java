package github.notjacobdev.minecraft.events;

import github.notjacobdev.minecraft.main.McMain;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;

public class MListenerHandler {
    protected void register(Listener l) {
        Bukkit.getPluginManager().registerEvents(l, McMain.getPlugin());
    }
}
