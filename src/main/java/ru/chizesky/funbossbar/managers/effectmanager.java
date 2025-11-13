package ru.chizesky.funbossbar.managers;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ru.chizesky.funbossbar.Main;

public class effectmanager {

    public static void giveeffect(Player player) {
        cfgmanager cfg = Main.getinstance().getconfigmanager();

        if (!cfg.iseffectenabled()) {
            return;
        }

        PotionEffectType type = cfg.geteffecttype();
        if (type == null) {
            return;
        }

        PotionEffect effect = new PotionEffect(
                type,
                cfg.geteffectduration(),
                cfg.geteffectamplifier(),
                false,
                false,
                true
        );

        player.addPotionEffect(effect);
    }
}