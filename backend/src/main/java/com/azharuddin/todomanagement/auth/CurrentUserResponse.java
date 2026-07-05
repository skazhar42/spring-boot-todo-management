package com.azharuddin.todomanagement.auth;

import java.util.UUID;

import com.azharuddin.todomanagement.security.AppUserDetails;

public record CurrentUserResponse(UUID id, String username, String role) { // class for immutable DTO

    public static CurrentUserResponse from(AppUserDetails principal) {
        return new CurrentUserResponse(principal.getId(), principal.getUsername(), principal.getRole());
    }
}
