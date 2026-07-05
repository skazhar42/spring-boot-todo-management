package com.azharuddin.todomanagement.security;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.azharuddin.todomanagement.support.AbstractIntegrationTest;
import com.azharuddin.todomanagement.support.AuthTestSupport;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

class UnauthenticatedAccessTest extends AbstractIntegrationTest {

    @Autowired // injects the MockMvc bean wired up by @AutoConfigureMockMvc on the base class
    private MockMvc mockMvc;

    @Test // marks this method as a JUnit 5 test case
    void listTodosWithoutSessionIsRejected() throws Exception {
        mockMvc.perform(get("/api/todos")).andExpect(status().isUnauthorized());
    }

    @Test
    void createTodoWithoutSessionIsRejected() throws Exception {
        // Prime a valid CSRF token first so the 401 we assert on is genuinely the
        // authentication gate, not an incidental 403 from a missing CSRF token.
        Cookie[] csrfCookies = AuthTestSupport.primeCsrfCookie(mockMvc);
        Cookie xsrf = AuthTestSupport.find(csrfCookies, "XSRF-TOKEN");

        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"test\"}")
                        .cookie(csrfCookies)
                        .header("X-XSRF-TOKEN", xsrf.getValue()))
                .andExpect(status().isUnauthorized());
    }
}
