package com.azharuddin.todomanagement.user;

import com.azharuddin.todomanagement.user.dto.RegisterRequest;
import com.azharuddin.todomanagement.user.dto.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // web layer bean which tells spring mvc dispatcher to inspect for request-mapping methods
@RequestMapping("/api/auth") // base path prefixed to every handler method's mapping in this class
@RequiredArgsConstructor // lombok: generates a constructor for all `final` fields below, for constructor injection
public class RegistrationController {

    private final UserService userService;

    @PostMapping("/register") // maps HTTP POST /api/auth/register to this method
    public ResponseEntity<UserResponse> register(
            // @Valid triggers bean-validation on the request body; @RequestBody deserializes the JSON payload into it
            @Valid @RequestBody RegisterRequest request) {
        UserResponse response = userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
