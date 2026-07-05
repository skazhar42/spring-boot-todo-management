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

@RestController // web layer bean which tells spring mvc dispatcher to inspect for request-mapping methods
@RequestMapping("/api/todos") // base path prefixed to every handler method's mapping in this class
@RequiredArgsConstructor // lombok: generates a constructor for all `final` fields below, for constructor injection
public class TodoController {

    private final TodoService todoService;

    @PostMapping // maps HTTP POST on the class-level base path to this method
    public ResponseEntity<TodoResponse> create(
            // @Valid triggers bean-validation on the request body; @RequestBody deserializes the JSON payload into it
            @Valid @RequestBody CreateTodoRequest request,
            // resolves to SecurityContextHolder's authentication principal, injected into the method parameter
            @AuthenticationPrincipal AppUserDetails principal) {
        TodoResponse response = todoService.create(request, principal);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping // maps HTTP GET on the class-level base path to this method
    public List<TodoResponse> list(@AuthenticationPrincipal AppUserDetails principal) {
        return todoService.listForCurrentUser(principal);
    }
}
