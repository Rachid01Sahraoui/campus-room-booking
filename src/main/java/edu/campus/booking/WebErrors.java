package edu.campus.booking;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@ControllerAdvice
class WebErrors {
    @ExceptionHandler(ResponseStatusException.class)
    String explain(ResponseStatusException error, HttpServletResponse response, Model model) {
        response.setStatus(error.getStatusCode().value());
        model.addAttribute("reason", error.getReason());
        return "refused";
    }
}
