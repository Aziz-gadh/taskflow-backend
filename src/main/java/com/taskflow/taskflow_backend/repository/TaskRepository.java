package com.taskflow.taskflow_backend.repository;

import com.taskflow.taskflow_backend.model.Task;
import com.taskflow.taskflow_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);
    Optional<Task> findByIdAndUser(Long id, User user);
}