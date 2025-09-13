package com.example.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.Instant;


@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank
    @Size(max = 120)
    private String title;


    @Size(max = 1000)
    private String description;


    @Enumerated(EnumType.STRING)
    private TaskStatus status = TaskStatus.TODO;


    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();


    @PreUpdate
    public void onUpdate() { this.updatedAt = Instant.now(); }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }


    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }


    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }


    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }


    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}