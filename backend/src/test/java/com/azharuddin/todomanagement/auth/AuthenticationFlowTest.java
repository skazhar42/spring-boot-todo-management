package com.azharuddin.todomanagement.auth;

import static org.hamcrest.Matchers.equalTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.azharuddin.todomanagement.support.AbstractIntegrationTest;
import com.azharuddin.todomanagement.support.AuthTestSupport;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

class AuthenticationFlowTest extends AbstractIntegrationTest {

    @Autowired // injects the MockMvc bean wired up by @AutoConfigureMockMvc on the base class
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test // marks this method as a JUnit 5 test case
    void registerLoginMeAndLogout() throws Exception {
        Cookie[] csrfCookies = AuthTestSupport.primeCsrfCookie(mockMvc);
        String registerBody = objectMapper.writeValueAsString(
                new RegisterPayload("alice", "alice@example.com", "password123"));

        AuthTestSupport.postWithCsrf(mockMvc, "/api/auth/register", csrfCookies, registerBody)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username", equalTo("alice")));

        Cookie[] sessionCookies = AuthTestSupport.login(mockMvc, "alice", "password123");
        Cookie sessionCookie = AuthTestSupport.find(sessionCookies, "SESSION");

        mockMvc.perform(get("/api/auth/me").cookie(sessionCookie))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username", equalTo("alice")))
                .andExpect(jsonPath("$.role", equalTo("USER")));

        AuthTestSupport.postWithCsrf(mockMvc, "/api/auth/logout", sessionCookies, "")
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/auth/me").cookie(sessionCookie))
                .andExpect(status().isUnauthorized());
    }

    private record RegisterPayload(String username, String email, String password) {
    }
}
