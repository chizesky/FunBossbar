package ru.chizesky.funbossbar.managers;

import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import ru.chizesky.funbossbar.Main;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class tpmanager {

    private static final Map<UUID, TeleportData> activeteleports = new HashMap<>();
    private static final Map<UUID, BukkitRunnable> activetasks = new HashMap<>();

    private static class TeleportData {
        String command;
        int maxtime;

        TeleportData(String command, int maxtime) {
            this.command = command;
            this.maxtime = maxtime;
        }
    }

    public static boolean hasactiveteleport(Player player) {
        return activeteleports.containsKey(player.getUniqueId());
    }

    public static void startteleport(Player player, String command, int delay) {
        UUID uuid = player.getUniqueId();

        if (hasactiveteleport(player)) {
            return;
        }

        activeteleports.put(uuid, new TeleportData(command, delay));

        barmanager.startbar(player, delay);

        BukkitRunnable task = new BukkitRunnable() {
            int ticks = delay * 20;
            final int maxticks = delay * 20;

            @Override
            public void run() {
                if (!player.isOnline()) {
                    cancel();
                    activeteleports.remove(uuid);
                    activetasks.remove(uuid);
                    barmanager.removebar(player);
                    return;
                }

                if (ticks <= 0) {
                    completeteleport(player);
                    cancel();
                    return;
                }

                int remainingseconds = (int) Math.ceil(ticks / 20.0);
                barmanager.updatebar(player, ticks, maxticks, remainingseconds);
                ticks--;
            }
        };

        task.runTaskTimer(Main.getinstance(), 0L, 1L);
        activetasks.put(uuid, task);
    }

    public static void cancelteleport(Player player) {
        UUID uuid = player.getUniqueId();

        if (activetasks.containsKey(uuid)) {
            activetasks.get(uuid).cancel();
            activetasks.remove(uuid);
        }

        activeteleports.remove(uuid);
        barmanager.removebar(player);
    }

    private static void completeteleport(Player player) {
        UUID uuid = player.getUniqueId();

        TeleportData data = activeteleports.remove(uuid);
        activetasks.remove(uuid);
        barmanager.removebar(player);

        if (data != null) {
            player.performCommand(data.command);
        }

        soundmanager.playsound(player);
        effectmanager.giveeffect(player);
    }

    public static int getmaxtime(Player player) {
        TeleportData data = activeteleports.get(player.getUniqueId());
        return data != null ? data.maxtime : 0;
    }
}