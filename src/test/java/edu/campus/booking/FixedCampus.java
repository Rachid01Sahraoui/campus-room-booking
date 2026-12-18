package edu.campus.booking;

import java.time.*;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@TestConfiguration
public class FixedCampus {
    @Bean @Primary Clock fixedClock() {
        var zone = ZoneId.of("Africa/Casablanca");
        return Clock.fixed(LocalDateTime.of(2027,1,4,10,0).atZone(zone).toInstant(), zone);
    }
}
