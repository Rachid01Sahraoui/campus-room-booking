package edu.campus.booking.room;

import java.time.*;
import java.util.stream.IntStream;

import edu.campus.booking.booking.Slots;
import edu.campus.booking.user.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
record Schedule(Rooms rooms, Clock clock) {
    @GetMapping({"/", "/schedule"})
    String index(Model model, @ModelAttribute("viewer") User viewer,
                 @RequestParam(required=false) LocalDate date,
                 @RequestParam(required=false) Long room,
                 @RequestParam(required=false) LocalTime start) {
        var now = LocalDateTime.now(clock);
        var dates = now.toLocalDate().datesUntil(now.toLocalDate().plusDays(Slots.HORIZON + 1))
            .filter(d -> Slots.open(d, now)).toList();
        var day = date != null ? date : dates.stream()
            .filter(d -> d.atTime(Slots.CLOSE.minusMinutes(30)).isAfter(now)).findFirst().orElseThrow();
        if (!dates.contains(day)) throw invalid();
        var all = rooms.findAll();
        var visible = all.stream().filter(r -> room == null || r.getId().equals(room)).toList();
        if (room != null && visible.isEmpty()) throw invalid();
        model.addAttribute("catalogue", all);
        model.addAttribute("rooms", visible);
        model.addAttribute("selected", room);
        model.addAttribute("dates", dates);
        model.addAttribute("day", day);
        model.addAttribute("now", now);
        model.addAttribute("times", Slots.times());
        if (start != null) {
            if (room == null || (visible.getFirst().isRestricted() && !viewer.staff())) throw invalid();
            var ends = IntStream.rangeClosed(1, 8).mapToObj(i -> start.plusMinutes(i * 30L))
                .filter(end -> Slots.valid(day, start, end, now)).toList();
            if (ends.isEmpty()) throw invalid();
            model.addAttribute("ends", ends);
            model.addAttribute("start", start);
            model.addAttribute("chosen", visible.getFirst());
        }
        return "schedule";
    }

    private ResponseStatusException invalid() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid schedule selection");
    }
}
