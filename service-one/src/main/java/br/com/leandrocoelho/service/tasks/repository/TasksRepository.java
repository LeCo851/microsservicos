package br.com.leandrocoelho.service.tasks.repository;

import br.com.leandrocoelho.service.tasks.entity.TasksEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TasksRepository extends JpaRepository<TasksEntity, Long> {

    @Query("SELECT t from task t where t.dueDate <= :deadLine AND t.notified = false")
    List<TasksEntity> findTaskDueWithinDeadline(LocalDateTime deadLine);
}
