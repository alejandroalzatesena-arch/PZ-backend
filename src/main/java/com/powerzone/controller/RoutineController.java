package com.powerzone.controller;

import com.powerzone.dto.RoutineExerciseDTO;
import com.powerzone.dto.RoutineRequest;
import com.powerzone.dto.RoutineResponse;
import com.powerzone.model.Exercise;
import com.powerzone.model.Routine;
import com.powerzone.model.RoutineExercise;
import com.powerzone.model.User;
import com.powerzone.repository.ExerciseRepository;
import com.powerzone.repository.RoutineRepository;
import com.powerzone.security.SecurityUser;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/routines")
public class RoutineController {

    private final RoutineRepository routineRepository;
    private final ExerciseRepository exerciseRepository;

    public RoutineController(RoutineRepository routineRepository, ExerciseRepository exerciseRepository) {
        this.routineRepository = routineRepository;
        this.exerciseRepository = exerciseRepository;
    }

    @GetMapping
    public List<RoutineResponse> getMyRoutines(@AuthenticationPrincipal SecurityUser principal) {
        List<Routine> routines = routineRepository.findByUserId(principal.getUserEntity().getId());
        return routines.stream().map(this::mapToResponse).toList();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR', 'USUARIO')")
    @Transactional
    public RoutineResponse createRoutine(@Valid @RequestBody RoutineRequest request, @AuthenticationPrincipal SecurityUser principal) {
        Routine routine = new Routine();
        routine.setName(request.name());
        routine.setDescription(request.description());
        routine.setUser(principal.getUserEntity());

        if (request.exercises() != null) {
            for (RoutineExerciseDTO exDto : request.exercises()) {
                Exercise exercise = exerciseRepository.findById(exDto.exerciseId())
                        .orElseThrow(() -> new RuntimeException("Ejercicio no encontrado"));
                RoutineExercise re = new RoutineExercise();
                re.setRoutine(routine);
                re.setExercise(exercise);
                re.setSeries(exDto.series());
                re.setRepetitions(exDto.repetitions());
                re.setRestTime(exDto.restTime());
                routine.getRoutineExercises().add(re);
            }
        }

        Routine saved = routineRepository.save(routine);
        return mapToResponse(saved);
    }

    private RoutineResponse mapToResponse(Routine r) {
        List<RoutineExerciseDTO> exercises = r.getRoutineExercises().stream()
                .map(re -> new RoutineExerciseDTO(re.getExercise().getId(), re.getExercise().getName(), re.getSeries(), re.getRepetitions(), re.getRestTime()))
                .toList();
        return new RoutineResponse(r.getId(), r.getName(), r.getDescription(), r.getUser().getId(), exercises);
    }
}