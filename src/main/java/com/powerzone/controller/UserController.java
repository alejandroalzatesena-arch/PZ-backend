package com.powerzone.controller;

import com.powerzone.dto.UserResponse;
import com.powerzone.model.TrainerAssignment;
import com.powerzone.model.User;
import com.powerzone.repository.TrainerAssignmentRepository;
import com.powerzone.repository.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final TrainerAssignmentRepository trainerAssignmentRepository;

    public UserController(UserRepository userRepository, TrainerAssignmentRepository trainerAssignmentRepository) {
        this.userRepository = userRepository;
        this.trainerAssignmentRepository = trainerAssignmentRepository;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR')")
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(u -> new UserResponse(u.getId(), u.getUsername(), u.getEmail(), u.getRole().name()))
                .toList();
    }

    @PostMapping("/{userId}/assign-trainer/{trainerId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public String assignTrainer(@PathVariable Long userId, @PathVariable Long trainerId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        User trainer = userRepository.findById(trainerId).orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));

        TrainerAssignment assignment = new TrainerAssignment();
        assignment.setUser(user);
        assignment.setTrainer(trainer);
        assignment.setAssignedAt(LocalDateTime.now());

        trainerAssignmentRepository.save(assignment);
        return "Entrenador asignado con éxito";
    }
}