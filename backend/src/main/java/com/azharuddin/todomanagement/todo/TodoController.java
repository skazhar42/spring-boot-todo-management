package com.azharuddin.todomanagement.todo;

import com.azharuddin.todomanagement.security.AppUserDetails;
import com.azharuddin.todomanagement.todo.dto.CreateTodoRequest;
import com.azharuddin.todomanagement.todo.dto.TodoResponse;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @PostMapping
    public ResponseEntity<TodoResponse> create(
            @Valid @RequestBody CreateTodoRequest request, @AuthenticationPrincipal AppUserDetails principal) {
        TodoResponse response = todoService.create(request, principal);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<TodoResponse> list(@AuthenticationPrincipal AppUserDetails principal) {
        return todoService.listForCurrentUser(principal);
    }
}
