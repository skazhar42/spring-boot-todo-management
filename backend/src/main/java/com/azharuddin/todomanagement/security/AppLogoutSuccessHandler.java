package com.azharuddin.todomanagement.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.stereotype.Component;

@Component // registers this class as a Spring-managed bean, discovered via classpath component scan
public class AppLogoutSuccessHandler implements LogoutSuccessHandler {

    @Override // implements LogoutSuccessHandler's contract method
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}
