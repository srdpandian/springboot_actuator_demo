package com.example.actuator_demo.config;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class DatabaseService implements HealthIndicator {

    private static final String DATABASE_SERVER = "Database Service";

    @Override
    public Health health() {
    	System.out.println("DatabaseService health() called!");
        if (isDatabaseGoodHealth()) {
            return Health.up()
                    .withDetail(DATABASE_SERVER, "Service is running")
                    .build();
        }

        return Health.down()
                .withDetail(DATABASE_SERVER, "Service is not reachable")
                .build();
    }

    private boolean isDatabaseGoodHealth() {
        // TODO: Replace with real DB check (JPA query or JDBC)
        return true;
    }
}
