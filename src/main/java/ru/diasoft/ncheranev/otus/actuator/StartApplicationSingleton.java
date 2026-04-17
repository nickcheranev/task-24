package ru.diasoft.ncheranev.otus.actuator;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class StartApplicationSingleton {
    private static LocalDateTime timestamp;

    public static void set(LocalDateTime value) {
        timestamp = value;
    }

    public static LocalDateTime get() {
        return timestamp;
    }
}
