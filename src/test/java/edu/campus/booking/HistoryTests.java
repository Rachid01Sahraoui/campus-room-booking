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
class HistoryTests {
    @Autowired MockMvc mvc;

    @Test void historyFollowsCurrentIdentityOnly() throws Exception {
        var session = new MockHttpSession();
        mvc.perform(post("/bookings").session(session).param("room","1").param("date","2027-01-06")
                .param("start","11:00").param("end","12:00")).andExpect(status().is3xxRedirection());
        mvc.perform(get("/my-bookings").session(session))
            .andExpect(status().isOk()).andExpect(content().string(containsString("2027-01-06")))
            .andExpect(content().string(containsString("Upcoming")));
        mvc.perform(post("/identity").session(session).param("id","2"));
        mvc.perform(get("/my-bookings").session(session).param("ownerId","1"))
            .andExpect(status().isOk()).andExpect(content().string(not(containsString("2027-01-06"))));
    }
}
