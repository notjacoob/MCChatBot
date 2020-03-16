package github.notjacobdev.core.handler;

import github.notjacobdev.minecraft.commands.MinecraftCommand;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandMap;
import org.reflections.Reflections;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class CommandHandler {
    private CommandMap cmdMap;
    public static List<MinecraftCommand> commands = new ArrayList<>();
    public CommandHandler() {

    }
    public void register(MinecraftCommand cmd) {
        cmdMap.register("MCChatBot", cmd);
    }
    public CommandMap getCommandMap() {
        return cmdMap;
    }
    public void registerAll() {
        List<MinecraftCommand> commands = new ArrayList<>();
        Reflections ref = new Reflections("github.notjacobdev.minecraft.commands");
        Set<Class<? extends MinecraftCommand>> extend = ref.getSubTypesOf(MinecraftCommand.class);
        for (Class<? extends MinecraftCommand> c : extend) {
            try {
                commands.add((MinecraftCommand) c.getDeclaredConstructors()[0].newInstance(null));
                System.out.println("added command " + commands.get(commands.size() - 1).getName());
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
        Field bukkitCommandMap;
        try {
            bukkitCommandMap = Bukkit.getServer().getClass().getDeclaredField("commandMap");
            bukkitCommandMap.setAccessible(true);
            CommandMap commandMap = (CommandMap) bukkitCommandMap.get(Bukkit.getServer());
            for (MinecraftCommand cmd : commands) {
                commandMap.register("MCChatBot", cmd);
                System.out.println("Registered command " + cmd.getName());
            }
        } catch (NoSuchFieldException | SecurityException | IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }



}
