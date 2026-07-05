package com.azharuddin.todomanagement.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity // marks this class as a JPA-managed entity, mapped to a database table
@Table(name = "app_user") // pins the mapped table name explicitly ("user" is a reserved word in Postgres)
@Getter // lombok: generates getters for every field
@Setter // lombok: generates setters for every field
@NoArgsConstructor // lombok: generates a no-args constructor, required by JPA/Hibernate
@AllArgsConstructor // lombok: generates a constructor taking every field
@Builder // lombok: generates a fluent builder for constructing instances
public class User {

    @Id // marks this field as the entity's primary key
    @GeneratedValue(strategy = GenerationType.UUID) // delegates primary key generation to a random UUID
    private UUID id;

    @Column(nullable = false, unique = true) // maps to a NOT NULL column with a unique constraint
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING) // persists the enum by its name (e.g. "ADMIN") instead of its ordinal
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    @Builder.Default // keeps this default value when the builder omits the field
    private boolean enabled = true;

    @Column(nullable = false, updatable = false) // set once on insert, never changed afterwards
    private Instant createdAt;

    @jakarta.persistence.PrePersist // JPA lifecycle callback: runs right before the entity is first inserted
    void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }
}
