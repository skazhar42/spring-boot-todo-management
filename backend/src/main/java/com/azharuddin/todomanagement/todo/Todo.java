package com.azharuddin.todomanagement.todo;

import com.azharuddin.todomanagement.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity // marks this class as a JPA-managed entity, mapped to a database table
@Table(name = "todo") // pins the mapped table name explicitly (instead of deriving it from the class name)
@Getter // lombok: generates getters for every field
@Setter // lombok: generates setters for every field
@NoArgsConstructor // lombok: generates a no-args constructor, required by JPA/Hibernate
@AllArgsConstructor // lombok: generates a constructor taking every field
@Builder // lombok: generates a fluent builder for constructing instances
public class Todo {

    @Id // marks this field as the entity's primary key
    @GeneratedValue(strategy = GenerationType.UUID) // delegates primary key generation to a random UUID
    private UUID id;

    @Column(nullable = false) // maps to a NOT NULL column
    private String title;

    @Column(length = 1000) // caps the column length at 1000 chars
    private String description;

    @Column(nullable = false)
    @Builder.Default // keeps this default value when the builder omits the field
    private boolean completed = false;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) // many todos to one owner; loaded lazily, never null
    @JoinColumn(name = "owner_id", nullable = false) // foreign key column linking to the owning user
    private User owner;

    @Column(nullable = false, updatable = false) // set once on insert, never changed afterwards
    private Instant createdAt;

    @jakarta.persistence.PrePersist // JPA lifecycle callback: runs right before the entity is first inserted
    void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }
}
