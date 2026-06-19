package com.powerzone.dto;
import jakarta.validation.constraints.NotNull;

public record RoutineExerciseDTO(
    Long exerciseId,
    String exerciseName,
    @NotNull Integer series,
    @NotNull Integer repetitions,
    String restTime
) {}