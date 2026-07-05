package com.azharuddin.todomanagement.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.session.data.redis.config.annotation.web.http.EnableRedisHttpSession;

@Configuration // marks this as a source of @Bean definitions for the Spring container
@EnableRedisHttpSession // backs HttpSession with Redis via Spring Session instead of the default in-memory store
public class SessionConfig {
}
