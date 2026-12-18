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
class CatalogueTests {
    @Autowired MockMvc mvc;

    @Test void showsDatabaseRoomsWithRestriction() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk())
            .andExpect(content().string(containsString("Atlas")))
            .andExpect(content().string(containsString("Library")))
            .andExpect(content().string(containsString("12 seats")))
            .andExpect(xpath("//*[@class='restricted']").nodeCount(1));
    }
}
