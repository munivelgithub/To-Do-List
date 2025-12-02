package com.munivel.To_Do.List.Repository;

import com.munivel.To_Do.List.Model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Long> {
}
