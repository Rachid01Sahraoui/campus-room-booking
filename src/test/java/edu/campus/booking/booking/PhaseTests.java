package edu.campus.booking.booking;

import java.time.*;
import org.junit.jupiter.api.Test;
import edu.campus.booking.user.User;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PhaseTests {
    @Test void exactStartAndEnd() {
        var day = LocalDate.of(2027,1,4);
        var viewer = new User(1,"Lina","lina@example.com",User.Role.STUDENT);
        var booking = new Booking(null, viewer, day, LocalTime.of(9,0), LocalTime.NOON, day.atStartOfDay());
        org.junit.jupiter.api.Assertions.assertFalse(booking.cancellable(day.atTime(9,0)));
        org.junit.jupiter.api.Assertions.assertFalse(booking.cancellable(day.atTime(12,0)));
        assertEquals("Upcoming", booking.phase(day.atTime(8,59)));
        assertEquals("In progress", booking.phase(day.atTime(9,0)));
        assertEquals("Past", booking.phase(day.atTime(12,0)));
    }
}
