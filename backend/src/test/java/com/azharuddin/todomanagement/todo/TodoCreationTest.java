package com.azharuddin.todomanagement.todo;

import static org.hamcrest.Matchers.equalTo;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.azharuddin.todomanagement.support.AbstractIntegrationTest;
import com.azharuddin.todomanagement.support.AuthTestSupport;
import com.azharuddin.todomanagement.support.TestUsers;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

class TodoCreationTest extends AbstractIntegrationTest {

    @Autowired // injects the MockMvc bean wired up by @AutoConfigureMockMvc on the base class
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private TestUsers testUsers;

    @Test // marks this method as a JUnit 5 test case
    void createdTodoIsOwnedByTheAuthenticatedUser() throws Exception {
        testUsers.createUser("bob");
        Cookie[] sessionCookies = AuthTestSupport.login(mockMvc, "bob", TestUsers.RAW_PASSWORD);

        String body = objectMapper.writeValueAsString(new CreatePayload("Buy milk", "2%"));

        AuthTestSupport.postWithCsrf(mockMvc, "/api/todos", sessionCookies, body)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title", equalTo("Buy milk")))
                .andExpect(jsonPath("$.description", equalTo("2%")))
                .andExpect(jsonPath("$.completed", equalTo(false)))
                .andExpect(jsonPath("$.ownerUsername", equalTo("bob")));
    }

    private record CreatePayload(String title, String description) {
    }
}
