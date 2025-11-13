package ru.chizesky.funbossbar.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.chizesky.funbossbar.Main;
import ru.chizesky.funbossbar.managers.cfgmanager;
import ru.chizesky.funbossbar.managers.tpmanager;
import ru.chizesky.funbossbar.utils.color;

public class tpcancelcommand implements CommandExecutor {

    private final Main plugin;

    public tpcancelcommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            return true;
        }

        Player player = (Player) sender;
        cfgmanager cfg = plugin.getconfigmanager();

        if (!tpmanager.hasactiveteleport(player)) {
            player.sendMessage(color.translate(cfg.getmessage("no-cooldown")));
            return true;
        }

        tpmanager.cancelteleport(player);
        player.sendMessage(color.translate(cfg.getmessage("cancel-cooldown")));

        return true;
    }
}