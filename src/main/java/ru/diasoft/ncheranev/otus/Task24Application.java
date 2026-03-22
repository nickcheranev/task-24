package ru.diasoft.ncheranev.otus;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ru.diasoft.ncheranev.otus.actuator.StartApplicationSingleton;

import java.time.LocalDateTime;

@SpringBootApplication
public class Task24Application {

    public static void main(String[] args) {
        StartApplicationSingleton.set(LocalDateTime.now());
        SpringApplication.run(Task24Application.class);
    }
}
