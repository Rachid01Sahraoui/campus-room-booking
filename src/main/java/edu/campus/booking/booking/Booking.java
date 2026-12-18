package edu.campus.booking.booking;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

import edu.campus.booking.room.Room;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * A slot of a room held by one person. Two bookings of the same room may never
 * overlap in time.
 */
@Entity
@Table(name = "bookings")
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "room_id", nullable = false)
	private Room room;

	@Column(name = "booker_name", nullable = false)
	private String bookerName;

	@Column(name = "booker_email", nullable = false)
	private String bookerEmail;

	@Column(name = "booking_date", nullable = false)
	private LocalDate bookingDate;

	@Column(name = "start_time", nullable = false)
	private LocalTime startTime;

	@Column(name = "end_time", nullable = false)
	private LocalTime endTime;

	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

	protected Booking() {
		// for JPA
	}

	public Booking(Room room, String bookerName, String bookerEmail, LocalDate bookingDate,
			LocalTime startTime, LocalTime endTime) {
		this.room = room;
		this.bookerName = bookerName;
		this.bookerEmail = bookerEmail;
		this.bookingDate = bookingDate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.createdAt = Instant.now();
	}

	public Long getId() {
		return id;
	}

	public Room getRoom() {
		return room;
	}

	public String getBookerName() {
		return bookerName;
	}

	public String getBookerEmail() {
		return bookerEmail;
	}

	public LocalDate getBookingDate() {
		return bookingDate;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public LocalTime getEndTime() {
		return endTime;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

}
