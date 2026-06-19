package com.powerzone.repository;
import com.powerzone.model.TrainerAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TrainerAssignmentRepository extends JpaRepository<TrainerAssignment, Long> {
    List<TrainerAssignment> findByTrainerId(Long trainerId);
}