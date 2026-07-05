package com.azharuddin.todomanagement.todo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.azharuddin.todomanagement.support.AbstractIntegrationTest;
import com.azharuddin.todomanagement.support.AuthTestSupport;
import com.azharuddin.todomanagement.support.TestUsers;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

class TodoOwnershipTest extends AbstractIntegrationTest {

    @Autowired // injects the MockMvc bean wired up by @AutoConfigureMockMvc on the base class
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private TestUsers testUsers;

    @Test // marks this method as a JUnit 5 test case
    void usersOnlySeeTheirOwnTodosWhileAdminSeesAll() throws Exception {
        testUsers.createUser("carol");
        testUsers.createUser("dave");
        testUsers.createAdmin("root");

        Cookie[] carolSession = AuthTestSupport.login(mockMvc, "carol", TestUsers.RAW_PASSWORD);
        Cookie[] daveSession = AuthTestSupport.login(mockMvc, "dave", TestUsers.RAW_PASSWORD);
        Cookie[] adminSession = AuthTestSupport.login(mockMvc, "root", TestUsers.RAW_PASSWORD);

        AuthTestSupport.postWithCsrf(mockMvc, "/api/todos", carolSession,
                        objectMapper.writeValueAsString(new CreatePayload("Carol's todo")))
                .andExpect(status().isCreated());

        AuthTestSupport.postWithCsrf(mockMvc, "/api/todos", daveSession,
                        objectMapper.writeValueAsString(new CreatePayload("Dave's todo")))
                .andExpect(status().isCreated());

        String carolTitles = mockMvc.perform(get("/api/todos").cookie(carolSession))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        assertThat(carolTitles).contains("Carol's todo").doesNotContain("Dave's todo");

        String daveTitles = mockMvc.perform(get("/api/todos").cookie(daveSession))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        assertThat(daveTitles).contains("Dave's todo").doesNotContain("Carol's todo");

        String adminTitles = mockMvc.perform(get("/api/todos").cookie(adminSession))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        assertThat(adminTitles).contains("Carol's todo").contains("Dave's todo");
    }

    private record CreatePayload(String title) {
    }
}
