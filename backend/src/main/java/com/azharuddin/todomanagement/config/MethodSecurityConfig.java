package com.azharuddin.todomanagement.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@Configuration // marks this as a source of method level @Bean definitions for the Spring container
@EnableMethodSecurity(prePostEnabled = true) // turns on @PreAuthorize/@PostAuthorize method-level checks
public class MethodSecurityConfig {
}
