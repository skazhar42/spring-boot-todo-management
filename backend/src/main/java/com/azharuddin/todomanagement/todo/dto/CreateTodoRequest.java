package com.azharuddin.todomanagement.todo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTodoRequest(
        @NotBlank @Size(max = 200) String title, // @NotBlank rejects null/empty/whitespace-only; @Size caps length
        @Size(max = 1000) String description) {
}
