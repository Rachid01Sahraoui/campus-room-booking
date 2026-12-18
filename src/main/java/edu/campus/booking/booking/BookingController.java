package edu.campus.booking.booking;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.campus.booking.room.RoomRepository;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/bookings")
public class BookingController {

	private static final String VIEW = "bookings/index";

	private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm");

	private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("EEE d MMM yyyy", Locale.ENGLISH);

	private final BookingService bookingService;

	private final RoomRepository rooms;

	public BookingController(BookingService bookingService, RoomRepository rooms) {
		this.bookingService = bookingService;
		this.rooms = rooms;
	}

	@GetMapping
	public String show(@RequestParam(name = "date", required = false)
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date, Model model) {
		populate(model, date != null ? date : LocalDate.now());
		return VIEW;
	}

	@PostMapping
	public String book(@Valid @ModelAttribute("request") BookingRequest request, BindingResult errors,
			Model model, RedirectAttributes redirectAttributes) {
		if (errors.hasErrors()) {
			populate(model, dayOrToday(request.getDate()));
			return VIEW;
		}
		try {
			Booking booking = bookingService.book(request);
			redirectAttributes.addFlashAttribute("successMessage", successMessage(booking));
			return "redirect:/bookings?date=" + booking.getBookingDate();
		}
		catch (BookingRejectedException rejected) {
			errors.reject("booking.rejected", rejected.getMessage());
			populate(model, dayOrToday(request.getDate()));
			return VIEW;
		}
	}

	@PostMapping("/{id}/cancel")
	public String cancel(@PathVariable long id, RedirectAttributes redirectAttributes) {
		LocalDate date = bookingService.cancel(id);
		redirectAttributes.addFlashAttribute("successMessage", "Your booking has been cancelled.");
		return "redirect:/bookings?date=" + date;
	}

	/**
	 * Safety net for a booking that disappears between the page being rendered and
	 * its cancellation being submitted.
	 */
	@ExceptionHandler(BookingRejectedException.class)
	public String bookingRejected(BookingRejectedException rejected, RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("errorMessage", rejected.getMessage());
		return "redirect:/bookings";
	}

	private void populate(Model model, LocalDate day) {
		model.addAttribute("date", day);
		model.addAttribute("rooms", rooms.findAll(Sort.by("name")));
		model.addAttribute("bookings", bookingService.bookingsOn(day));
		model.addAttribute("roles", BookerRole.values());
		if (!model.containsAttribute("request")) {
			BookingRequest request = new BookingRequest();
			request.setDate(day);
			model.addAttribute("request", request);
		}
	}

	private static LocalDate dayOrToday(LocalDate date) {
		return date != null ? date : LocalDate.now();
	}

	private static String successMessage(Booking booking) {
		return "Booked " + booking.getRoom().getName() + " on " + DAY.format(booking.getBookingDate())
				+ " from " + TIME.format(booking.getStartTime()) + " to " + TIME.format(booking.getEndTime())
				+ ". See you there, " + booking.getBookerName() + ".";
	}

}
