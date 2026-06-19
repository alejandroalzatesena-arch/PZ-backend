package com.powerzone.dto;
import java.time.LocalDateTime;

public record ProgressResponse(
    Long id,
    Long userId,
    Long routineId,
    String routineName,
    LocalDateTime date,
    String observations,
    Double weightKgs
) {}