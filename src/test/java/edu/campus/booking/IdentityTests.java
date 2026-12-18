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
class IdentityTests {
    @Autowired MockMvc mvc;

    @Test void identityIsSessionScoped() throws Exception {
        var session = new MockHttpSession();
        mvc.perform(get("/").session(session))
            .andExpect(content().string(containsString("View only")));
        mvc.perform(post("/identity").session(session).param("id","3"))
            .andExpect(status().is3xxRedirection());
        mvc.perform(post("/identity").session(session).param("id","99"))
            .andExpect(status().isBadRequest());
        mvc.perform(get("/").session(session))
            .andExpect(xpath("//option[@selected]").string("Ines · Staff"))
            .andExpect(content().string(not(containsString("View only"))));
        mvc.perform(get("/")).andExpect(content().string(containsString("View only")));
    }
}
