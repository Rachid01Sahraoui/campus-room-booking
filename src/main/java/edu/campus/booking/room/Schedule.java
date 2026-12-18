package edu.campus.booking.room;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
record Schedule(Rooms rooms) {
    @GetMapping("/")
    String index(Model model) {
        model.addAttribute("rooms", rooms.findAll());
        return "schedule";
    }
}
