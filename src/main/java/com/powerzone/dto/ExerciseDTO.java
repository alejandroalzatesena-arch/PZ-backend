package com.powerzone.dto;
import jakarta.validation.constraints.NotBlank;

public record ExerciseDTO(
    Long id,
    @NotBlank(message = "El nombre es obligatorio") String name,
    String description,
    String muscleGroup
) {}