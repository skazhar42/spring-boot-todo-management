package com.azharuddin.todomanagement.todo.dto;

import com.azharuddin.todomanagement.todo.Todo;
import java.time.Instant;
import java.util.UUID;

public record TodoResponse(
        UUID id,
        String title,
        String description,
        boolean completed,
        UUID ownerId,
        String ownerUsername,
        Instant createdAt) {

    public static TodoResponse from(Todo todo) {
        return new TodoResponse(
                todo.getId(),
                todo.getTitle(),
                todo.getDescription(),
                todo.isCompleted(),
                todo.getOwner().getId(),
                todo.getOwner().getUsername(),
                todo.getCreatedAt());
    }
}
