package ru.chizesky.funbossbar.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import ru.chizesky.funbossbar.Main;
import ru.chizesky.funbossbar.managers.cfgmanager;
import ru.chizesky.funbossbar.managers.tpmanager;
import ru.chizesky.funbossbar.utils.color;

public class damagelistener implements Listener {

    private final Main plugin;

    public damagelistener(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = false)
    public void ondamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player)) {
            return;
        }

        Player damaged = (Player) event.getEntity();

        if (!tpmanager.hasactiveteleport(damaged)) {
            return;
        }

        tpmanager.cancelteleport(damaged);

        cfgmanager cfg = plugin.getconfigmanager();
        damaged.sendMessage(color.translate(cfg.getmessage("damage-cancel")));
    }
}