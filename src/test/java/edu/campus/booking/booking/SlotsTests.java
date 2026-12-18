package edu.campus.booking.booking;

import java.time.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SlotsTests {
    @Test void boundaries() {
        var now = LocalDateTime.of(2027,1,4,10,0);
        var day = now.toLocalDate();
        assertTrue(Slots.open(day.plusDays(30), now));
        assertFalse(Slots.open(day.plusDays(31), now));
        assertFalse(Slots.open(day.minusDays(1), now));
        assertFalse(Slots.open(day.plusDays(6), now));
        assertFalse(Slots.valid(day, LocalTime.of(10,0), LocalTime.NOON, now));
        assertFalse(Slots.valid(day, LocalTime.of(10,15), LocalTime.NOON, now));
        assertTrue(Slots.valid(day, LocalTime.of(10,30), LocalTime.of(14,30), now));
        assertFalse(Slots.valid(day, LocalTime.of(10,30), LocalTime.of(15,0), now));
        assertTrue(Slots.valid(day, LocalTime.of(19,30), LocalTime.of(20,0), now));
        assertFalse(Slots.valid(day, LocalTime.of(19,30), LocalTime.of(20,30), now));
    }
}
