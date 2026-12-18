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
class CapacityTests {
    @Autowired MockMvc mvc;

    @Test void inclusiveThresholdAndCombinedFilters() throws Exception {
        mvc.perform(get("/schedule").param("capacity","12").param("date","2027-01-06"))
            .andExpect(status().isOk()).andExpect(xpath("//section[@class='room']").nodeCount(3))
            .andExpect(xpath("//section[@class='room']/h2[text()='Atlas']").exists());
        mvc.perform(get("/schedule").param("capacity","13").param("room","1"))
            .andExpect(content().string(containsString("No rooms available")));
    }

    @Test void optionalAndPositive() throws Exception {
        mvc.perform(get("/schedule").param("capacity","0")).andExpect(status().isBadRequest());
        mvc.perform(get("/schedule").param("capacity","")).andExpect(xpath("//section[@class='room']").nodeCount(4));
    }
}
