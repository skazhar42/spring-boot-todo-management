package com.azharuddin.todomanagement.user.dto;

import com.azharuddin.todomanagement.user.User;
import java.util.UUID;

public record UserResponse(UUID id, String username, String email, String role) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getRole().name());
    }
}
