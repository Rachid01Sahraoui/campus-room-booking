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
class BookingTests {
    @Autowired MockMvc mvc;

    private org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder request(int room, String from, String to) {
        return post("/bookings").param("room", ""+room).param("date","2027-01-05")
            .param("start",from).param("end",to);
    }

    @Test void serverEnforcesRulesAndShowsOnlyName() throws Exception {
        mvc.perform(request(4,"10:00","12:00").param("role","STAFF")).andExpect(status().isForbidden());
        mvc.perform(request(1,"10:15","12:00")).andExpect(status().isBadRequest());
        mvc.perform(request(1,"10:00","14:30")).andExpect(status().isBadRequest());
        mvc.perform(request(1,"10:00","12:00").param("owner","3")).andExpect(status().is3xxRedirection());
        mvc.perform(request(1,"11:30","12:30")).andExpect(status().isConflict());
        mvc.perform(request(1,"12:00","13:00")).andExpect(status().is3xxRedirection());
        mvc.perform(request(2,"10:00","12:00")).andExpect(status().is3xxRedirection());
        mvc.perform(get("/schedule").param("date","2027-01-05"))
            .andExpect(content().string(containsString("Lina · 10:00–12:00")))
            .andExpect(xpath("//section[h2='Atlas']//span[@class='busy']").nodeCount(6))
            .andExpect(xpath("//section[h2='Atlas']//a[text()='10:00']").doesNotExist())
            .andExpect(xpath("//section[h2='Atlas']//a[text()='13:00']").exists())
            .andExpect(content().string(not(containsString("@example.com"))));
        var session = new MockHttpSession();
        mvc.perform(post("/identity").session(session).param("id","3"));
        mvc.perform(request(4,"10:00","12:00").session(session)).andExpect(status().is3xxRedirection());
    }

    @Test void oneWinnerForTwoSimultaneousRequests() throws Exception {
        var gate = new java.util.concurrent.CyclicBarrier(2);
        java.util.concurrent.Callable<Integer> task = () -> {
            gate.await(5, java.util.concurrent.TimeUnit.SECONDS);
            return mvc.perform(request(3,"14:00","15:00")).andReturn().getResponse().getStatus();
        };
        try (var pool = java.util.concurrent.Executors.newFixedThreadPool(2)) {
            var a = pool.submit(task);
            var b = pool.submit(task);
            org.assertj.core.api.Assertions.assertThat(java.util.List.of(a.get(), b.get()))
                .containsExactlyInAnyOrder(302, 409);
        }
    }
}
