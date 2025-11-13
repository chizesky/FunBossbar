package ru.chizesky.funbossbar;

import org.bukkit.plugin.java.JavaPlugin;
import ru.chizesky.funbossbar.listeners.cmdlistener;
import ru.chizesky.funbossbar.listeners.damagelistener;
import ru.chizesky.funbossbar.managers.cfgmanager;

public final class Main extends JavaPlugin {

    private static Main instance;
    private cfgmanager configmanager;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();
        configmanager = new cfgmanager(this);

        getServer().getPluginManager().registerEvents(new cmdlistener(this), this);
        getServer().getPluginManager().registerEvents(new damagelistener(this), this);

        getCommand("tpcancel").setExecutor(new ru.chizesky.funbossbar.commands.tpcancelcommand(this));
    }

    @Override
    public void onDisable() {
    }

    public static Main getinstance() {
        return instance;
    }

    public cfgmanager getconfigmanager() {
        return configmanager;
    }
}