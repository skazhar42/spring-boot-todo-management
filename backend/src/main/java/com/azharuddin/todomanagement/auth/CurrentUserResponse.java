package com.azharuddin.todomanagement.auth;

import com.azharuddin.todomanagement.security.AppUserDetails;
import java.util.UUID;

public record CurrentUserResponse(UUID id, String username, String role) {

    public static CurrentUserResponse from(AppUserDetails principal) {
        return new CurrentUserResponse(principal.getId(), principal.getUsername(), principal.getRole());
    }
}
