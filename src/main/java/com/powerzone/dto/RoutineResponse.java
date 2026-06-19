package com.powerzone.dto;
import java.util.List;

public record RoutineResponse(
    Long id,
    String name,
    String description,
    Long userId,
    List<RoutineExerciseDTO> exercises
) {}