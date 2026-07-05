package com.azharuddin.todomanagement.user;

import com.azharuddin.todomanagement.common.exception.DuplicateResourceException;
import com.azharuddin.todomanagement.user.dto.RegisterRequest;
import com.azharuddin.todomanagement.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service // registers this class as a Spring-managed bean in the service layer
@RequiredArgsConstructor // lombok: generates a constructor for all `final` fields below, for constructor injection
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional // wraps this method in a single read-write DB transaction, committed/rolled back as one unit
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new DuplicateResourceException("Username is already taken: " + request.username());
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email is already registered: " + request.email());
        }

        User user = User.builder()
                .username(request.username())
                .email(request.email())
                .passwordHash(passwordEncoder.encode(request.password()))
                .role(Role.USER)
                .build();

        return UserResponse.from(userRepository.save(user));
    }
}
