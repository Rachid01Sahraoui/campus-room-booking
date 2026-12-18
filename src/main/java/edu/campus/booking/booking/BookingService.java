package edu.campus.booking.booking;

import java.time.*;
import edu.campus.booking.room.Rooms;
import edu.campus.booking.user.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

@Service
public class BookingService {
    private final Rooms rooms;
    private final Bookings bookings;
    private final Clock clock;

    BookingService(Rooms rooms, Bookings bookings, Clock clock) {
        this.rooms = rooms;
        this.bookings = bookings;
        this.clock = clock;
    }

    @Transactional
    public void reserve(User viewer, long id, LocalDate day, LocalTime start, LocalTime end) {
        // Lock the room even when the day's first booking has not been inserted yet.
        var room = rooms.lockRoom(id).orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Unknown room."));
        var now = LocalDateTime.now(clock);
        if (room.isRestricted() && !viewer.staff())
            throw new ResponseStatusException(FORBIDDEN, "This room is reserved for staff.");
        if (!Slots.valid(day, start, end, now))
            throw new ResponseStatusException(BAD_REQUEST, "Choose a future slot of 30 minutes to 4 hours within opening hours.");
        if (bookings.active(day).stream().anyMatch(b -> b.overlaps(id, start, end)))
            throw new ResponseStatusException(CONFLICT, "This room is already booked. Choose another slot.");
        bookings.save(new Booking(room, viewer, day, start, end, now));
    }

    @Transactional
    public void cancel(User user, long id, boolean confirmed) {
        if (!confirmed) throw new ResponseStatusException(BAD_REQUEST, "Confirm cancellation first.");
        var booking = bookings.findLockedById(id)
            .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Unknown booking."));
        if (!booking.ownedBy(user))
            throw new ResponseStatusException(FORBIDDEN, "You can only cancel your own bookings.");
        var now = LocalDateTime.now(clock);
        if (!booking.cancellable(now))
            throw new ResponseStatusException(CONFLICT, "Only upcoming bookings can be cancelled.");
        booking.cancel(now);
    }
}
