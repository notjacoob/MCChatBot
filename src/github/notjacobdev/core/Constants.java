package github.notjacobdev.core;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import github.notjacobdev.core.annotations.NStartScanner;
import github.notjacobdev.core.annotations.RStartScanner;
import github.notjacobdev.core.events.EventBus;
import github.notjacobdev.core.filesystem.BaseFileHandler;
import github.notjacobdev.core.filesystem.DiscordConfig;
import github.notjacobdev.core.filesystem.LinkedChannels;
import github.notjacobdev.core.filesystem.UserCacheFS;
import github.notjacobdev.core.handler.CommandHandler;
import github.notjacobdev.core.handler.UserHandler;
import github.notjacobdev.discord.main.DscMain;
import org.bukkit.Bukkit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Constants {

    public static final String BASE_DIR_PATH = "MCChatBot/";
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static final EventBus EVENT_BUS = new EventBus();
    public static final DscMain BOT_CONTROLLER = new DscMain();
    public static final NStartScanner N_START_SCANNER = new NStartScanner();
    public static final RStartScanner R_START_SCANNER = new RStartScanner();
    public static final BaseFileHandler BASE_FILE_HANDLER = new BaseFileHandler();
    public static final DiscordConfig DISCORD_CONFIG = new DiscordConfig();
    public static final UserHandler USER_HANDLER = new UserHandler();
    public static final UserCacheFS USER_CACHE = new UserCacheFS();
    public static final LinkedChannels LINKED_CHANNELS = new LinkedChannels();
    public static final CommandHandler COMMAND_HANDLER = new CommandHandler();
    public static final Logger LOGGER = LoggerFactory.getLogger("MCChatBot");

}
