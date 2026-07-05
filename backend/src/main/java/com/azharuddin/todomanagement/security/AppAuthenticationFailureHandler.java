package com.azharuddin.todomanagement.security;

import com.azharuddin.todomanagement.common.exception.ProblemDetailSupport;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

@Component // registers this class as a Spring-managed bean, discovered via classpath component scan
@RequiredArgsConstructor // lombok: generates a constructor for all `final` fields below, for constructor injection
public class AppAuthenticationFailureHandler implements AuthenticationFailureHandler {

    private final ObjectMapper objectMapper;

    @Override // implements AuthenticationFailureHandler's contract method
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException exception) throws IOException {
        ProblemDetailSupport.write(response, objectMapper, HttpStatus.UNAUTHORIZED, "Invalid username or password");
    }
}
