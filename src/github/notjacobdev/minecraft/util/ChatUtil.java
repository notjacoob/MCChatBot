package github.notjacobdev.minecraft.util;

import org.bukkit.ChatColor;

public final class ChatUtil {
    private ChatUtil() {
        throw new UnsupportedOperationException();
    }
    public static String cl(String msg) {
        return ChatColor.translateAlternateColorCodes('&', msg);
    }
    public static String usage(String syntax) {
        return cl("&cInvalid args! Usage: " + syntax);
    }
    public static String noperm() {
        return cl("&cYou don't have permission to do that!");
    }
}
