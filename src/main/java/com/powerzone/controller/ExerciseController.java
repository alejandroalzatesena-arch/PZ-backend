package com.powerzone.controller;

import com.powerzone.dto.ExerciseDTO;
import com.powerzone.model.Exercise;
import com.powerzone.repository.ExerciseRepository;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {

    private final ExerciseRepository exerciseRepository;

    public ExerciseController(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    @GetMapping
    public List<ExerciseDTO> getAll() {
        return exerciseRepository.findAll().stream()
                .map(e -> new ExerciseDTO(e.getId(), e.getName(), e.getDescription(), e.getMuscleGroup()))
                .toList();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR')")
    @Transactional
    public ExerciseDTO create(@Valid @RequestBody ExerciseDTO dto) {
        Exercise exercise = new Exercise();
        exercise.setName(dto.name());
        exercise.setDescription(dto.description());
        exercise.setMuscleGroup(dto.muscleGroup());
        Exercise saved = exerciseRepository.save(exercise);
        return new ExerciseDTO(saved.getId(), saved.getName(), saved.getDescription(), saved.getMuscleGroup());
    }
}