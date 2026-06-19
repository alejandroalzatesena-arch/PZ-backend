package com.powerzone.dto;
import jakarta.validation.constraints.NotNull;

public record ProgressRequest(
    @NotNull(message = "El ID de rutina es obligatorio") Long routineId,
    String observations,
    Double weightKgs
) {}