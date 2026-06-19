package com.powerzone.controller;

import com.powerzone.dto.ProgressRequest;
import com.powerzone.dto.ProgressResponse;
import com.powerzone.model.ProgressHistory;
import com.powerzone.model.Routine;
import com.powerzone.repository.ProgressHistoryRepository;
import com.powerzone.repository.RoutineRepository;
import com.powerzone.security.SecurityUser;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/progress")
public class ProgressController {

    private final ProgressHistoryRepository progressRepository;
    private final RoutineRepository routineRepository;

    public ProgressController(ProgressHistoryRepository progressRepository, RoutineRepository routineRepository) {
        this.progressRepository = progressRepository;
        this.routineRepository = routineRepository;
    }

    @GetMapping
    public List<ProgressResponse> getMyProgress(@AuthenticationPrincipal SecurityUser principal) {
        return progressRepository.findByUserId(principal.getUserEntity().getId()).stream()
                .map(p -> new ProgressResponse(p.getId(), p.getUser().getId(), p.getRoutine().getId(), p.getRoutine().getName(), p.getDate(), p.getObservations(), p.getWeightKgs()))
                .toList();
    }

    @PostMapping
    @Transactional
    public ProgressResponse logProgress(@Valid @RequestBody ProgressRequest request, @AuthenticationPrincipal SecurityUser principal) {
        Routine routine = routineRepository.findById(request.routineId())
                .orElseThrow(() -> new RuntimeException("Rutina no encontrada"));

        ProgressHistory progress = new ProgressHistory();
        progress.setUser(principal.getUserEntity());
        progress.setRoutine(routine);
        progress.setDate(LocalDateTime.now());
        progress.setObservations(request.observations());
        progress.setWeightKgs(request.weightKgs());

        ProgressHistory saved = progressRepository.save(progress);
        return new ProgressResponse(saved.getId(), saved.getUser().getId(), saved.getRoutine().getId(), saved.getRoutine().getName(), saved.getDate(), saved.getObservations(), saved.getWeightKgs());
    }
}