package ru.chizesky.funbossbar.managers;

import org.bukkit.boss.BarStyle;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.potion.PotionEffectType;
import ru.chizesky.funbossbar.Main;

import java.util.List;

public class cfgmanager {

    private final Main plugin;
    private final FileConfiguration config;

    public cfgmanager(Main plugin) {
        this.plugin = plugin;
        this.config = plugin.getConfig();
    }

    public List<String> getcommands() {
        return config.getStringList("commands");
    }

    public int getgroupdelay(String group) {
        return config.getInt("groups." + group, config.getInt("groups.default"));
    }

    public String getbosstitle() {
        return config.getString("bossbar.title");
    }

    public BarStyle getbossstyle() {
        String style = config.getString("bossbar.style");
        try {
            return BarStyle.valueOf(style);
        } catch (IllegalArgumentException e) {
            return BarStyle.SOLID;
        }
    }

    public Sound getsoundtype() {
        String sound = config.getString("sound.type");
        try {
            return Sound.valueOf(sound);
        } catch (IllegalArgumentException e) {
            return Sound.ENTITY_ENDERMAN_TELEPORT;
        }
    }

    public float getsoundvolume() {
        return (float) config.getDouble("sound.volume");
    }

    public float getsoundpitch() {
        return (float) config.getDouble("sound.pitch");
    }

    public boolean iseffectenabled() {
        return config.getBoolean("effect.enable");
    }

    public PotionEffectType geteffecttype() {
        String effect = config.getString("effect.type");
        return PotionEffectType.getByName(effect);
    }

    public int geteffectduration() {
        return config.getInt("effect.duration") * 20;
    }

    public int geteffectamplifier() {
        return config.getInt("effect.amplifier");
    }

    public String getbuttonspace() {
        return config.getString("button.space");
    }

    public String getbuttontext() {
        return config.getString("button.text");
    }

    public String getbuttonhover() {
        return config.getString("button.hover");
    }

    public String getmessage(String path) {
        return config.getString("messages." + path);
    }

    public List<String> getcancelmessages() {
        return config.getStringList("messages.cancel");
    }
}