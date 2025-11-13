package ru.chizesky.funbossbar.managers;

import org.bukkit.entity.Player;
import ru.chizesky.funbossbar.Main;

public class soundmanager {

    public static void playsound(Player player) {
        cfgmanager cfg = Main.getinstance().getconfigmanager();

        player.playSound(
                player.getLocation(),
                cfg.getsoundtype(),
                cfg.getsoundvolume(),
                cfg.getsoundpitch()
        );
    }
}