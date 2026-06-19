package com.powerzone.dto;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public record RoutineRequest(
    @NotBlank(message = "El nombre de la rutina es obligatorio") String name,
    String description,
    List<RoutineExerciseDTO> exercises
) {}