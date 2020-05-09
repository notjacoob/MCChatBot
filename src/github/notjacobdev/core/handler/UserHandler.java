package github.notjacobdev.core.handler;

import github.notjacobdev.core.types.User;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class UserHandler {

    private final List<User> users = new ArrayList<>();

    public User getUserByDiscord(String dscId) {
        for (User u : users) {
            if (u.getDiscordId() == null) {
                if (u.getDiscordId().equals(dscId)) {
                    return u;
                }
            }
        }
        return null;
    }
    public User getUserByMinecraftName(String name) {
        for (User u : users) {
            if (u.getPlayer().getName().equals(name)) {
                return u;
            }
        }
        return null;
    }
    public User getUserByPlayer(Player p) {
        for (User u : users) {
            if(u.getPlayer().equals(p)) {
                return u;
            }
        }
        return null;
    }
    public void addUser(User u) {
        users.add(u);
    }

}
