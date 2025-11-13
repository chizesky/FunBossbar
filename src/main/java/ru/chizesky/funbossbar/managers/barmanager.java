package ru.chizesky.funbossbar.managers;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import ru.chizesky.funbossbar.Main;
import ru.chizesky.funbossbar.utils.color;
import ru.chizesky.funbossbar.utils.time;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class barmanager {

    private static final Map<UUID, BossBar> activebars = new HashMap<>();

    public static void startbar(Player player, int maxtime) {
        removebar(player);

        cfgmanager cfg = Main.getinstance().getconfigmanager();
        String title = cfg.getbosstitle().replace("%time%", time.formattime(maxtime));

        BossBar bar = Bukkit.createBossBar(
                color.translate(title),
                BarColor.GREEN,
                cfg.getbossstyle()
        );

        bar.setProgress(1.0);
        bar.addPlayer(player);

        activebars.put(player.getUniqueId(), bar);
    }

    public static void updatebar(Player player, int remainingticks, int maxticks, int remainingseconds) {
        BossBar bar = activebars.get(player.getUniqueId());
        if (bar == null) return;

        cfgmanager cfg = Main.getinstance().getconfigmanager();
        String title = cfg.getbosstitle().replace("%time%", time.formattime(remainingseconds));
        bar.setTitle(color.translate(title));

        double progress = (double) remainingticks / (double) maxticks;
        progress = Math.max(0.0, Math.min(1.0, progress));

        bar.setProgress(progress);
        bar.setColor(getcolorforprogress(progress));
    }

    public static void removebar(Player player) {
        BossBar bar = activebars.remove(player.getUniqueId());
        if (bar != null) {
            bar.removePlayer(player);
            bar.removeAll();
        }
    }

    private static BarColor getcolorforprogress(double progress) {
        if (progress > 0.66) {
            return BarColor.GREEN;
        } else if (progress > 0.33) {
            return BarColor.YELLOW;
        } else {
            return BarColor.RED;
        }
    }
}