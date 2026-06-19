package com.powerzone.repository;
import com.powerzone.model.ProgressHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProgressHistoryRepository extends JpaRepository<ProgressHistory, Long> {
    List<ProgressHistory> findByUserId(Long userId);
}