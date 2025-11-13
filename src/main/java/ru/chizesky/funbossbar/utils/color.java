package ru.chizesky.funbossbar.utils;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class color {

    private static final Pattern HEX_PATTERN = Pattern.compile("#[a-fA-F0-9]{6}");
    private static final Pattern AMPERSAND_HEX_PATTERN = Pattern.compile("&x(&[a-fA-F0-9]){6}");

    public static String translate(String message) {
        if (message == null) return "";

        message = translatehex(message);
        message = translateampersandhex(message);
        message = ChatColor.translateAlternateColorCodes('&', message);

        return message;
    }

    private static String translatehex(String message) {
        Matcher matcher = HEX_PATTERN.matcher(message);
        StringBuffer buffer = new StringBuffer();

        while (matcher.find()) {
            String hexcode = matcher.group();
            try {
                ChatColor color = ChatColor.of(hexcode);
                matcher.appendReplacement(buffer, color.toString());
            } catch (Exception e) {
                matcher.appendReplacement(buffer, hexcode);
            }
        }
        matcher.appendTail(buffer);
        return buffer.toString();
    }

    private static String translateampersandhex(String message) {
        Matcher matcher = AMPERSAND_HEX_PATTERN.matcher(message);
        StringBuffer buffer = new StringBuffer();

        while (matcher.find()) {
            String hexcode = matcher.group().replace("&x", "").replace("&", "");
            try {
                ChatColor color = ChatColor.of("#" + hexcode);
                matcher.appendReplacement(buffer, color.toString());
            } catch (Exception e) {
                matcher.appendReplacement(buffer, matcher.group());
            }
        }
        matcher.appendTail(buffer);
        return buffer.toString();
    }

    public static String strip(String message) {
        return ChatColor.stripColor(translate(message));
    }
}