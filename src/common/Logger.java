package common;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static LocalTime simulatedTime = LocalTime.of(10, 0, 0);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void log(String source, String event) {
        System.out.printf("[%s] [%s] %s%n", simulatedTime.format(FORMATTER), source, event);
        simulatedTime = simulatedTime.plusMinutes(2); // крокуємо час для наочності
    }

    public static void resetTime(int hour, int minute) {
        simulatedTime = LocalTime.of(hour, minute, 0);
    }
}