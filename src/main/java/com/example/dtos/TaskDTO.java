package com.example.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record TaskDTO(
        Long id,
        @NotBlank @Size(max = 120) String title,
        @Size(max = 1000) String description,
        TaskStatus status
) {}