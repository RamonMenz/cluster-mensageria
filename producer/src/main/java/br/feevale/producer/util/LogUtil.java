package br.feevale.producer.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogUtil {

    public static final String SEPARATOR = " - ";

    public static final String TIME_FORMAT = "HH:mm:ss:SSS";

    public static void log(final String message) {
        System.out.println(getTime() + SEPARATOR + message);
    }

    private static String getTime() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern(TIME_FORMAT));
    }

}
