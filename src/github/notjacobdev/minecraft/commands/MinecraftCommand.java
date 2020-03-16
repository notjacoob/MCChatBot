package github.notjacobdev.minecraft.commands;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.handler.CommandHandler;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public abstract class MinecraftCommand extends Command {

    protected MinecraftCommand(String name) {
        super(name);
    }

    public abstract boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args);

    protected MinecraftCommand(String name, String... aliases) {
        super(name);
        setAliases(Arrays.asList(aliases));
    }

}
