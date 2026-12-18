package edu.campus.booking.booking;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Form-backing object for the booking page, also passed to
 * {@link BookingService}.
 */
public class BookingRequest {

	@NotBlank(message = "Please enter your name.")
	private String bookerName;

	@NotBlank(message = "Please enter your email address.")
	@Email(message = "Please enter a valid email address.")
	private String bookerEmail;

	@NotNull(message = "Please choose a room.")
	private Long roomId;

	@NotNull(message = "Please choose a date.")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate date;

	@NotNull(message = "Please choose a start time.")
	@DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
	private LocalTime startTime;

	@NotNull(message = "Please choose an end time.")
	@DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
	private LocalTime endTime;

	@NotNull(message = "Please choose who is booking.")
	private BookerRole role = BookerRole.STUDENT;

	public BookingRequest() {
	}

	public BookingRequest(String bookerName, String bookerEmail, Long roomId, LocalDate date,
			LocalTime startTime, LocalTime endTime, BookerRole role) {
		this.bookerName = bookerName;
		this.bookerEmail = bookerEmail;
		this.roomId = roomId;
		this.date = date;
		this.startTime = startTime;
		this.endTime = endTime;
		this.role = role;
	}

	public String getBookerName() {
		return bookerName;
	}

	public void setBookerName(String bookerName) {
		this.bookerName = bookerName;
	}

	public String getBookerEmail() {
		return bookerEmail;
	}

	public void setBookerEmail(String bookerEmail) {
		this.bookerEmail = bookerEmail;
	}

	public Long getRoomId() {
		return roomId;
	}

	public void setRoomId(Long roomId) {
		this.roomId = roomId;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}

	public LocalTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}

	public BookerRole getRole() {
		return role;
	}

	public void setRole(BookerRole role) {
		this.role = role;
	}

}
