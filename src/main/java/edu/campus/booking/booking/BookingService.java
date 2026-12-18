package edu.campus.booking.booking;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;

@Service
@Transactional
public class BookingService {

	private final BookingRepository bookings;

	private final RoomRepository rooms;

	public BookingService(BookingRepository bookings, RoomRepository rooms) {
		this.bookings = bookings;
		this.rooms = rooms;
	}

	/**
	 * Books a room, or explains why it cannot be booked.
	 * @throws BookingRejectedException if the slot is in the past, malformed,
	 * reserved for staff, or already taken.
	 */
	public Booking book(BookingRequest request) {
		if (request.getDate() == null || request.getStartTime() == null || request.getEndTime() == null) {
			throw new BookingRejectedException("Please fill in the date and both times.");
		}
		Room room = rooms.findById(request.getRoomId())
				.orElseThrow(() -> new BookingRejectedException("That room does not exist."));
		if (request.getDate().isBefore(LocalDate.now())) {
			throw new BookingRejectedException("You cannot book a room in the past.");
		}
		if (!request.getEndTime().isAfter(request.getStartTime())) {
			throw new BookingRejectedException("The end time must be after the start time.");
		}
		if (room.isRestricted() && request.getRole() != BookerRole.STAFF) {
			throw new BookingRejectedException(
					"The " + room.getName() + " is staff only. Choose Staff to book it.");
		}
		// Read-then-write without a lock: good enough for one campus, revisit if
		// double bookings ever show up under load.
		if (bookings.countOverlapping(room.getId(), request.getDate(), request.getStartTime(),
				request.getEndTime()) > 0) {
			throw new BookingRejectedException(
					"That room is already booked at that time. Choose another slot.");
		}
		return bookings.save(new Booking(room, request.getBookerName().trim(), request.getBookerEmail().trim(),
				request.getDate(), request.getStartTime(), request.getEndTime()));
	}

	@Transactional(readOnly = true)
	public List<Booking> bookingsOn(LocalDate date) {
		return bookings.findForDate(date);
	}

	/**
	 * Cancels a booking and returns the day it was on.
	 */
	public LocalDate cancel(long id) {
		Booking booking = bookings.findById(id)
				.orElseThrow(() -> new BookingRejectedException("That booking no longer exists."));
		LocalDate date = booking.getBookingDate();
		bookings.delete(booking);
		return date;
	}

}
