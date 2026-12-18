package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class BookingServiceTests {

	@Autowired
	private BookingService bookingService;

	@Autowired
	private BookingRepository bookings;

	@Autowired
	private RoomRepository rooms;

	private static final LocalDate NEXT_WEEK = LocalDate.now().plusDays(7);

	@Test
	void booksAFreeSlot() {
		Room room = room("Seminar Room 12");

		Booking booking = bookingService.book(request(room, NEXT_WEEK, "09:00", "10:00", BookerRole.STUDENT));

		assertThat(booking.getId()).isNotNull();
		assertThat(booking.getRoom().getName()).isEqualTo("Seminar Room 12");
		assertThat(booking.getBookerName()).isEqualTo("Ada Lovelace");
		assertThat(bookings.findForDate(NEXT_WEEK)).hasSize(1);
	}

	@Test
	void rejectsAnOverlappingBooking() {
		Room room = room("Seminar Room 12");
		bookingService.book(request(room, NEXT_WEEK, "09:00", "10:00", BookerRole.STUDENT));

		assertThatThrownBy(() -> bookingService.book(request(room, NEXT_WEEK, "09:30", "10:30", BookerRole.STUDENT)))
				.isInstanceOf(BookingRejectedException.class)
				.hasMessageContaining("already booked");
	}

	@Test
	void allowsBookingsThatTouchButDoNotOverlap() {
		Room room = room("Seminar Room 12");

		bookingService.book(request(room, NEXT_WEEK, "09:00", "10:00", BookerRole.STUDENT));
		bookingService.book(request(room, NEXT_WEEK, "10:00", "11:00", BookerRole.STUDENT));

		assertThat(bookings.findForDate(NEXT_WEEK)).hasSize(2);
	}

	@Test
	void rejectsABookingThatEndsBeforeItStarts() {
		Room room = room("Seminar Room 12");

		assertThatThrownBy(() -> bookingService.book(request(room, NEXT_WEEK, "11:00", "10:00", BookerRole.STUDENT)))
				.isInstanceOf(BookingRejectedException.class)
				.hasMessageContaining("after the start time");
	}

	@Test
	void rejectsABookingInThePast() {
		Room room = room("Seminar Room 12");

		assertThatThrownBy(() -> bookingService.book(request(room, LocalDate.now().minusDays(1), "09:00", "10:00", BookerRole.STUDENT)))
				.isInstanceOf(BookingRejectedException.class)
				.hasMessageContaining("past");
	}

	@Test
	void restrictedRoomsAreOnlyForStaff() {
		Room boardroom = room("Boardroom");

		assertThatThrownBy(() -> bookingService.book(request(boardroom, NEXT_WEEK, "14:00", "15:00", BookerRole.STUDENT)))
				.isInstanceOf(BookingRejectedException.class)
				.hasMessageContaining("staff");

		Booking booking = bookingService.book(request(boardroom, NEXT_WEEK, "14:00", "15:00", BookerRole.STAFF));

		assertThat(booking.getId()).isNotNull();
	}

	@Test
	void cancellingRemovesTheBooking() {
		Room room = room("Seminar Room 12");
		Booking booking = bookingService.book(request(room, NEXT_WEEK, "09:00", "10:00", BookerRole.STUDENT));

		LocalDate cancelledOn = bookingService.cancel(booking.getId());

		assertThat(cancelledOn).isEqualTo(NEXT_WEEK);
		assertThat(bookings.findForDate(NEXT_WEEK)).isEmpty();
	}

	@Test
	void cancellingAnUnknownBookingFails() {
		assertThatThrownBy(() -> bookingService.cancel(9999L))
				.isInstanceOf(BookingRejectedException.class)
				.hasMessageContaining("no longer exists");
	}

	private Room room(String name) {
		return rooms.findAll().stream()
				.filter(room -> room.getName().equals(name))
				.findFirst()
				.orElseThrow(() -> new AssertionError("Seed room not found: " + name));
	}

	private BookingRequest request(Room room, LocalDate date, String start, String end, BookerRole role) {
		return new BookingRequest("Ada Lovelace", "ada@campus.edu", room.getId(), date,
				LocalTime.parse(start), LocalTime.parse(end), role);
	}

}
