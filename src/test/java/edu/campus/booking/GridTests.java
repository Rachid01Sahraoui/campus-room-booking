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
class GridTests {
    @Autowired MockMvc mvc;

    @Test void gridAndClosingTime() throws Exception {
        mvc.perform(get("/schedule").param("date","2027-01-04").param("room","1").param("start","19:30"))
            .andExpect(status().isOk()).andExpect(xpath("//select[@name='end']/option").nodeCount(1))
            .andExpect(xpath("//select[@name='end']/option").string("20:00"))
            .andExpect(xpath("//section[@class='room']").nodeCount(1));
        mvc.perform(get("/schedule").param("date","2027-01-10")).andExpect(status().isBadRequest());
        mvc.perform(get("/schedule").param("room","999")).andExpect(status().isBadRequest());
    }
}
