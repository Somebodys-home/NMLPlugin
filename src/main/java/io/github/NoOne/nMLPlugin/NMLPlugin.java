package io.github.NoOne.nMLPlugin;

import org.bukkit.command.CommandExecutor;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class NMLPlugin extends JavaPlugin {
    private static JavaPlugin instance;

    @Override
    public void onEnable() {
        instance = this;
    }

    public void registerCommand(String name, CommandExecutor commandExecutor) {
        getCommand(name).setExecutor(commandExecutor);
    }

    public void registerListener(Listener listener) {
        getServer().getPluginManager().registerEvents(listener, this);
    }

    public static JavaPlugin getInstance() {
        return instance;
    }
}
