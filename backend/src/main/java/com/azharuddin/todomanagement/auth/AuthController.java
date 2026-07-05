package com.azharuddin.todomanagement.auth;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.azharuddin.todomanagement.security.AppUserDetails;

@RestController // web layer bean which tells spring mvc dispatcher to inspect for request-mapping methods
@RequestMapping("/api/auth") // base path prefixed to every handler method's mapping in this class
public class AuthController {

    @GetMapping("/me") // maps HTTP GET /api/auth/me to this method
    public CurrentUserResponse me(@AuthenticationPrincipal AppUserDetails principal) {
        return CurrentUserResponse.from(principal);
    }
}

// @AuthenticationPrincipal => Tells spring mvc to loop through its resolvers and find AuthenticationPrincipalArgumentResolver.
// AuthenticationPrincipalArgumentResolver.resolveArgument() returns the spring security's principal object as below.
// SecurityContextHolder.getContext().getAuthentication().getPrincipal() and injects it into the method parameter.
