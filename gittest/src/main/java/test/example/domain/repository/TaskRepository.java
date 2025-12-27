package test.example.domain.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import test.example.domain.dto.TaskResponse;
import test.example.domain.entity.Task;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByDone(boolean done);
    List<Task> findTop5ByOrderByCreatedAtDesc();
    Page<Task> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}

