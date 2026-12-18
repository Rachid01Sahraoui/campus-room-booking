package edu.campus.booking.room;

import java.time.*;
import java.util.stream.IntStream;

import edu.campus.booking.booking.*;
import edu.campus.booking.user.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
record Schedule(Rooms rooms, Clock clock, Bookings bookings) {
    @GetMapping({"/", "/schedule"})
    String index(Model model, @ModelAttribute("viewer") User viewer,
                 @RequestParam(required=false) LocalDate date,
                 @RequestParam(required=false) Long room,
                 @RequestParam(required=false) Integer capacity,
                 @RequestParam(required=false) LocalTime start) {
        var now = LocalDateTime.now(clock);
        var dates = now.toLocalDate().datesUntil(now.toLocalDate().plusDays(Slots.HORIZON + 1))
            .filter(d -> Slots.open(d, now)).toList();
        var day = date != null ? date : dates.stream()
            .filter(d -> d.atTime(Slots.CLOSE.minusMinutes(30)).isAfter(now)).findFirst().orElseThrow();
        if (!dates.contains(day)) throw invalid();
        var all = rooms.findAll();
        if (capacity != null && capacity < 1)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Minimum seats must be positive.");
        if (room != null && all.stream().noneMatch(r -> r.getId().equals(room))) throw invalid();
        var visible = all.stream().filter(r -> room == null || r.getId().equals(room))
            .filter(r -> capacity == null || r.getCapacity() >= capacity).toList();
        model.addAttribute("minimum", capacity);
        model.addAttribute("catalogue", all);
        model.addAttribute("rooms", visible);
        model.addAttribute("selected", room);
        model.addAttribute("dates", dates);
        model.addAttribute("day", day);
        model.addAttribute("now", now);
        model.addAttribute("times", Slots.times());
        var active = bookings.active(day);
        model.addAttribute("occupied", active);
        var taken = new java.util.HashMap<Long, java.util.Set<LocalTime>>();
        for (var r : all) taken.put(r.getId(), new java.util.HashSet<>());
        for (var b : active)
            for (var t : Slots.times())
                if (b.overlaps(b.getRoom().getId(), t, t.plusMinutes(30)))
                    taken.get(b.getRoom().getId()).add(t);
        model.addAttribute("taken", taken);
        if (start != null) {
            if (room == null || visible.isEmpty() || (visible.getFirst().isRestricted() && !viewer.staff())) throw invalid();
            var ends = IntStream.rangeClosed(1, 8).mapToObj(i -> start.plusMinutes(i * 30L))
                .filter(end -> Slots.valid(day, start, end, now))
                .filter(end -> active.stream().noneMatch(b -> b.overlaps(room, start, end))).toList();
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
