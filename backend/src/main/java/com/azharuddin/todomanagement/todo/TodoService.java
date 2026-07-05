package com.azharuddin.todomanagement.todo;

import com.azharuddin.todomanagement.security.AppUserDetails;
import com.azharuddin.todomanagement.todo.dto.CreateTodoRequest;
import com.azharuddin.todomanagement.todo.dto.TodoResponse;
import com.azharuddin.todomanagement.user.Role;
import com.azharuddin.todomanagement.user.User;
import com.azharuddin.todomanagement.user.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service // registers this class as a Spring-managed bean in the service layer
@RequiredArgsConstructor // lombok: generates a constructor for all `final` fields below, for constructor injection
public class TodoService {

    private final TodoRepository todoRepository;
    private final UserRepository userRepository;

    @Transactional // wraps this method in a single read-write DB transaction, committed/rolled back as one unit
    public TodoResponse create(CreateTodoRequest request, AppUserDetails principal) {
        User owner = userRepository.getReferenceById(principal.getId());

        Todo todo = Todo.builder()
                .title(request.title())
                .description(request.description())
                .owner(owner)
                .build();

        Todo saved = todoRepository.save(todo);
        return TodoResponse.from(saved);
    }

    @Transactional(readOnly = true) // hints Hibernate to skip dirty-checking/flush since this only reads
    public List<TodoResponse> listForCurrentUser(AppUserDetails principal) {
        List<Todo> todos = Role.ADMIN.name().equals(principal.getRole())
                ? todoRepository.findAll()
                : todoRepository.findAllByOwnerId(principal.getId());

        return todos.stream().map(TodoResponse::from).toList();
    }
}
