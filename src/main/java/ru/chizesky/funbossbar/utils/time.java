package ru.chizesky.funbossbar.utils;

public class time {

    public static String formattime(int seconds) {
        if (seconds == 1) {
            return seconds + " секунда";
        } else if (seconds >= 2 && seconds <= 4) {
            return seconds + " секунды";
        } else {
            return seconds + " секунд";
        }
    }
}