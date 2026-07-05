package com.azharuddin.todomanagement.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Spring Security's cookie-based CSRF repository lazily generates the token, only
 * writing the cookie once something reads {@link CsrfToken#getToken()} (normally a
 * server-rendered form field). This API has no server-rendered forms, so this filter
 * forces resolution on every request to ensure the XSRF-TOKEN cookie is always set for
 * the SPA to read.
 */
public class CsrfCookieFilter extends OncePerRequestFilter {

    @Override // OncePerRequestFilter: guarantees this runs exactly once per request in the filter chain
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        CsrfToken csrfToken = (CsrfToken) request.getAttribute(CsrfToken.class.getName());
        if (csrfToken != null) {
            csrfToken.getToken();
        }
        filterChain.doFilter(request, response);
    }
}
