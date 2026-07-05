package com.azharuddin.todomanagement.support;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.Cookie;
import java.util.Arrays;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;

/**
 * Drives the real cookie-based CSRF handshake (fetch cookie -> echo header) that the
 * SPA performs, since this API deliberately keeps CSRF protection enabled even for
 * login/register.
 */
public final class AuthTestSupport {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private AuthTestSupport() {
    }

    public static Cookie[] primeCsrfCookie(MockMvc mockMvc) throws Exception {
        MvcResult result = mockMvc.perform(get("/actuator/health")).andReturn();
        return result.getResponse().getCookies();
    }

    public static Cookie[] login(MockMvc mockMvc, String username, String password) throws Exception {
        Cookie[] csrfCookies = primeCsrfCookie(mockMvc);
        Cookie xsrfCookie = find(csrfCookies, "XSRF-TOKEN");

        String body = OBJECT_MAPPER.writeValueAsString(new LoginPayload(username, password));

        MvcResult result = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body)
                        .cookie(csrfCookies)
                        .header("X-XSRF-TOKEN", xsrfCookie.getValue()))
                .andReturn();

        Cookie[] sessionCookies = result.getResponse().getCookies();
        return merge(csrfCookies, sessionCookies);
    }

    /**
     * Performs an authenticated, CSRF-valid POST using cookies obtained from {@link #login}.
     */
    public static ResultActions postWithCsrf(MockMvc mockMvc, String url, Cookie[] sessionCookies, String jsonBody)
            throws Exception {
        Cookie xsrf = find(sessionCookies, "XSRF-TOKEN");
        return mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonBody)
                .cookie(sessionCookies)
                .header("X-XSRF-TOKEN", xsrf.getValue()));
    }

    public static Cookie find(Cookie[] cookies, String name) {
        return Arrays.stream(cookies)
                .filter(cookie -> cookie.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Cookie not found: " + name));
    }

    private static Cookie[] merge(Cookie[] first, Cookie[] second) {
        return java.util.stream.Stream.concat(Arrays.stream(first), Arrays.stream(second))
                .collect(java.util.LinkedHashMap<String, Cookie>::new,
                        (map, cookie) -> map.put(cookie.getName(), cookie),
                        java.util.LinkedHashMap::putAll)
                .values()
                .toArray(new Cookie[0]);
    }

    private record LoginPayload(String username, String password) {
    }
}
