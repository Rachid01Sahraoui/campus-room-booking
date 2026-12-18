package edu.campus.booking.user;

import java.util.List;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
@ControllerAdvice
public class Identity {
    private final List<User> users = List.of(
        new User(1, "Lina", "lina@example.com", User.Role.STUDENT),
        new User(2, "Adam", "adam@example.com", User.Role.STUDENT),
        new User(3, "Ines", "ines@example.com", User.Role.STAFF),
        new User(4, "Sami", "sami@example.com", User.Role.STAFF)
    );

    @ModelAttribute("people")
    public List<User> people() { return users; }

    @ModelAttribute("viewer")
    public User current(HttpSession session) {
        return session.getAttribute("active") instanceof User user ? user : users.getFirst();
    }

    @PostMapping("/identity")
    public String switchUser(@RequestParam int id, HttpSession session) {
        var user = users.stream().filter(u -> u.id() == id).findFirst()
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST));
        session.setAttribute("active", user);
        return "redirect:/";
    }
}
