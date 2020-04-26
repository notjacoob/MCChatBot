package github.notjacobdev.minecraft.external;

import com.palmergames.bukkit.TownyChat.Chat;

public class TChat {
    private Chat instance;
    private static TChat thisInstance = new TChat();
    private TChat() {
        instance = Chat.getPlugin(Chat.class);
    }
    public static TChat getInstance() {
        return thisInstance;
    }
    public Chat getTownyChat() {
        return instance;
    }
}
