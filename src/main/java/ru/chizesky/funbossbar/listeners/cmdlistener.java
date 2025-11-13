package ru.chizesky.funbossbar.listeners;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.model.user.User;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import ru.chizesky.funbossbar.Main;
import ru.chizesky.funbossbar.managers.cfgmanager;
import ru.chizesky.funbossbar.managers.tpmanager;
import ru.chizesky.funbossbar.utils.color;

import java.util.List;

public class cmdlistener implements Listener {

    private final Main plugin;

    public cmdlistener(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void oncommand(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        String message = event.getMessage().substring(1);
        String command = message.split(" ")[0].toLowerCase();

        cfgmanager cfg = plugin.getconfigmanager();

        if (!cfg.getcommands().contains(command)) {
            return;
        }

        if (tpmanager.hasactiveteleport(player)) {
            player.sendMessage(color.translate(cfg.getmessage("active-cooldown")));
            event.setCancelled(true);
            return;
        }

        int delay = getplayerdelay(player);

        if (delay == 0) {
            return;
        }

        event.setCancelled(true);

        tpmanager.startteleport(player, message, delay);
        sendcancelmessages(player, delay);
    }

    private int getplayerdelay(Player player) {
        cfgmanager cfg = plugin.getconfigmanager();

        LuckPerms api = Bukkit.getServicesManager().getRegistration(LuckPerms.class).getProvider();
        User user = api.getUserManager().getUser(player.getUniqueId());

        if (user == null) {
            return cfg.getgroupdelay("default");
        }

        String primarygroup = user.getPrimaryGroup();
        return cfg.getgroupdelay(primarygroup);
    }

    private void sendcancelmessages(Player player, int delay) {
        cfgmanager cfg = plugin.getconfigmanager();
        List<String> messages = cfg.getcancelmessages();

        for (String msg : messages) {
            if (msg.contains("{button}")) {
                sendbutton(player);
            } else {
                String formatted = msg.replace("%time%", String.valueOf(delay));
                player.sendMessage(color.translate(formatted));
            }
        }
    }

    private void sendbutton(Player player) {
        cfgmanager cfg = plugin.getconfigmanager();

        TextComponent space = new TextComponent(cfg.getbuttonspace());

        TextComponent button = new TextComponent(color.translate(cfg.getbuttontext()));
        button.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/tpcancel"));
        button.setHoverEvent(new HoverEvent(
                HoverEvent.Action.SHOW_TEXT,
                new ComponentBuilder(color.translate(cfg.getbuttonhover())).create()
        ));

        player.spigot().sendMessage(space, button);
    }
}