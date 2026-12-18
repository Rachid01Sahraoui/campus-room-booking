package edu.campus.booking;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.mock.web.MockHttpSession;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@org.springframework.context.annotation.Import(FixedCampus.class)
class CancellationTests {
    @Autowired MockMvc mvc;

    @Autowired edu.campus.booking.booking.Bookings bookings;

    @Test void confirmedOwnerCancellationReleasesSlot() throws Exception {
        var owner = new MockHttpSession();
        var other = new MockHttpSession();
        var day = java.time.LocalDate.of(2027, 1, 7);
        mvc.perform(post("/bookings").session(owner).param("room","2")
                .param("date",day.toString()).param("start","12:30").param("end","13:30"))
            .andExpect(status().is3xxRedirection());
        long id = bookings.active(day).getFirst().getId();
        String url = "/bookings/" + id + "/cancel";
        mvc.perform(post(url).session(owner)).andExpect(status().isBadRequest());
        mvc.perform(post("/identity").session(other).param("id","3"));
        mvc.perform(post(url).session(other).param("confirm","true")).andExpect(status().isForbidden());
        mvc.perform(post(url).session(owner).param("confirm","true")).andExpect(status().is3xxRedirection());
        mvc.perform(post(url).session(owner).param("confirm","true")).andExpect(status().isConflict());
        mvc.perform(get("/my-bookings").session(owner)).andExpect(content().string(containsString("CANCELLED")))
            .andExpect(content().string(containsString("Cancelled 2027-01-04 10:00")));
        mvc.perform(get("/schedule").param("date",day.toString()))
            .andExpect(content().string(not(containsString("Lina · 12:30"))));
        mvc.perform(post("/bookings").session(other).param("room","2").param("date",day.toString())
            .param("start","12:30").param("end","13:30")).andExpect(status().is3xxRedirection());
    }
}
