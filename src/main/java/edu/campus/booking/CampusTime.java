package edu.campus.booking;

import java.time.Clock;
import java.time.ZoneId;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class CampusTime {
    @Bean Clock campusClock() { return Clock.system(ZoneId.of("Africa/Casablanca")); }
}
