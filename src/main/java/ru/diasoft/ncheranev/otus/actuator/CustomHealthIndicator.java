package ru.diasoft.ncheranev.otus.actuator;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CustomHealthIndicator implements HealthIndicator {
    public Health health() {
        Health.Builder status = Health.up();
        var startTime = StartApplicationSingleton.get();

        if (LocalDateTime.now().isBefore(startTime.plusMinutes(1L))) {
            status = Health.down();
        }
        return status.build();
    }
}
