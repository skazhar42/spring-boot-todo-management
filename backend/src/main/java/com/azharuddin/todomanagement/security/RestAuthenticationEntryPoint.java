package com.azharuddin.todomanagement.security;

import com.azharuddin.todomanagement.common.exception.ProblemDetailSupport;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

/**
 * Returns a JSON 401 instead of Spring Security's default redirect-to-login behavior,
 * since this API is consumed by a JSON-speaking SPA, not a server-rendered login page.
 */
@Component // registers this class as a Spring-managed bean, discovered via classpath component scan
@RequiredArgsConstructor // lombok: generates a constructor for all `final` fields below, for constructor injection
public class RestAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper;

    @Override // AuthenticationEntryPoint: invoked when an unauthenticated user hits a protected endpoint
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException {
        ProblemDetailSupport.write(response, objectMapper, HttpStatus.UNAUTHORIZED, "Authentication is required");
    }
}
