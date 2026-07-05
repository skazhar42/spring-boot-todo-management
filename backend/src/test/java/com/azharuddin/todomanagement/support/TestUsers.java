package com.azharuddin.todomanagement.support;

import com.azharuddin.todomanagement.user.Role;
import com.azharuddin.todomanagement.user.User;
import com.azharuddin.todomanagement.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component // registers this class as a Spring-managed bean so tests can @Autowired it
@RequiredArgsConstructor // lombok: generates a constructor for all `final` fields below, for constructor injection
public class TestUsers {

    public static final String RAW_PASSWORD = "password123";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User createUser(String username) {
        return create(username, Role.USER);
    }

    public User createAdmin(String username) {
        return create(username, Role.ADMIN);
    }

    private User create(String username, Role role) {
        User user = User.builder()
                .username(username)
                .email(username + "@example.com")
                .passwordHash(passwordEncoder.encode(RAW_PASSWORD))
                .role(role)
                .build();
        return userRepository.save(user);
    }
}
