package com.azharuddin.todomanagement.common.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;

/**
 * Writes {@link ProblemDetail} JSON directly to the response for failures that occur
 * inside the security filter chain, before Spring MVC's {@code @RestControllerAdvice}
 * machinery is reachable.
 */
public final class ProblemDetailSupport {

    private ProblemDetailSupport() {
    }

    public static void write(HttpServletResponse response, ObjectMapper objectMapper, HttpStatus status, String detail)
            throws IOException {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(status, detail);
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);
        objectMapper.writeValue(response.getWriter(), problemDetail);
    }
}
