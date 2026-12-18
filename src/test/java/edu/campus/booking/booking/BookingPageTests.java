package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class BookingPageTests {

	@Autowired
	private MockMvc mvc;

	@Autowired
	private BookingService bookingService;

	@Autowired
	private BookingRepository bookings;

	@Autowired
	private RoomRepository rooms;

	private static final LocalDate NEXT_WEEK = LocalDate.now().plusDays(7);

	@Test
	void theHomePageSendsVisitorsToTheBookingPage() throws Exception {
		mvc.perform(get("/"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/bookings"));
	}

	@Test
	void theBookingPageShowsTheFormAndTheRooms() throws Exception {
		mvc.perform(get("/bookings"))
				.andExpect(status().isOk())
				.andExpect(view().name("bookings/index"))
				.andExpect(model().attributeExists("rooms", "bookings", "request", "roles", "date"))
				.andExpect(content().string(containsString("Book a room")))
				.andExpect(content().string(containsString("Seminar Room 12")));
	}

	@Test
	void bookingARoomRedirectsToTheDayWithAConfirmation() throws Exception {
		Room room = room("Seminar Room 12");

		mvc.perform(post("/bookings")
						.param("bookerName", "Ada Lovelace")
						.param("bookerEmail", "ada@campus.edu")
						.param("roomId", room.getId().toString())
						.param("date", NEXT_WEEK.toString())
						.param("startTime", "09:00")
						.param("endTime", "10:00")
						.param("role", "STUDENT"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/bookings?date=" + NEXT_WEEK));

		assertThat(bookings.findForDate(NEXT_WEEK))
				.singleElement()
				.satisfies(booking -> {
					assertThat(booking.getBookerName()).isEqualTo("Ada Lovelace");
					assertThat(booking.getStartTime()).isEqualTo(LocalTime.of(9, 0));
				});
	}

	@Test
	void theDayViewListsTheBookingsForThatDay() throws Exception {
		Room room = room("Seminar Room 12");
		bookingService.book(new BookingRequest("Ada Lovelace", "ada@campus.edu", room.getId(), NEXT_WEEK,
				LocalTime.of(9, 0), LocalTime.of(10, 0), BookerRole.STUDENT));

		mvc.perform(get("/bookings").param("date", NEXT_WEEK.toString()))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Ada Lovelace")))
				.andExpect(content().string(containsString("Seminar Room 12")))
				.andExpect(content().string(containsString("09:00")));
	}

	@Test
	void aConflictingBookingShowsAnErrorInsteadOfSaving() throws Exception {
		Room room = room("Seminar Room 12");
		bookingService.book(new BookingRequest("Ada Lovelace", "ada@campus.edu", room.getId(), NEXT_WEEK,
				LocalTime.of(9, 0), LocalTime.of(10, 0), BookerRole.STUDENT));

		mvc.perform(post("/bookings")
						.param("bookerName", "Grace Hopper")
						.param("bookerEmail", "grace@campus.edu")
						.param("roomId", room.getId().toString())
						.param("date", NEXT_WEEK.toString())
						.param("startTime", "09:30")
						.param("endTime", "10:30")
						.param("role", "STUDENT"))
				.andExpect(status().isOk())
				.andExpect(view().name("bookings/index"))
				.andExpect(content().string(containsString("already booked")));

		assertThat(bookings.findForDate(NEXT_WEEK)).hasSize(1);
	}

	@Test
	void anInvalidFormIsShownAgainWithFieldErrors() throws Exception {
		Room room = room("Seminar Room 12");

		mvc.perform(post("/bookings")
						.param("bookerName", "")
						.param("bookerEmail", "not-an-email")
						.param("roomId", room.getId().toString())
						.param("date", NEXT_WEEK.toString())
						.param("startTime", "09:00")
						.param("endTime", "10:00")
						.param("role", "STUDENT"))
				.andExpect(status().isOk())
				.andExpect(view().name("bookings/index"))
				.andExpect(content().string(containsString("Please enter your name")))
				.andExpect(content().string(containsString("valid email address")));

		assertThat(bookings.findForDate(NEXT_WEEK)).isEmpty();
	}

	@Test
	void cancellingABookingRedirectsToTheDay() throws Exception {
		Room room = room("Seminar Room 12");
		Booking booking = bookingService.book(new BookingRequest("Ada Lovelace", "ada@campus.edu", room.getId(),
				NEXT_WEEK, LocalTime.of(9, 0), LocalTime.of(10, 0), BookerRole.STUDENT));

		mvc.perform(post("/bookings/{id}/cancel", booking.getId()))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/bookings?date=" + NEXT_WEEK));

		assertThat(bookings.findForDate(NEXT_WEEK)).isEmpty();
	}

	private Room room(String name) {
		return rooms.findAll().stream()
				.filter(room -> room.getName().equals(name))
				.findFirst()
				.orElseThrow(() -> new AssertionError("Seed room not found: " + name));
	}

}
