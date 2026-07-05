package com.azharuddin.todomanagement.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank @Size(min = 3, max = 50) String username, // @NotBlank: not null/empty/whitespace; @Size: length bounds
        @NotBlank @Email String email, // @Email checks the value looks like a valid email address
        @NotBlank @Size(min = 8, max = 100) String password) {
}
