package edu.campus.booking.booking;

/**
 * The booking request cannot be honoured. The message is written for the person
 * filling in the form and can be shown to them as-is.
 */
public class BookingRejectedException extends RuntimeException {

	public BookingRejectedException(String message) {
		super(message);
	}

}
