package edu.campus.booking.booking;

import java.time.*;
import edu.campus.booking.user.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
record BookingController(BookingService service, Bookings bookings, Clock clock) {
    @PostMapping("/bookings")
    String reserve(@ModelAttribute("viewer") User user, @RequestParam long room,
                   @RequestParam LocalDate date, @RequestParam LocalTime start,
                   @RequestParam LocalTime end, RedirectAttributes redirect) {
        service.reserve(user, room, date, start, end);
        redirect.addFlashAttribute("notice", "Room booked for " + date + " · " + start + "–" + end);
        return "redirect:/schedule?date=" + date;
    }

    @GetMapping("/my-bookings")
    String history(@ModelAttribute("viewer") User user, org.springframework.ui.Model model) {
        model.addAttribute("now", LocalDateTime.now(clock));
        model.addAttribute("history", bookings.findByOwnerIdOrderByDayOfUseDescStartsDesc(user.id()));
        return "history";
    }

    @PostMapping("/bookings/{id}/cancel")
    String cancel(@PathVariable long id, @ModelAttribute("viewer") User user,
                  @RequestParam(defaultValue="false") boolean confirm, RedirectAttributes redirect) {
        service.cancel(user, id, confirm);
        redirect.addFlashAttribute("notice", "Booking cancelled. The slot is available again.");
        return "redirect:/my-bookings";
    }
}
