package com.azharuddin.todomanagement.support;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * Containers are started once in a static initializer and never stopped explicitly
 * (Testcontainers' Ryuk reaper cleans them up when the JVM exits) — the "singleton
 * container" pattern. Using per-class {@code @Container} lifecycle here would restart
 * containers between subclasses, which Spring's test context cache does not detect,
 * leading it to reuse a cached ApplicationContext wired to a stale, already-stopped
 * container's port.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK) // boots the full Spring context for the test
@AutoConfigureMockMvc // wires up an injectable MockMvc against that context, including the security filter chain
public abstract class AbstractIntegrationTest {

    static final PostgreSQLContainer<?> POSTGRES;
    static final GenericContainer<?> REDIS;

    static {
        POSTGRES = new PostgreSQLContainer<>(DockerImageName.parse("postgres:16-alpine"));
        POSTGRES.start();

        REDIS = new GenericContainer<>(DockerImageName.parse("redis:7-alpine")).withExposedPorts(6379);
        REDIS.start();
    }

    @DynamicPropertySource // registers property values resolved at runtime (container ports aren't known until started)
    static void registerProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
        registry.add("spring.data.redis.host", REDIS::getHost);
        registry.add("spring.data.redis.port", () -> REDIS.getMappedPort(6379));
    }
}
