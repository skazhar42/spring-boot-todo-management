package com.azharuddin.todomanagement.security;

import com.azharuddin.todomanagement.common.exception.ProblemDetailSupport;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

/**
 * Registered directly on the security filter chain (not {@code @RestControllerAdvice}),
 * since {@link AccessDeniedException} thrown from {@code @PreAuthorize} at the AOP-proxy
 * layer does not reliably reach controller advice.
 */
@Component
@RequiredArgsConstructor
public class RestAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper;

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException)
            throws IOException {
        ProblemDetailSupport.write(response, objectMapper, HttpStatus.FORBIDDEN, "You do not have permission to perform this action");
    }
}
