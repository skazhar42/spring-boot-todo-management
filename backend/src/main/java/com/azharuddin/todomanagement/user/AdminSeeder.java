package com.azharuddin.todomanagement.user;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Seeds a single ADMIN account on startup so the app has an admin identity to log in
 * with, since there is no self-service registration path to the ADMIN role.
 */
@Component // registers this class as a Spring-managed bean, discovered via classpath component scan
@RequiredArgsConstructor // lombok: generates a constructor for all `final` fields below, for constructor injection
@Slf4j // lombok: generates a static `log` field (SLF4J logger) for this class
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username}") // injects this property from application.yml/env at bean creation
    private String adminUsername;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Override // CommandLineRunner: Spring Boot invokes this once, right after the app context starts
    @Transactional // wraps this method in a single read-write DB transaction, committed/rolled back as one unit
    public void run(String... args) {
        if (userRepository.existsByUsername(adminUsername)) {
            log.info("Admin account '{}' already exists, skipping seed", adminUsername);
            return;
        }

        User admin = User.builder()
                .username(adminUsername)
                .email(adminEmail)
                .passwordHash(passwordEncoder.encode(adminPassword))
                .role(Role.ADMIN)
                .build();

        userRepository.save(admin);
        log.info("Seeded admin account '{}'", adminUsername);
    }
}
